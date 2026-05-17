import java.io.File;

public class ListFile {

    public static void main(String[] args) {

        File folder = new File("C:/Data");

        if (folder.exists() && folder.isDirectory()) {

            String[] daftarFile = folder.list();

            System.out.println("Daftar file:");

            for (String namaFile : daftarFile) {

                System.out.println(namaFile);

            }

        } else {

            System.out.println("Folder tidak ditemukan");

        }

    }

}