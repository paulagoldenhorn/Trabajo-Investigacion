import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

// Implementa la estrategia concreta para separar las columnas de archivos CSV.
public class CsvReadStrategy implements FileReadStrategy {
    @Override
    public String read(Path path) throws IOException {
        List<String> lines = Files.readAllLines(path, StandardCharsets.UTF_8);
        StringBuilder formatted = new StringBuilder();

        for (int lineIndex = 0; lineIndex < lines.size(); lineIndex++) {
            String[] columns = lines.get(lineIndex).split(",", -1);
            formatted.append(String.join(" | ", columns));
            if (lineIndex < lines.size() - 1) {
                formatted.append(System.lineSeparator());
            }
        }

        return formatted.toString();
    }
}
