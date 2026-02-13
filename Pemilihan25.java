import java.util.Scanner;

public class Pemilihan25 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int nilaitugas, nilaiquiz, nilaiuts, nilaiuas;
        Double nilaiAkhir;
        String nilaiHuruf;
        String Status;

        System.out.println("Progam menghitung nilai akhir");
        System.out.println("===========================");

        System.out.print("Masukkan nilai tugas : ");
        int tugas = sc.nextInt();

        System.out.print("Masukkan nilai quiz  : ");
        int quiz = sc.nextInt();

        System.out.print("Masukkan nilai uts   : ");
        int uts = sc.nextInt();

        System.out.print("Masukkan nilai uas   : ");
        int uas = sc.nextInt();

        if (tugas < 0 || tugas > 100 ||
            quiz < 0 || quiz > 100 ||
            uts < 0 || uts > 100 ||
            uas < 0 || uas > 100) {

            System.out.println("nilai tidak valid");
            sc.close();
            return;
        }

        nilaiAkhir = (0.2 * tugas) + (0.2 * quiz) + (0.3 * uts) + (0.3 * uas);
        if (nilaiAkhir > 80) {
            nilaiHuruf = "A";
        } else if (nilaiAkhir > 73) {
            nilaiHuruf = "B+";
        } else if (nilaiAkhir > 65) {
            nilaiHuruf = "B";
        } else if (nilaiAkhir > 60) {
            nilaiHuruf = "C+";
        } else if (nilaiAkhir > 50) {
            nilaiHuruf = "C";
        } else if (nilaiAkhir > 39) {
            nilaiHuruf = "D";
        } else {
            nilaiHuruf = "E";
        }

        Status = (nilaiAkhir >= 50) ? "Lulus" : "Tidak Lulus";
        System.out.println("Nilai Akhir: " + nilaiAkhir);
        System.out.println("Nilai Huruf: " + nilaiHuruf);
        System.out.println("Status: " + Status);

        if (nilaiHuruf.equals("A") ||
            nilaiHuruf.equals("B") ||
            nilaiHuruf.equals("B+") ||
            nilaiHuruf.equals("C+") ||
            nilaiHuruf.equals("C+")) {
            Status = "Lulus";
        } else {
            Status = "Tidak Lulus";
        }

        System.out.println("============================");
        System.out.println("NIlai Akhir: " + nilaiAkhir);
        System.out.println("Nilai Huruf: " + nilaiHuruf);
        System.out.println("============================");
        System.out.println("Status Akhir: " + Status);
        sc.close();
    }
}
