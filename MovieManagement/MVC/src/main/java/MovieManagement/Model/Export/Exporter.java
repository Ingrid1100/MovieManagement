package MovieManagement.Model.Export;

import java.util.List;

public abstract class Exporter {
    protected ExportFormat exportFormat;

    public Exporter(ExportFormat exportFormat) {
        this.exportFormat = exportFormat;
    }

    public abstract void exportData(List<?> data, String fileName) throws Exception;
}