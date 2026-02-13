import java.util.Scanner;

public class Array25 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int jumlahMK = 8    ;

        String[] namaMK = {
            "Pancasila",
            "Konsep Teknologi Informasi",
            "CTS",
            "Mateamatika Dasar",
            "Bahasa Inggris",
            "Dasar Pemrograman",
            "Praktikum Dasar Pemrograman",
            "Keselamatan dan Kesehatan Kerja"
        };

        double[] nilaiAngka = new double[jumlahMK];
        String[] nilaiHuruf = new String[jumlahMK];
        double[] nilaiSetara = new double[jumlahMK];
        double totalNilai = 0;
        int totalSKS = 0;

        int[] sks = {2, 3, 3, 3, 3, 2, 2, 3};

        System.out.println("Progam Menghitung IPK Mahasiswa");
        System.out.println("===============================");

        for (int i = 0; i < jumlahMK; i++) {
            System.out.print("Masukkan nilai angka untuk " + namaMK[i] + ": ");
            nilaiAngka[i] = sc.nextDouble();
            if (nilaiAngka[i] > 85) {
                nilaiHuruf[i] = "A";
                nilaiSetara[i] = 4.0;
            } else if (nilaiAngka[i] > 73) {
                nilaiHuruf[i] = "B+";
                nilaiSetara[i] = 3.5;
            } else if (nilaiAngka[i] > 65) {
                nilaiHuruf[i] = "B";
                nilaiSetara[i] = 3.0;
            } else if (nilaiAngka[i] > 60) {
                nilaiHuruf[i] = "C+";
                nilaiSetara[i] = 2.5;
            } else if (nilaiAngka[i] > 50) {
                nilaiHuruf[i] = "C";
                nilaiSetara[i] = 2.0;
            } else if (nilaiAngka[i] > 39) {
                nilaiHuruf[i] = "D";
                nilaiSetara[i] = 1.3;
            } else {
                nilaiHuruf[i] = "E";
                nilaiSetara[i] = 1.0;
            }
        }
          
        int i;
        totalNilai = 0;
        totalSKS = 0;
        for (i = 0; i < jumlahMK; i++) {
            totalNilai = totalNilai + (nilaiSetara[i] * sks[i]);
            totalSKS += sks[i];
        }
        double ipk = totalNilai / totalSKS;
        System.out.println();

        System.out.println("====================================");
        System.out.println("Hasil konversi nilai");
        System.out.println("====================================");

        System.out.printf("%-40s %-15s %-12s %-12s\n", "Mata Kuliah", "Nilai Angka", "Nilai Huruf", "Nilai Setara");
        for (i = 0; i < jumlahMK; i++) {
            System.out.printf("%-40s %-15.2f %-12s %-12.2f\n", namaMK[i], nilaiAngka[i], nilaiHuruf[i], nilaiSetara[i]);
        }
        System.out.println("====================================");
        System.out.println("IPK Mahasiswa: " + ipk);
        sc.close();
    }
}