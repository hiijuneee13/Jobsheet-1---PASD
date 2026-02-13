import java.util.Scanner;

public class Tugas2_25 {
    static void inputJadwal(String[][] jadwal, int n) {
        Scanner sc = new Scanner(System.in);

        for (int i = 0; i < n; i++) {
            System.out.println("Data Jadwal ke-" + (i + 1));

            System.out.print("Masukkan Nama Mata Kuliah: ");
            jadwal[i][0] = sc.nextLine();

            System.out.print("Ruang: ");
            jadwal[i][1] = sc.nextLine();

            System.out.print("Hari: ");
            jadwal[i][2] = sc.nextLine();

            System.out.print("Jam: ");
            jadwal[i][3] = sc.nextLine();

            System.out.println();
        }
    
    }

    static void tampilSemua(String[][] jadwal, int n) {
        System.out.println("Jadwal Kuliah Semua Mata Kuliah");
        System.out.println("=====================================================");
        System.out.printf("%-25s %-10s %-10s %-10s\n", "Mata Kuliah", "Ruang", "Hari", "Jam");
        System.out.println("=====================================================");

        for (int i = 0; i < n; i++) {
            System.out.printf("%-25s %-10s %-10s %-10s\n",
            jadwal[i][0], jadwal[i][1], jadwal[i][2], jadwal[i][3]);
        }
    }

    static void tampilHari(String[][] jadwal, int n, String hariCari) {
        boolean ada = false;

        System.out.println("Jadwal Kuliah pada hari " + hariCari);
        System.out.println("=====================================================");
        System.out.printf("%-25s %-10s %-10s %-10s\n", "Mata Kuliah", "Ruang", "Hari", "Jam");
        System.out.println("=====================================================");

        for (int i = 0; i < n; i++) {
            if (jadwal[i][2].equalsIgnoreCase(hariCari)) {
                System.out.printf("%-25s %-10s %-10s %-10s\n",
                jadwal[i][0], jadwal[i][1], jadwal[i][2], jadwal[i][3]);
                ada = true;
            }
        }
        if (!ada) {
            System.out.println("Tidak ada jadwal kuliah pada hari " + hariCari);
        }
    }
    static void tampilMK(String[][] jadwal, int n, String mkCari) {
        boolean ada = false;

        System.out.println("Jadwal Kuliah untuk Mata Kuliah " + mkCari);
        System.out.println("=====================================================");
        System.out.printf("%-25s %-10s %-10s %-10s\n", "Mata Kuliah", "Ruang", "Hari", "Jam");
        System.out.println("=====================================================");

        for (int i = 0; i < n; i++) {
            if (jadwal[i][0].equalsIgnoreCase(mkCari)) {
                System.out.printf("%-25s %-10s %-10s %-10s\n",
                jadwal[i][0], jadwal[i][1], jadwal[i][2], jadwal[i][3]);
                ada = true;
            }
        }
        if (!ada) {
            System.out.println("Mata Kuliah " + mkCari + " tidak ditemukan dalam jadwal.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah mata kuliah: ");
        int n = sc.nextInt();
        sc.nextLine(); 

        String[][] jadwal = new String[n][4];

        inputJadwal(jadwal, n);

        tampilSemua(jadwal, n);

        System.out.print("\nMasukkan hari yang ingin dicari: ");
        String hariCari = sc.nextLine();
        tampilHari(jadwal, n, hariCari);

        System.out.print("\nMasukkan mata kuliah yang ingin dicari: ");
        String mkCari = sc.nextLine();
        tampilMK(jadwal, n, mkCari);

        sc.close();
    }
}