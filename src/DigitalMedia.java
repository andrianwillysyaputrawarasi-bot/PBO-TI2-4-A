public class DigitalMedia extends LibraryItem implements Borrowable {

    private int fileSize;
    private String format;
    private boolean isBorrowed = false;

    public DigitalMedia(String title, int year, int fileSize, String format) {
        super(title, year);
        this.fileSize = fileSize;
        this.format = format;
    }

    public void showInfo() {
        System.out.println("Digital Media: " + title + " (" + year + "), " + fileSize + "MB | Format: " + format);
    }

    public void borrow() {
        if (!isBorrowed) {
            isBorrowed = true;
            System.out.println("Digital media \"" + title + "\" berhasil dipinjam.");
        } else {
            System.out.println("Digital media ini sedang dipinjam!");
        }
    }

    public void returnItem() {
        if (isBorrowed) {
            isBorrowed = false;
            System.out.println("Digital media \"" + title + "\" berhasil dikembalikan.");
        } else {
            System.out.println("Digital media ini belum dipinjam.");
        }
    }
}
