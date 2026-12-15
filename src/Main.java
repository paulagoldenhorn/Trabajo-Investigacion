import java.io.IOException;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;

// Actúa como cliente Strategy y demuestra el recorrido completo por consola.
public class Main {
    public static void main(String[] args) {
        FileReaderContext context = new FileReaderContext();
        context.register("txt", new TxtReadStrategy());
        context.register("csv", new CsvReadStrategy());
        context.register("json", new JsonReadStrategy());

        Path[] files = {
                Path.of("data/ejemplo.txt"),
                Path.of("data/ejemplo.xyz"),
                Path.of("data/ejemplo.csv"),
                Path.of("data/inexistente.txt"),
                Path.of("data/ejemplo.json")
        };

        for (Path file : files) {
            System.out.println("Archivo: " + file);
            try {
                String content = context.read(file);
                System.out.println(content);
            } catch (NoSuchFileException exception) {
                System.out.println("Motivo: el archivo no existe.");
            } catch (IllegalArgumentException exception) {
                System.out.println("Motivo: " + exception.getMessage() + ".");
            } catch (IOException exception) {
                System.out.println("Motivo: no se pudo leer el archivo (" + exception.getMessage() + ").");
            }
            System.out.println();
        }
    }
}
