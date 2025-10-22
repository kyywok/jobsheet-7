import java.util.Scanner;

public class tugas1_04 {
    public static void main(String[] args) {
        double diskon = 0, tiket, totalharga, totaltiket = 0, seluruhharga = 0, hargatiket = 50000;
        Scanner input = new Scanner(System.in);

        do {
            System.out.print("masukkan berapa tiket yang ingin anda beli(ketik 0 jika sudah): ");
            tiket = input.nextDouble();

            if (tiket == 0) {
                System.out.println("input yang anda masukkan tidak valid,masukkan angka yang valid!");
                break;
            } else if (tiket < 1) {
                System.out.println("menghitung total");
                continue;
            }

            if (tiket >= 4 && tiket < 10) {
                diskon = tiket * hargatiket * 0.10;
            } else if (tiket >= 10) {
                diskon = tiket * hargatiket * 0.15;
            }

            totalharga = (tiket * hargatiket) - diskon;
            totaltiket += tiket;
            seluruhharga += totalharga;

            System.out.println("Total harga yang harus dibayar: Rp " + totalharga);
        } while (true);
        System.out.println("total tiket terjual hari ini: " + totaltiket);
        System.out.println("total pendapatan hari ini: " + seluruhharga);

    }
}
