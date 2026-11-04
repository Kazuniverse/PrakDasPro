import java.util.Scanner;

public class Tugas2PemesananKafe {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] menu = {
            "Nasi Goreng", "Mie Goreng", "Roti Bakar", "Kentang Goreng",
            "Teh Tarik", "Cappucino", "Chocolate Ice"
        };
        int[] harga = {15000, 13000, 10000, 12000, 8000, 18000, 20000};

        System.out.println("=== Kafe Kampus ===");
        System.out.print("Cari menu untuk melihat harga: ");
        String menuDicari = input.nextLine().trim();
        int indeksCari = cariMenu(menu, menuDicari);

        if (indeksCari >= 0) {
            System.out.printf("Harga %s: Rp%d%n", menu[indeksCari], harga[indeksCari]);
        } else {
            System.out.println("Menu \"" + menuDicari + "\" tidak tersedia.");
        }

        System.out.print("\nMasukkan jumlah item yang ingin dipesan: ");
        int jumlahPesanan = input.nextInt();
        input.nextLine();
        if (jumlahPesanan < 0) {
            System.out.println("Jumlah pesanan tidak boleh negatif.");
            input.close();
            return;
        }

        String[] pesanan = new String[jumlahPesanan];
        int[] hargaPesanan = new int[jumlahPesanan];
        int totalBiaya = 0;

        for (int i = 0; i < pesanan.length; i++) {
            while (true) {
                System.out.print("Masukkan nama menu untuk item ke-" + (i + 1) + ": ");
                String pilihan = input.nextLine().trim();
                int indeksMenu = cariMenu(menu, pilihan);

                if (indeksMenu >= 0) {
                    pesanan[i] = menu[indeksMenu];
                    hargaPesanan[i] = harga[indeksMenu];
                    totalBiaya += hargaPesanan[i];
                    break;
                }

                System.out.println("Menu \"" + pilihan
                        + "\" tidak tersedia. Silakan pilih menu yang ada.");
            }
        }

        System.out.println("\nDaftar Pesanan");
        System.out.println("------------------------------------------------");
        System.out.printf("%-4s %-22s %12s%n", "No.", "Menu", "Harga");
        System.out.println("------------------------------------------------");
        for (int i = 0; i < pesanan.length; i++) {
            System.out.printf("%-4d %-22s Rp%10d%n",
                    i + 1, pesanan[i], hargaPesanan[i]);
        }
        System.out.println("------------------------------------------------");
        System.out.printf("%-27s Rp%10d%n", "Total biaya:", totalBiaya);

        input.close();
    }

    private static int cariMenu(String[] menu, String namaDicari) {
        for (int i = 0; i < menu.length; i++) {
            if (menu[i].equalsIgnoreCase(namaDicari)) {
                return i;
            }
        }
        return -1;
    }
}
