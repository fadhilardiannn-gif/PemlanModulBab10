import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class BacaFile1 {

    public static void main(String[] args) {

        String filename = "test.txt";

        File file = new File(filename);

        if (file.exists() && file.canRead()) {

            try (
                    FileReader reader = new FileReader(filename);
                    BufferedReader buffer = new BufferedReader(reader)
            ) {

                String line = buffer.readLine();

                while (line != null) {

                    System.out.println(line);

                    line = buffer.readLine();

                }

            } catch (IOException e) {

                System.out.println("Gagal membaca file");

            }

        } else {

            System.out.println("File tidak ada atau tidak bisa dibaca");

        }

    }

}