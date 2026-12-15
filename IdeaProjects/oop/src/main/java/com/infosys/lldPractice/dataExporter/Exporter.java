package com.infosys.lldPractice.dataExporter;

public interface Exporter {
    void export(Data data) throws ExportException;
}
