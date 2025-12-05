package MovieManagement.Model.Export;

import java.util.List;

public interface ExportFormat {
    void export(List<?> data, String fileName) throws Exception;
}