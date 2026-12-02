import java.util.Scanner;

public class Pegawai_24 {
    public static int cariJamTerbanyak(int[] jamPegawai) {
        int max = jamPegawai[0];
        for (int i = 1; i < jamPegawai.length; i++) {
            if (jamPegawai[i] > max) {
                max = jamPegawai[i];
            }
        }
        return max;
    }

    public static String tentukanStatusLembur(int totalJam) {
        if (totalJam > 40) {
            return "LEMBUR";
        }
        return "TIDAK LEMBUR";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah pegawai: ");
        int jumlahPegawai = sc.nextInt();
        sc.nextLine();

        String[] namaPegawai = new String[jumlahPegawai];
        int[][] jamKerja = new int[jumlahPegawai][5];

        for (int i = 0; i < jumlahPegawai; i++) {
            System.out.print("\nNama pegawai ke-" + (i + 1) + ": ");
            namaPegawai[i] = sc.nextLine();

            for (int h = 0; h < 5; h++) {
                while (true) {
                    System.out.print("  Jam kerja hari " + (h + 1) + " (0-12): ");
                    int jam = sc.nextInt();
                    if (jam >= 0 && jam <= 12) {
                        jamKerja[i][h] = jam;
                        break;
                    }
                    System.out.println("Jam tidak valid, ulangi!");
                }
            }
            sc.nextLine();
        }

        System.out.println("\n=== Rekap Per Pegawai ===");
        for (int i = 0; i < jumlahPegawai; i++) {
            int total = 0;
            for (int h = 0; h < 5; h++) {
                total += jamKerja[i][h];
            }
            int terbanyak = cariJamTerbanyak(jamKerja[i]);
            String status = tentukanStatusLembur(total);
            System.out.println(namaPegawai[i] + " | Total: " + total + " jam | Terbanyak: " + terbanyak + " jam | Status: " + status);
        }

        System.out.println("\n=== Rekap Per Hari ===");
        int hariTertinggi = 0;
        int maxTotalHari = -1;
        for (int h = 0; h < 5; h++) {
            int totalHari = 0;
            for (int i = 0; i < jumlahPegawai; i++) {
                totalHari += jamKerja[i][h];
            }
            System.out.println("Total jam kerja hari " + (h + 1) + ": " + totalHari);
            if (totalHari > maxTotalHari) {
                maxTotalHari = totalHari;
                hariTertinggi = h + 1;
            }
        }
        System.out.println("Hari dengan total jam kerja tertinggi: Hari " + hariTertinggi + " (" + maxTotalHari + " jam)");

        sc.close();
    }
}
