import java.util.Scanner;

public class SiakadFor04 {
    public static void main (String[] args) {
        double nilai, tertinggi = 0, terendah = 100;
        Scanner sc = new Scanner(System.in);

        for (int i = 1; i <= 10; i++) {
            System.out.print("masukkan nilai mahasiswa ke " +i+ ": ");
            nilai = sc.nextDouble();

            if (nilai > tertinggi) {
                tertinggi = nilai;
            } else if(nilai < terendah) {
                terendah = nilai;
            }
        }
        System.out.println("nilai tertinggi adalah " + tertinggi);
        System.out.println("nilai terendah adalah " + terendah);
    }
}