import java.io.File;

public class HapusDirektori {

    public static void main(String[] args) {

        File folder = new File("C:/Data");

        if (folder.exists() && folder.isDirectory()) {

            File[] daftarFile = folder.listFiles();

            for (File file : daftarFile) {

                if (file.isFile()) {

                    file.delete();

                    System.out.println(
                            file.getName()
                                    + " berhasil dihapus"
                    );

                }

            }

            if (folder.delete()) {

                System.out.println(
                        "Folder berhasil dihapus"
                );

            } else {

                System.out.println(
                        "Folder gagal dihapus"
                );

            }

        } else {

            System.out.println("Folder tidak ditemukan");

        }

    }

}