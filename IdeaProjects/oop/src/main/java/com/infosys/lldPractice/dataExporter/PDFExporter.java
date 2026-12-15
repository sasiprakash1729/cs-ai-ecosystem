package com.infosys.lldPractice.dataExporter;

public class PDFExporter implements Exporter {

    public PDFExporter() {}

    @Override
    public void export(Data data) throws ExportException {
        if (data == null) {
            throw new ExportException("Cannot export null data to PDF");
        }
        System.out.println("PDF File Exported");
        System.out.println("DATA - " + data.data());
    }

}
