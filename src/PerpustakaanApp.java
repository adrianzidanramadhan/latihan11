import java.io.*;

public class PerpustakaanApp {

    static final String FILE_NAME = "buku.txt";

    public static void main(String[] args) {

        simpanBuku(new Book("Java Dasar", "Andi", 2021, BookStatus.TERSEDIA));
        simpanBuku(new Book("Pemrograman OOP", "Budi", 2020, BookStatus.DIPINJAM));

        bacaBuku();
        cariBuku("Java Dasar");
    }

    static void simpanBuku(Book buku) {
        try (FileWriter fw = new FileWriter(FILE_NAME, true)) {
            fw.write(buku.toString() + "\n");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    static void bacaBuku() {
        System.out.println("\nDaftar Buku:");
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    static void cariBuku(String judulCari) {
        System.out.println("\nHasil Pencarian:");
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.toLowerCase().contains(judulCari.toLowerCase())) {
                    System.out.println(line);
                }
            }
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
