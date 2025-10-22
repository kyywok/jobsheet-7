import java.util.Scanner;

public class tugas2_04 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int mobil = 3000;
        int motor = 2000;
        int jenis, durasi, total = 0, tetap = 12500;

        System.out.println("\njenis kendaraan 1 = mobil, 2 = motor, 0 = keluar");

        do {
            System.out.print("masukkan jenis kendaraan: ");
            jenis = input.nextInt();

            if (jenis == 0) {
                break;
            } else if (jenis != 1 && jenis != 2) {
                System.out.println("input yang anda masukkan tidak valid");
                continue;
            }

            System.out.print("masukkan lama durasi parki(jam): ");
            durasi = input.nextInt();

            if (durasi > 5) {
                total += 12500;
            } else if (jenis == 1) {
                total += durasi * mobil;
            } else if (jenis == 2) {
                total += durasi * motor;
            }

            System.out.println("harga parkir yang harus anda bayar: " + total);
            System.out.println("---------------------------------");

        } while (true);
    }
}
