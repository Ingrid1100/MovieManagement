package MovieManagement.Model.Export;

public abstract class FactoryExporter {
	public abstract Exporter create(ExportFormat exportFormat);
}
