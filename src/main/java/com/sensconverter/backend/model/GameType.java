package com.sensconverter.backend.model;

public enum GameType {
    CS2("Counter-Strike 2", 0.022),
    VALORANT("Valorant", 0.07);

    private final String displayName;
    private final double yaw;

    GameType(String displayName, double yaw) {
        this.displayName = displayName;
        this.yaw = yaw;
    }

    public String getDisplayName() {
        return displayName;
    }

    public double getYaw() {
        return yaw;
    }

    public static GameType fromString(String value) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama game tidak boleh kosong! Pilih CS2 atau VALORANT.");
        }
        String normalized = value.trim().toUpperCase();
        switch (normalized) {
            case "CS2":
            case "CSGO":
            case "CS":
                return CS2;
            case "VALORANT":
            case "VAL":
                return VALORANT;
            default:
                throw new IllegalArgumentException(
                        "Game '" + value + "' belum didukung. Gunakan 'CS2' atau 'VALORANT'.");
        }
    }
}