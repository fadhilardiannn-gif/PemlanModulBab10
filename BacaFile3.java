import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class BacaFile3 {

    public static void main(String[] args) {

        var path = Paths.get("test.txt");

        var file = path.toFile();

        if (file.exists() && file.canRead()) {

            try {

                List<String> text = Files.readAllLines(path);

                for (String line : text) {

                    System.out.println(line);

                }

            } catch (IOException e) {

                System.out.println("Gagal membaca file");

            }

        } else {

            System.out.println("File tidak ada atau tidak bisa dibaca");

        }

    }

}