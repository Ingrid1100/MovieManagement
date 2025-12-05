package MovieManagement.Model.Export;

import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.List;

public class ExportFormatCSV implements ExportFormat {
    @Override
    public void export(List<?> data, String fileName) throws IOException {
        try (FileWriter writer = new FileWriter(fileName)) {
            for (Object record : data) {
                String csvLine = getCSVLine(record);
                writer.write(csvLine + "\n");
            }
        }
    }

    private String getCSVLine(Object record) {
        try {
            Method csvMethod = record.getClass().getMethod("getCSVDetails");
            return (String) csvMethod.invoke(record);
        } catch (Exception e) {
            return record.toString();
        }
    }
}