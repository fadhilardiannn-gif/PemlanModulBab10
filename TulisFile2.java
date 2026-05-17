import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Scanner;

public class TulisFile2 {

    public static void main(String[] args) {

        Scanner keyboard = new Scanner(System.in);

        System.out.print("Masukkan teks yang akan disimpan: ");
        String text = keyboard.nextLine();

        try {

            Files.writeString(Paths.get("test.txt"), text);

            System.out.println("Berhasil menulis file");

        } catch (IOException e) {

            System.out.println("Gagal menulis file");

        }

    }

}