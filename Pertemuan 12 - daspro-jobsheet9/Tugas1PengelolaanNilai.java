import java.util.Scanner;

public class Tugas1PengelolaanNilai {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan banyak nilai mahasiswa: ");
        int jumlah = input.nextInt();
        if (jumlah <= 0) {
            System.out.println("Jumlah nilai harus lebih dari 0.");
            input.close();
            return;
        }

        int[] nilai = new int[jumlah];
        int total = 0;

        for (int i = 0; i < nilai.length; i++) {
            System.out.print("Masukkan nilai mahasiswa ke-" + (i + 1) + ": ");
            nilai[i] = input.nextInt();
            total += nilai[i];
        }

        int tertinggi = nilai[0];
        int terendah = nilai[0];
        int jumlahLulus = 0;

        System.out.println("\nDaftar Nilai Mahasiswa");
        System.out.println("----------------------");
        for (int i = 0; i < nilai.length; i++) {
            String status = nilai[i] > 70 ? "LULUS" : "TIDAK LULUS";
            System.out.println("Mahasiswa ke-" + (i + 1) + ": "
                    + nilai[i] + " (" + status + ")");

            if (nilai[i] > 70) {
                jumlahLulus++;
            }
            if (nilai[i] > tertinggi) {
                tertinggi = nilai[i];
            }
            if (nilai[i] < terendah) {
                terendah = nilai[i];
            }
        }

        double rataRata = (double) total / nilai.length;
        System.out.println("\nRingkasan Nilai");
        System.out.println("Total nilai: " + total);
        System.out.println("Rata-rata: " + rataRata);
        System.out.println("Nilai tertinggi: " + tertinggi);
        System.out.println("Nilai terendah: " + terendah);
        System.out.println("Jumlah mahasiswa lulus: " + jumlahLulus);
        System.out.println("Jumlah mahasiswa tidak lulus: " + (nilai.length - jumlahLulus));

        input.close();
    }
}
