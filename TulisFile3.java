import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class TulisFile3 {

    public static void main(String[] args) {

        Scanner keyboard = new Scanner(System.in);

        System.out.print("Masukkan teks yang akan disimpan: ");
        String text = keyboard.nextLine();

        try (PrintWriter writer = new PrintWriter("test.txt")) {

            writer.println(text);

            System.out.println("Berhasil menulis file");

        } catch (IOException e) {

            System.out.println("Gagal menulis file");

        }

    }

}