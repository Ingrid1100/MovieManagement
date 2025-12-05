package MovieManagement.Model.Export;

import MovieManagement.Model.DTO.User;

import java.util.List;

public class ExporterUser extends Exporter {
    public ExporterUser(ExportFormat exportFormat) {
        super(exportFormat);
    }

    @Override
    public void exportData(List<?> data, String fileName) throws Exception {
        if (data.isEmpty() || !(data.get(0) instanceof User)) {
            throw new IllegalArgumentException("Invalid user data");
        }
        exportFormat.export(data, fileName);
    }
}