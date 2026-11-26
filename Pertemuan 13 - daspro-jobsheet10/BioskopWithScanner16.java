import java.util.Scanner;
/**
 * BioskopWithScanner21
 */
public class BioskopWithScanner16 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int baris, kolom, barisSudah = -1, kolomSudah = -1;
        String penonton [][] = new String [4][2];

        System.out.print("Menu : \n1. Input data penonton \n2. Tampilkan Daftar Penonton \n3. Exit\nMasukkan Nomor Menu : ");
        int menu = sc.nextInt();

        switch (menu) {
            case 1:
                do {
                    System.out.println("INPUT DATA PENONTON");
                    sc.nextLine();
                    System.out.print("Masukkan Nama : ");
                    String nama = sc.nextLine();
                    System.out.print("Masukkan Baris : ");
                    baris = sc.nextInt();
                    System.out.print("Masukkan Kolom : ");
                    kolom = sc.nextInt();

                    while (barisSudah == baris && kolomSudah == kolom){
                        System.out.println("kursi tersebut.\nSilahkan pilih kursi lain");
                        System.out.print("Masukkan Baris : ");
                        baris = sc.nextInt();
                        System.out.print("Masukkan Kolom : ");
                        kolom = sc.nextInt();
                    }

                    penonton [baris -1][kolom -1] = nama;
                    barisSudah = baris;
                    kolomSudah = kolom;

                    System.out.print("Input penonton lainnya (y/n) : ");
                    String next = sc.next();
                    if (next.equalsIgnoreCase("n")){
                        break;
                    }

                } while (true);
                break;

            case 2:
                System.out.println("DAFTAR PENONTON");
                for (int i = 0 ; i < penonton.length ; i++){
                    for (int j = 0 ; j < 2 ; j++){
                        if (penonton [i][j] == null){
                            penonton [i][j] = "****";
                        }
                    }
                    System.out.println("Penonton dalam baris ke-" + (i+1) + " : " + String.join(", ", penonton [i]));
                }
                break;

            case 3:
                System.out.println("Exiting...");
                break;

            default:
                System.out.println("Invalid menu option. Please try again.");
        }
    }
}