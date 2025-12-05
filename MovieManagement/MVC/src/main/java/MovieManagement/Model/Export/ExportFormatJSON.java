package MovieManagement.Model.Export;

import MovieManagement.Model.DTO.Film;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class ExportFormatJSON implements ExportFormat {
    @Override
    public void export(List<?> data, String fileName) throws IOException {
        try (FileWriter writer = new FileWriter(fileName)) {
            writer.write("[\n");
            for (int i = 0; i < data.size(); i++) {
                Object record = data.get(i);
                String jsonLine = getFormattedLine(record);
                writer.write("  " + jsonLine);
                if (i < data.size() - 1) {
                    writer.write(",");
                }
                writer.write("\n");
            }
            writer.write("]");
        }
    }

    private String getFormattedLine(Object record) {
        if (record instanceof Film) {
            Film film = (Film) record;
            return String.format("  {\n" +
                            "    \"Title\": \"%s\",\n" +
                            "    \"ReleaseDate\": \"%s\",\n" +
                            "    \"MovieType\": \"%s\",\n" +
                            "    \"Category\": \"%s\"\n" +
                            "  }",
                    film.getTitle(),
                    film.getReleaseDate(),
                    film.getMovieType(),
                    film.getCategory());
        }
        return String.format("  \"%s\"", record.toString());
    }
}