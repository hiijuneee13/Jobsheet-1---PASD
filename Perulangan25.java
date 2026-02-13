import java.util.Scanner;

public class Perulangan25 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        long nim;
        int n;

        System.out.print("Masukkan NIM Anda: ");
        nim = sc.nextLong();
        n = (int) (nim % 100);

        System.out.println("nilai n = " + n);
        System.out.print("output: ");

        for (int i = 1; i <= n; i++) {
            if (i == 10 || i == 15) {
                continue;
            }

            if (i % 3 == 0) {
                System.out.print("#");
            } else if (i % 2 == 1) {
                System.out.print("*");
            } else {
                System.out.print(i + " ");
            }
        }
    }
}