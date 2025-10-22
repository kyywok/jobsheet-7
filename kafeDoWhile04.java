import java.util.Scanner;
public class kafeDoWhile04 {
    public static void main(String[] args) {
        int kopi, teh, roti, total;
        int hargakopi = 12000;
        int hargaroti = 20000;
        int hargateh = 7000;
        String nama;
        Scanner input = new Scanner(System.in);

        do { 
            System.out.print("masukkan nama (ketik 'batal' untuk keluar): ");
            nama = input.next();

            if (nama.equalsIgnoreCase("batal")) {
                System.out.print("transaksi dibatalkan");
                break;
            }

            System.out.print("masukkan jumlah roti: ");
            roti = input.nextInt();
            System.out.print("masukkan jumlah teh: ");
            teh = input.nextInt();
            System.out.print("masukkan jumlah kopi: ");
            kopi = input.nextInt();
            total = (kopi * hargakopi)+(teh * hargateh)+(roti * hargaroti);
            System.out.println("toal harga: " +total);

        } while (true);

        System.out.println("transaksi selesai");
    }
}
