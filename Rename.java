import java.io.File;

public class Rename {

    public static void main(String[] args) {

        File fileLama = new File("test.txt");

        File fileBaru = new File("test-baru.txt");

        if (fileLama.exists() && !fileBaru.exists()) {

            boolean result = fileLama.renameTo(fileBaru);

            System.out.println(
                    (result ? "Berhasil" : "Gagal")
                            + " mengubah nama file"
            );

        } else {

            System.out.println(
                    "File tidak ada atau nama file baru sudah ada"
            );

        }

    }

}