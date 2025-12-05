package MovieManagement.Model.Export;

public class FactoryExporterFilm extends FactoryExporter {
	@Override
	public Exporter create(ExportFormat exportFormat) {
		return new ExporterFilm(exportFormat);
	}
}
