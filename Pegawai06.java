import java.util.Scanner;
public class Pegawai06 {
    public static int cariJamTerbanyak(int[] jam){
        int max = jam[0];

        for (int i = 1; i < jam.length; i++){
            if (jam[i] > max){
                max = jam[i];
            }
        }
        return max;
    }


    public static String tentukanStatusLembur(int total) {
        if (total > 40) {
            return "LEMBUR";
        }
        return "TIDAK LEMBUR";
    }


        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Jumlah Pegawai: ");
            int totalPgw = Integer.parseInt(sc.nextLine().trim());

            int[][] jam = new int[totalPgw][5];
            String[] nama = new String[totalPgw];

            int totalJam = 0;
            for (int i = 0; i < totalPgw; i++){
                System.out.print("\nNama pegawai ke-" + (i + 1) + " : ");
                nama[i] = sc.nextLine();

                for (int j = 0; j < 5; j++){
                    System.out.print("Masukkan jam kerja hari ke-" + (j + 1) + ": ");
                    jam[i][j] = Integer.parseInt(sc.nextLine().trim());

                    while (jam[i][j] < 0 || jam[i][j] > 12){
                        System.out.println("Jam kerja tidak valid, Ulangi.");
                        System.out.print("Masukkan jam kerja hari ke-" + (j + 1) + ": ");
                        jam[i][j] = Integer.parseInt(sc.nextLine().trim());
                    }
                }
            }

            int[] totalHari = new int[5];
            System.out.println("===== REKAP PER PEGWAI =====");
            for (int i = 0; i < totalPgw; i++) {          
                int totalJamPgw = 0;                      

                for (int j = 0; j < 5; j++) {            
                    totalJamPgw += jam[i][j];             
                    totalHari[j] += jam[i][j];            
                }
                int terbanyak = cariJamTerbanyak(jam[i]);
                String status = tentukanStatusLembur(totalJamPgw);
                System.out.println(nama[i] + " | total: " + totalJamPgw + " + terbanyak: " + terbanyak + " | status: " + status);

            }

            System.out.println("\n===== REKAP TOTAL JAM KERJA =====");
            int hariMax = 0;
            for (int j = 0; j < 5; j++) {
                System.out.println("Total jam kerja hari ke-" + (j + 1) + ": " + totalHari[j]);
                if (totalHari[j] > totalHari[hariMax]) {
                    hariMax = j;
                }
            }
            System.out.println("Hari dengan total jam kerja terbanyak: Hari ke-" + (hariMax + 1) + " dengan total jam kerja: " + totalHari[hariMax]);
        }

}
