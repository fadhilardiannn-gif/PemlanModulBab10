import java.io.File;

public class Delete {

    public static void main(String[] args) {

        File file = new File("test-baru.txt");

        if (file.exists()) {

            boolean result = file.delete();

            System.out.println(
                    (result ? "Berhasil" : "Gagal")
                            + " menghapus file"
            );

        } else {

            System.out.println("File tidak ada");

        }

    }

}