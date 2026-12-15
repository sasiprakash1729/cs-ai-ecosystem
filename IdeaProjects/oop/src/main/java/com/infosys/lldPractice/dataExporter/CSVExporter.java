package com.infosys.lldPractice.dataExporter;

public class CSVExporter implements Exporter {

    public CSVExporter() {}

    @Override
    public void export(Data data) throws ExportException {
        if (data == null) {
            throw new ExportException("Cannot export null data to CSV");
        }
        System.out.println("CSV File Exported");
        System.out.println("DATA - " + data.data());
    }
}
