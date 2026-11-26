import java.util.Scanner;

public class BioskopWithScanner16 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[][] penonton = new String[4][2];
        int menu;

        do {
            System.out.print("\nMenu:\n1. Input data penonton\n2. Tampilkan daftar penonton\n3. Exit\nMasukkan nomor menu: ");
            menu = sc.nextInt();
            sc.nextLine();

            switch (menu) {
                case 1:
                    System.out.println("INPUT DATA PENONTON");
                    String lanjut;
                    do {
                        System.out.print("Masukkan nama: ");
                        String nama = sc.nextLine();

                        int baris;
                        int kolom;
                        while (true) {
                            System.out.print("Masukkan baris (1-" + penonton.length + "): ");
                            baris = sc.nextInt();
                            System.out.print("Masukkan kolom (1-" + penonton[0].length + "): ");
                            kolom = sc.nextInt();
                            sc.nextLine();

                            if (baris < 1 || baris > penonton.length
                                    || kolom < 1 || kolom > penonton[0].length) {
                                System.out.println("Nomor baris atau kolom tidak valid.");
                            } else if (penonton[baris - 1][kolom - 1] != null) {
                                System.out.println("Kursi tersebut sudah terisi. Silakan pilih kursi lain.");
                            } else {
                                break;
                            }
                        }

                        penonton[baris - 1][kolom - 1] = nama;
                        System.out.print("Input penonton lainnya (y/n): ");
                        lanjut = sc.nextLine();
                    } while (lanjut.equalsIgnoreCase("y"));
                    break;

                case 2:
                    System.out.println("DAFTAR PENONTON");
                    for (int i = 0; i < penonton.length; i++) {
                        String[] daftarBaris = new String[penonton[i].length];
                        for (int j = 0; j < penonton[i].length; j++) {
                            daftarBaris[j] = penonton[i][j] == null ? "****" : penonton[i][j];
                        }
                        System.out.println("Penonton dalam baris ke-" + (i + 1) + " : "
                                + String.join(", ", daftarBaris));
                    }
                    break;

                case 3:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Pilihan menu tidak valid.");
                    break;
            }
        } while (menu != 3);

        sc.close();
    }
}