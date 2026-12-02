import java.util.Scanner;

public class RekapLaundry16 {
    static Scanner sc = new Scanner(System.in);

    static void inputCucian(int[][] data, String[] layanan, int jmlHari) {
        for (int i = 0; i < layanan.length; i++) {
            System.out.println("\nInput berat cucian untuk layanan: " + layanan[i]);
            for (int j = 0; j < jmlHari; j++) {
                System.out.print("  Hari ke-" + (j + 1) + " (kg): ");
                data[i][j] = sc.nextInt();
            }
        }
    }

    static void tampilTabel(int[][] data, String[] layanan, int[] harga, int jmlHari) {
        System.out.println("\n=======================================================================================");
        System.out.printf("%-15s | %-10s |", "Layanan", "Harga/kg");
        for (int j = 0; j < jmlHari; j++) {
            System.out.printf(" Hari-%-2d |", (j + 1));
        }
        System.out.println("\n=======================================================================================");

        for (int i = 0; i < layanan.length; i++) {
            System.out.printf("%-15s | Rp%-8d |", layanan[i], harga[i]);
            for (int j = 0; j < jmlHari; j++) {
                System.out.printf(" %-7d |", data[i][j]);
            }
            System.out.println();
        }
        System.out.println("=======================================================================================");
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    static void tampilLayananTertinggi(int[][] data, String[] layanan) {
        int idxMax = 0;
        int maxBerat = totalPerLayanan(data, 0);

        for (int i = 1; i < layanan.length; i++) {
            int total = totalPerLayanan(data, i);
            if (total > maxBerat) {
                maxBerat = total;
                idxMax = i;
            }
        }
        System.out.println("Layanan dengan berat tertinggi : " + layanan[idxMax] + " (" + maxBerat + " kg)");
    }

    static int hariTersibuk(int[][] data) {
        int idxHariMax = 0;
        int maxBeratHari = 0;

        for (int j = 0; j < data[0].length; j++) {
            int totalHari = 0;
            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }
            if (totalHari > maxBeratHari) {
                maxBeratHari = totalHari;
                idxHariMax = j;
            }
        }
        return idxHariMax;
    }

    static void tampilPendapatan(int[][] data, String[] layanan, int[] harga) {
        System.out.println("\n=== PENDAPATAN PER LAYANAN ===");
        int totalPendapatan = 0;
        for (int i = 0; i < layanan.length; i++) {
            int berat = totalPerLayanan(data, i);
            int pendapatan = berat * harga[i];
            totalPendapatan += pendapatan;
            System.out.printf("%-15s (%3d kg) : Rp%,d\n", layanan[i], berat, pendapatan);
        }
        System.out.printf("Total Pendapatan Keseluruhan : Rp%,d\n", totalPendapatan);
    }

    public static void main(String[] args) {
        System.out.print("Masukkan jumlah jenis layanan: ");
        int jmlLayanan = sc.nextInt();
        System.out.print("Masukkan jumlah hari rekap: ");
        int jmlHari = sc.nextInt();
        sc.nextLine();

        String[] layanan = new String[jmlLayanan];
        int[] harga = new int[jmlLayanan];
        int[][] dataCucian = new int[jmlLayanan][jmlHari];

        for (int i = 0; i < jmlLayanan; i++) {
            System.out.print("\nNama layanan ke-" + (i + 1) + ": ");
            layanan[i] = sc.nextLine();
            System.out.print("Harga per kg (" + layanan[i] + "): Rp");
            harga[i] = sc.nextInt();
            sc.nextLine();
        }

        inputCucian(dataCucian, layanan, jmlHari);
        tampilTabel(dataCucian, layanan, harga, jmlHari);
        tampilLayananTertinggi(dataCucian, layanan);

        int idxSibuk = hariTersibuk(dataCucian);
        System.out.println("Hari tersibuk                  : Hari ke-" + (idxSibuk + 1));

        tampilPendapatan(dataCucian, layanan, harga);
    }
}