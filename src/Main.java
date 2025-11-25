import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        LibraryItem[] items = {
            new Book("Clean Code", 2008, "Robert Martin"),
            new Magazine("National Geographic", 2023, "Edisi November"),
            new DigitalMedia("Data Science Series", 2021, 500, "PDF")
        };

        System.out.println("=== Sistem Perpustakaan ===");
        System.out.println("\nDaftar Item:\n");

        for (int i = 0; i < items.length; i++) {
            System.out.print((i + 1) + ". ");
            items[i].showInfo();
        }

        System.out.print("\nPilih item (1/2/3): ");
        int pilih = input.nextInt();
        LibraryItem selectedItem = items[pilih - 1];

        System.out.println("\nAksi:\n1. Pinjam\n2. Kembalikan");
        System.out.print("Masukkan pilihan: ");
        int aksi = input.nextInt();

        Borrowable borrowItem = (Borrowable) selectedItem;

        if (aksi == 1) {
            borrowItem.borrow();
        } else if (aksi == 2) {
            borrowItem.returnItem();
        } else {
            System.out.println("Pilihan tidak valid.");
        }

        input.close();
    }
}
