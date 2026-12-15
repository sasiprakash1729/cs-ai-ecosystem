package com.infosys.lldPractice.dataExporter;

public class DataExportService {

    public DataExportService() {}

    public void processData(Data data, Exporter exporter) throws ExportException {
        if (data == null || data.data().isEmpty()) {
            throw new ExportException("Data must not be null");
        }
        if (exporter == null) {
            throw new ExportException("Exported must not be null");
        }
        exporter.export(data);
    }

}
