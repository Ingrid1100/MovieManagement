package MovieManagement.Model.Export;

import MovieManagement.Model.DTO.Film;

import java.util.List;

public class ExporterFilm extends Exporter {
    public ExporterFilm(ExportFormat exportFormat) {
        super(exportFormat);
    }

    @Override
    public void exportData(List<?> data, String fileName) throws Exception {
        if (data.isEmpty() || !(data.get(0) instanceof Film)) {
            throw new IllegalArgumentException("Invalid film data");
        }
        exportFormat.export(data, fileName);
    }
}
