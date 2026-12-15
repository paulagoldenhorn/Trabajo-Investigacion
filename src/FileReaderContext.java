import java.io.IOException;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

// Actúa como Context Strategy y delega la lectura según la extensión registrada.
// Un formato nuevo requiere una implementación de FileReadStrategy y una llamada a register en Main.
public class FileReaderContext {
    private final Map<String, FileReadStrategy> strategies = new HashMap<>();

    public void register(String extension, FileReadStrategy strategy) {
        strategies.put(extension.toLowerCase(), strategy);
    }

    public String read(Path path) throws IOException {
        String fileName = path.getFileName().toString();
        int separator = fileName.lastIndexOf('.');
        String extension = separator >= 0 ? fileName.substring(separator + 1).toLowerCase() : "";

        FileReadStrategy strategy = strategies.get(extension);
        if (strategy == null) {
            throw new IllegalArgumentException(
                    "Extensión no soportada: " + (extension.isEmpty() ? "(sin extensión)" : extension));
        }

        return strategy.read(path);
    }
}
