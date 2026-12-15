import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

// Implementa la estrategia concreta para mostrar JSON sin parsearlo.
public class JsonReadStrategy implements FileReadStrategy {
    @Override
    public String read(Path path) throws IOException {
        return Files.readString(path, StandardCharsets.UTF_8);
    }
}
