import java.util.Scanner;

public class Tugas116 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        do {
            System.out.print("Masukkan nilai n (minimal 1) = ");
            n = sc.nextInt();
            if (n < 1) {
                System.out.println("Nilai n harus minimal 1.");
            }
        } while (n < 1);

        long totalAngka = 0;
        for (int baris = 1; baris <= n; baris++) {
            for (int angka = 1; angka <= baris; angka++) {
                System.out.print(angka);
                totalAngka++;
            }
            System.out.println();
        }
        System.out.println("Total angka tercetak: " + totalAngka);
        sc.close();
    }
}
