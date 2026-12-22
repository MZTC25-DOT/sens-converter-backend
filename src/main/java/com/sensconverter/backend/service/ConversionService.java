package com.sensconverter.backend.service;

import com.sensconverter.backend.dto.ConversionRequest;
import com.sensconverter.backend.exception.ResourceNotFoundException;
import com.sensconverter.backend.model.ConversionRecord;
import com.sensconverter.backend.model.GameType;
import com.sensconverter.backend.repository.ConversionRepository;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class ConversionService {

    private static final Logger logger = LoggerFactory.getLogger(ConversionService.class);
    private final ConversionRepository conversionRepository;

    public ConversionService(ConversionRepository conversionRepository) {
        this.conversionRepository = conversionRepository;
        logger.info("ConversionService berhasil diinisialisasi.");
    }

    // 1. Hitung langsung tanpa menyimpan ke database
    public ConversionRecord calculateOnly(ConversionRequest request) {
        ConversionRecord record = new ConversionRecord();
        applyCalculation(record, request);
        logger.debug("Kalkulasi langsung: {} ({}) -> {} ({})",
                record.getSourceGame(), record.getSourceSensitivity(),
                record.getTargetGame(), record.getTargetSensitivity());
        return record;
    }

    // 2. Hitung dan simpan ke database sebagai riwayat/preset
    public ConversionRecord calculateAndSave(ConversionRequest request) {
        ConversionRecord record = new ConversionRecord();
        applyCalculation(record, request);
        ConversionRecord saved = conversionRepository.save(record);
        logger.info("Riwayat konversi tersimpan dengan ID: {}", saved.getId());
        return saved;
    }

    // 3. Ambil semua riwayat terbaru
    public List<ConversionRecord> getAllRecords() {
        return conversionRepository.findAllByOrderByCreatedAtDesc();
    }

    // 4. Ambil detail riwayat berdasarkan ID
    public ConversionRecord getRecordById(Long id) {
        return conversionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Data konversi dengan ID " + id + " tidak ditemukan."));
    }

    // 5. Update preset dan hitung ulang sensitivitas secara otomatis
    public ConversionRecord updateRecord(Long id, ConversionRequest request) {
        ConversionRecord existing = getRecordById(id);
        applyCalculation(existing, request);
        ConversionRecord updated = conversionRepository.save(existing);
        logger.info("Data konversi ID {} berhasil diperbarui.", id);
        return updated;
    }

    // 6. Hapus riwayat berdasarkan ID
    public void deleteRecord(Long id) {
        if (!conversionRepository.existsById(id)) {
            throw new ResourceNotFoundException(
                    "Data konversi dengan ID " + id + " tidak ditemukan untuk dihapus.");
        }
        conversionRepository.deleteById(id);
        logger.info("Data konversi ID {} berhasil dihapus.", id);
    }

    // --- Logika Inti Validasi dan Rumus Konversi ---

    private void applyCalculation(ConversionRecord record, ConversionRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("Body request tidak boleh kosong.");
        }

        GameType sourceGame = GameType.fromString(request.getSourceGame());
        GameType targetGame = GameType.fromString(request.getTargetGame());

        if (request.getSourceSensitivity() == null || request.getSourceSensitivity() <= 0) {
            throw new IllegalArgumentException("Sensitivitas asal harus lebih besar dari 0.");
        }
        if (request.getSourceDpi() == null || request.getSourceDpi() <= 0) {
            throw new IllegalArgumentException("DPI asal harus lebih besar dari 0.");
        }

        // Jika targetDpi tidak diisi, otomatis samakan dengan sourceDpi
        int sourceDpi = request.getSourceDpi();
        int targetDpi = (request.getTargetDpi() != null) ? request.getTargetDpi() : sourceDpi;
        if (targetDpi <= 0) {
            throw new IllegalArgumentException("DPI tujuan harus lebih besar dari 0.");
        }

        double sourceSens = request.getSourceSensitivity();
        double rawTargetSens = sourceSens
                * (sourceGame.getYaw() / targetGame.getYaw())
                * ((double) sourceDpi / targetDpi);

        double sourceEdpi = sourceSens * sourceDpi;
        double targetEdpi = rawTargetSens * targetDpi;
        double inchPer360 = 360.0 / (sourceDpi * sourceSens * sourceGame.getYaw());
        double cmPer360 = inchPer360 * 2.54;

        String profileName = (request.getProfileName() == null || request.getProfileName().trim().isEmpty())
                ? sourceGame.name() + " to " + targetGame.name()
                : request.getProfileName().trim();

        record.setProfileName(profileName);
        record.setSourceGame(sourceGame);
        record.setTargetGame(targetGame);
        record.setSourceSensitivity(round(sourceSens, 4));
        record.setSourceDpi(sourceDpi);
        record.setTargetDpi(targetDpi);
        record.setTargetSensitivity(round(rawTargetSens, 4));
        record.setSourceEdpi(round(sourceEdpi, 2));
        record.setTargetEdpi(round(targetEdpi, 2));
        record.setCmPer360(round(cmPer360, 2));
        record.setInchPer360(round(inchPer360, 2));
    }

    private double round(double value, int decimalPlaces) {
        return BigDecimal.valueOf(value)
                .setScale(decimalPlaces, RoundingMode.HALF_UP)
                .doubleValue();
    }
}