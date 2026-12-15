package com.infosys.lldPractice.dataExporter;

public record Data(String data) {
    public Data {
        if (data == null || data.isBlank()) {
            throw new IllegalArgumentException("Data must not be null or empty");
        }
    }
}
