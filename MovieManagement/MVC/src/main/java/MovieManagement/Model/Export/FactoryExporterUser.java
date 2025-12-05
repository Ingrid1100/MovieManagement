package MovieManagement.Model.Export;

public class FactoryExporterUser extends FactoryExporter {
	@Override
	public Exporter create(ExportFormat exportFormat) {
		return new ExporterUser(exportFormat);
	}
}
