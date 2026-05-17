import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class BacaFile2 {

    public static void main(String[] args) {

        String filename = "test.txt";

        File file = new File(filename);

        if (file.exists() && file.canRead()) {

            try (
                    FileReader reader = new FileReader(filename);
                    Scanner scanner = new Scanner(reader)
            ) {

                while (scanner.hasNextLine()) {

                    System.out.println(scanner.nextLine());

                }

            } catch (IOException e) {

                System.out.println("Gagal membaca file");

            }

        } else {

            System.out.println("File tidak ada atau tidak bisa dibaca");

        }

    }

}