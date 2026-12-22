package com.sensconverter.backend.controller;

import com.sensconverter.backend.dto.ConversionRequest;
import com.sensconverter.backend.model.ConversionRecord;
import com.sensconverter.backend.service.ConversionService;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/conversions")
public class ConversionController {

    private static final Logger logger = LoggerFactory.getLogger(ConversionController.class);
    private final ConversionService conversionService;

    public ConversionController(ConversionService conversionService) {
        this.conversionService = conversionService;
    }

    // 1. Hitung cepat (tanpa simpan DB) -> POST /api/v1/conversions/calculate
    @PostMapping("/calculate")
    public ResponseEntity<ConversionRecord> calculateSensitivity(@RequestBody ConversionRequest request) {
        logger.info("Menerima request hitung cepat: {} -> {}", request.getSourceGame(), request.getTargetGame());
        ConversionRecord result = conversionService.calculateOnly(request);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    // 2. Hitung dan simpan preset -> POST /api/v1/conversions
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ConversionRecord createConversion(@RequestBody ConversionRequest request) {
        logger.info("Menerima request simpan preset konversi.");
        return conversionService.calculateAndSave(request);
    }

    // 3. Ambil semua riwayat -> GET /api/v1/conversions
    @GetMapping
    public List<ConversionRecord> getAllConversions() {
        return conversionService.getAllRecords();
    }

    // 4. Ambil riwayat by ID -> GET /api/v1/conversions/{id}
    @GetMapping("/{id}")
    public ResponseEntity<ConversionRecord> getConversionById(@PathVariable Long id) {
        ConversionRecord record = conversionService.getRecordById(id);
        return new ResponseEntity<>(record, HttpStatus.OK);
    }

    // 5. Update preset & hitung ulang -> PUT /api/v1/conversions/{id}
    @PutMapping("/{id}")
    public ResponseEntity<ConversionRecord> updateConversion(
            @PathVariable Long id,
            @RequestBody ConversionRequest request) {
        ConversionRecord updated = conversionService.updateRecord(id, request);
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }

    // 6. Hapus preset -> DELETE /api/v1/conversions/{id}
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteConversion(@PathVariable Long id) {
        conversionService.deleteRecord(id);
    }
}