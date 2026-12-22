package com.sensconverter.backend.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

@Entity
@Table(name = "conversion_records")
public class ConversionRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "profile_name")
    private String profileName;

    @Enumerated(EnumType.STRING)
    @Column(name = "source_game", nullable = false)
    private GameType sourceGame;

    @Enumerated(EnumType.STRING)
    @Column(name = "target_game", nullable = false)
    private GameType targetGame;

    @Column(name = "source_sensitivity", nullable = false)
    private double sourceSensitivity;

    @Column(name = "source_dpi", nullable = false)
    private int sourceDpi;

    @Column(name = "target_dpi", nullable = false)
    private int targetDpi;

    @Column(name = "target_sensitivity", nullable = false)
    private double targetSensitivity;

    @Column(name = "source_edpi", nullable = false)
    private double sourceEdpi;

    @Column(name = "target_edpi", nullable = false)
    private double targetEdpi;

    @Column(name = "cm_per_360", nullable = false)
    private double cmPer360;

    @Column(name = "inch_per_360", nullable = false)
    private double inchPer360;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    public ConversionRecord() {
    }

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    // --- Getter dan Setter ---

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getProfileName() {
        return profileName;
    }

    public void setProfileName(String profileName) {
        this.profileName = profileName;
    }

    public GameType getSourceGame() {
        return sourceGame;
    }

    public void setSourceGame(GameType sourceGame) {
        this.sourceGame = sourceGame;
    }

    public GameType getTargetGame() {
        return targetGame;
    }

    public void setTargetGame(GameType targetGame) {
        this.targetGame = targetGame;
    }

    public double getSourceSensitivity() {
        return sourceSensitivity;
    }

    public void setSourceSensitivity(double sourceSensitivity) {
        this.sourceSensitivity = sourceSensitivity;
    }

    public int getSourceDpi() {
        return sourceDpi;
    }

    public void setSourceDpi(int sourceDpi) {
        this.sourceDpi = sourceDpi;
    }

    public int getTargetDpi() {
        return targetDpi;
    }

    public void setTargetDpi(int targetDpi) {
        this.targetDpi = targetDpi;
    }

    public double getTargetSensitivity() {
        return targetSensitivity;
    }

    public void setTargetSensitivity(double targetSensitivity) {
        this.targetSensitivity = targetSensitivity;
    }

    public double getSourceEdpi() {
        return sourceEdpi;
    }

    public void setSourceEdpi(double sourceEdpi) {
        this.sourceEdpi = sourceEdpi;
    }

    public double getTargetEdpi() {
        return targetEdpi;
    }

    public void setTargetEdpi(double targetEdpi) {
        this.targetEdpi = targetEdpi;
    }

    public double getCmPer360() {
        return cmPer360;
    }

    public void setCmPer360(double cmPer360) {
        this.cmPer360 = cmPer360;
    }

    public double getInchPer360() {
        return inchPer360;
    }

    public void setInchPer360(double inchPer360) {
        this.inchPer360 = inchPer360;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}