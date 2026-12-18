import java.util.Scanner;

public class NilaiMhs24 {
    public static double hitungNilaiAkhir(double kuis, double uts, double uas, double rataTugas) {
        return (0.35 * kuis) + (0.15 * uts) + (0.30 * uas) + (0.20 * rataTugas);
    }

    public static String tentukanStatus(double na) {
        if (na > 50) {
            return "LULUS";
        }
        return "TIDAK LULUS";
    }

    static double inputNilaiValid(Scanner sc, String label) {
        while (true) {
            System.out.print("  " + label + " (0-100): ");
            double nilai = sc.nextDouble();
            if (nilai >= 0 && nilai <= 100) {
                return nilai;
            }
            System.out.println("  Nilai tidak valid, ulangi!");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int jumlahMhs = 0;
        int jumlahLulus = 0;
        int jumlahTidakLulus = 0;
        char lanjut;

        do {
            System.out.print("\nNama mahasiswa: ");
            String nama = sc.nextLine();

            double kuis = inputNilaiValid(sc, "Nilai Kuis");
            double uts = inputNilaiValid(sc, "Nilai UTS");
            double uas = inputNilaiValid(sc, "Nilai UAS");

            double totalTugas = 0;
            for (int i = 0; i < 5; i++) {
                totalTugas += inputNilaiValid(sc, "Nilai Tugas " + (i + 1));
            }
            double rataTugas = totalTugas / 5;

            double na = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
            String status = tentukanStatus(na);

            jumlahMhs++;
            if (status.equals("LULUS")) {
                jumlahLulus++;
            } else {
                jumlahTidakLulus++;
            }

            System.out.printf("Hasil %s -> NA: %.2f | Status: %s%n", nama, na, status);

            System.out.print("Tambah mahasiswa? (y/t): ");
            lanjut = sc.next().charAt(0);
            sc.nextLine();
        } while (lanjut == 'y' || lanjut == 'Y');

        System.out.println("\n=== Ringkasan Kelas ===");
        System.out.println("Jumlah mahasiswa  : " + jumlahMhs);
        System.out.println("Jumlah lulus      : " + jumlahLulus);
        System.out.println("Jumlah tidak lulus: " + jumlahTidakLulus);

        sc.close();
    }
}
