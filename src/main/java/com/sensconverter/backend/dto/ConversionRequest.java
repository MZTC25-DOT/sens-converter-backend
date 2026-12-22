package com.sensconverter.backend.dto;

public class ConversionRequest {

    private String profileName;
    private String sourceGame;
    private String targetGame;
    private Double sourceSensitivity;
    private Integer sourceDpi;
    private Integer targetDpi;

    public ConversionRequest() {
    }

    public String getProfileName() {
        return profileName;
    }

    public void setProfileName(String profileName) {
        this.profileName = profileName;
    }

    public String getSourceGame() {
        return sourceGame;
    }

    public void setSourceGame(String sourceGame) {
        this.sourceGame = sourceGame;
    }

    public String getTargetGame() {
        return targetGame;
    }

    public void setTargetGame(String targetGame) {
        this.targetGame = targetGame;
    }

    public Double getSourceSensitivity() {
        return sourceSensitivity;
    }

    public void setSourceSensitivity(Double sourceSensitivity) {
        this.sourceSensitivity = sourceSensitivity;
    }

    public Integer getSourceDpi() {
        return sourceDpi;
    }

    public void setSourceDpi(Integer sourceDpi) {
        this.sourceDpi = sourceDpi;
    }

    public Integer getTargetDpi() {
        return targetDpi;
    }

    public void setTargetDpi(Integer targetDpi) {
        this.targetDpi = targetDpi;
    }
}