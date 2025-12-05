package MovieManagement.Model.Export;

import MovieManagement.Model.DTO.Film;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class ExportFormatXML implements ExportFormat {
    @Override
    public void export(List<?> data, String fileName) throws IOException {
        try (FileWriter writer = new FileWriter(fileName)) {
            writer.write("<Records>\n");
            for (Object record : data) {
                String xmlLine = getFormattedLine(record);
                writer.write("  " + xmlLine + "\n");
            }
            writer.write("</Records>");
        }
    }

    private String getFormattedLine(Object record) {
        if (record instanceof Film) {
            Film film = (Film) record;
            return String.format("<Film>\n    <Title>%s</Title>\n    <ReleaseDate>%s</ReleaseDate>\n    <MovieType>%s</MovieType>\n    <Category>%s</Category>\n</Film>",
                    film.getTitle(),
                    film.getReleaseDate(),
                    film.getMovieType(),
                    film.getCategory());
        }
        return "<Record>" + record.toString() + "</Record>";
    }
}