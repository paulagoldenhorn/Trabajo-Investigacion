import java.io.IOException;
import java.nio.file.Path;

// Define el contrato común de una estrategia de lectura de archivos.
public interface FileReadStrategy {
    String read(Path path) throws IOException;
}
