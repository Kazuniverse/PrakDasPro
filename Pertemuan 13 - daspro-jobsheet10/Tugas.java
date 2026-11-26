import java.util.Scanner;

public class Tugas {
    public static void main(String[] args) {
        final int RESPONDEN = 10;
        final int PERTANYAAN = 6;
        int[][] survey = new int[RESPONDEN][PERTANYAAN];
        Scanner input = new Scanner(System.in);

        for (int i = 0; i < RESPONDEN; i++) {
            for (int j = 0; j < PERTANYAAN; j++) {
                int nilai;
                do {
                    System.out.print("Responden " + (i + 1) + ", Pertanyaan " + (j + 1) + " (1-5): ");
                    nilai = input.nextInt();
                    if (nilai < 1 || nilai > 5) {
                        System.out.println("Nilai harus antara 1 sampai 5!");
                    }
                } while (nilai < 1 || nilai > 5);
                survey[i][j] = nilai;
            }
        }

        System.out.println("\n--- Rata-rata per Responden ---");
        for (int i = 0; i < RESPONDEN; i++) {
            int jumlah = 0;
            for (int j = 0; j < PERTANYAAN; j++) {
                jumlah += survey[i][j];
            }
            double rataResponden = (double) jumlah / PERTANYAAN;
            System.out.printf("Responden %d: %.2f%n", i + 1, rataResponden);
        }

        System.out.println("\n--- Rata-rata per Pertanyaan ---");
        for (int j = 0; j < PERTANYAAN; j++) {
            int jumlah = 0;
            for (int i = 0; i < RESPONDEN; i++) {
                jumlah += survey[i][j];
            }
            double rataPertanyaan = (double) jumlah / RESPONDEN;
            System.out.printf("Pertanyaan %d: %.2f%n", j + 1, rataPertanyaan);
        }

        input.close();
    }
}