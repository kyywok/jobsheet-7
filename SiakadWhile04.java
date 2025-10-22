import java.util.Scanner;
public class SiakadWhile04 {
    public static void main(String[] args) {
        int jumlah, nilai, i = 0;
        Scanner input = new Scanner(System.in);

        System.out.print("\nmasukkan jumlah mahasiswa = ");
        jumlah = input.nextInt();

        System.out.println("\n====== OUTPUT ======");

        while (i < jumlah) {
            i++;
            System.out.println("masukkan nilai mahasiswa ke " +i+ ": " );
            nilai = input.nextInt();

            if (nilai < 0 || nilai > 100) {
                System.out.println("nilai tidak valid, masukkan lagi nilai yang valid");
                System.out.println("------------------------");
                continue;
                
            }

            if (nilai > 80 && nilai <= 100) {
                System.out.println("nilai mahasiswa ke " +(i + 1)+ " adalah A");
            } else if (nilai > 73 && nilai <= 80) {
                System.out.println("nilai mahasiswa ke " +(i + 1)+ " adalah B+");
            } else if (nilai > 65 && nilai <= 73) {
                System.out.println("nilai mahasiswa ke " +(i + 1)+ " adalah B");
            } else if  (nilai > 60 && nilai <= 65) {
                System.out.println("nilai mahasiswa ke " +(i + 1)+ " adalah C+");
            } else if  (nilai > 50 && nilai <= 60) {
                System.out.println("nilai mahasiswa ke " +(i + 1)+ " adalah C");
            } else if  (nilai > 39 && nilai <= 50) {
                System.out.println("nilai mahasiswa ke " +(i + 1)+ " adalah D");
            } else {
                System.out.println("nilai mahasiswa ke " +(i+1)+ " adalah E");
            }

            if (nilai > 80 && nilai <= 100) {
                System.out.println("kerja bagus, pertahankan nilai");
            }

            if (nilai > 60) {
                System.out.println("mahasiswa lulus");
            } else {
                System.out.println("mahasiswa tidak lulus");
            }
            System.out.println("---------------------------");
        }
        
    }
    
}
