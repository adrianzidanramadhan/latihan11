public class Book {
    String judul;
    String pengarang;
    int tahun;
    BookStatus status;

    public Book(String judul, String pengarang, int tahun, BookStatus status) {
        this.judul = judul;
        this.pengarang = pengarang;
        this.tahun = tahun;
        this.status = status;
    }

    @Override
    public String toString() {
        return judul + "," + pengarang + "," + tahun + "," + status;
    }
}
