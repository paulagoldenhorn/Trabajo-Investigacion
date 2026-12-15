import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

// Implementa la estrategia concreta para mostrar archivos de texto línea por línea.
public class TxtReadStrategy implements FileReadStrategy {
    @Override
    public String read(Path path) throws IOException {
        List<String> lines = Files.readAllLines(path, StandardCharsets.UTF_8);
        return String.join(System.lineSeparator(), lines);
    }
}
