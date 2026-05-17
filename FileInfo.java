import java.io.File;
import java.util.Date;

public class FileInfo {

    public static void main(String[] args) {

        File file = new File("test.txt");

        System.out.println("File ada? " + file.exists());

        System.out.println("Path file: " + file.getAbsolutePath());

        System.out.println("Last modified: " +
                new Date(file.lastModified()));

        System.out.println("Ukuran file: " +
                file.length() + " bytes");

        System.out.println("File bisa dibaca? " +
                file.canRead());

        System.out.println("File bisa ditulis? " +
                file.canWrite());

        System.out.println("Apakah direktori? " +
                file.isDirectory());

        System.out.println("Apakah file? " +
                file.isFile());

        System.out.println("Apakah hidden? " +
                file.isHidden());

    }

}