import java.util.Scanner;
public class nilaiMhs06 {

    public static double hitungNilaiAkhir( double kuis, double uts, double uas, double rataTugas){
        return 0.35 * kuis + 0.15 * uts + 0.30 * uas + 0.20 * rataTugas;
    }

    public static String tentukanStatus(double na){
        if (na >= 50){
            return "LULUS";
        } 
        return "TIDAK LULUS";
    }

    public static double inputNilai(Scanner sc, String label){
        double nilai;
        do {
            System.out.print(label + " (0-100): ");
            nilai = sc.nextDouble();
            if (nilai < 0 || nilai > 100){
                System.out.println("Nilai tidak valid, Ulangi.");
            }
        } while (nilai < 0 || nilai > 100);
        return nilai;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double kuis, uts, uas, rataRataTugas, na, nilai;
        String nama, status, lagi;
        int jmlLulus = 0, jmlTidakLulus = 0, jmlMhs = 0, jumlahTugas, i, tugas[];

        do {
            System.out.print("\nMasukkan nama mahasiswa: ");
            nama = sc.nextLine();

            do {
                System.out.println("Masukkan nilai kuis mahasiswa " + nama);
                kuis = inputNilai(sc, "Kuis");
                if (kuis < 0 || kuis > 100){
                    System.out.println("Nilai tidak valid, Ulangi.");
                }
            } while (kuis < 0 || kuis > 100);

            do {
                System.out.print("Masukkan nilai uts mahasiswa " + nama + ": ");
                uts = sc.nextDouble();
                if (uts < 0 || uts > 100){
                    System.out.println("Nilai tidak valid, Ulangi.");
                }
            } while (uts < 0 || uts > 100);

            do {
                System.out.print("Masukkan nilai uas mahasiswa " + nama + ": ");
                uas = sc.nextDouble();
                if (uas < 0 || uas > 100){
                    System.out.println("Nilai tidak valid, Ulangi.");
                }
            } while (uas < 0 || uas > 100);

            jumlahTugas = 0;
            for (i = 0; i < 4; i++) {
                do {
                    System.out.print("Masukkan nilai tugas ke-" + (i + 1) + " mahasiswa " + nama + ": ");
                    nilai = sc.nextDouble();
                    if (nilai < 0 || nilai > 100){
                        System.out.println("Nilai tidak valid, Ulangi.");
                    }
                } while (nilai < 0 || nilai > 100);
                jumlahTugas += nilai;
            }

            rataRataTugas = jumlahTugas / 5.0;
            na = hitungNilaiAkhir(kuis, uts, uas, rataRataTugas);
            status = tentukanStatus(na);
            System.out.println("Nilai akhir mahasiswa " + nama + ": " + na);
            System.out.println("Status mahasiswa " + nama + ": " + status);

            jmlMhs++;
            if (status.equals("LULUS")) {
                jmlLulus++;
            } else {
                jmlTidakLulus++;
            }

            System.out.print("Apakah ingin memasukkan data mahasiswa lain? (yes/no): ");
            lagi = sc.nextLine().trim();
            
        } while (lagi.equalsIgnoreCase("yes"));   
    } 
}