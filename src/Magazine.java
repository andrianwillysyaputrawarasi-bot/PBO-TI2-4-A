public class Magazine extends LibraryItem implements Borrowable {

    private String edition;
    private boolean isBorrowed = false;

    public Magazine(String title, int year, String edition) {
        super(title, year);
        this.edition = edition;
    }

    public void showInfo() {
        System.out.println("Majalah: " + title + " (" + year + "), Edisi: " + edition);
    }

    public void borrow() {
        if (!isBorrowed) {
            isBorrowed = true;
            System.out.println("Majalah \"" + title + "\" berhasil dipinjam.");
        } else {
            System.out.println("Majalah ini sedang dipinjam!");
        }
    }

    public void returnItem() {
        if (isBorrowed) {
            isBorrowed = false;
            System.out.println("Majalah \"" + title + "\" berhasil dikembalikan.");
        } else {
            System.out.println("Majalah ini belum dipinjam.");
        }
    }
}
