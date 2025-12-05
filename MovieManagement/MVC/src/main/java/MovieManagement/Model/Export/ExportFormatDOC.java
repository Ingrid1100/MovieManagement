package MovieManagement.Model.Export;

import MovieManagement.Model.DTO.Film;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class ExportFormatDOC implements ExportFormat {
    @Override
    public void export(List<?> data, String fileName) throws IOException {
        try (FileWriter writer = new FileWriter(fileName)) {
            for (Object record : data) {
                String docLine = getFormattedLine(record);
                writer.write(docLine + "\n");
            }
        }
    }

    private String getFormattedLine(Object record) {
        if (record instanceof Film) {
            Film film = (Film) record;
            return String.format("Title: %s\nRelease Date: %s\nMovie Type: %s\nCategory: %s\n",
                    film.getTitle(),
                    film.getReleaseDate(),
                    film.getMovieType(),
                    film.getCategory());
        }
        return record.toString();
    }
}