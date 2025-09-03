import java.util.Scanner;

public class Kasir {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Minta data pembelian
        System.out.print("Beli beras berapa kilo? ");
        double jumlahBeras = input.nextDouble();

        System.out.print("Harga beras per kilo berapa? ");
        double hargaPerKg = input.nextDouble();

 
        double totalHarga = jumlahBeras * hargaPerKg;

        double diskon = totalHarga * 0.10;
        double hargaSetelahDiskon = totalHarga - diskon;

        System.out.println("\n=== Rincian Belanja ===");
        System.out.println("Total sebelum diskon : Rp " + totalHarga);
        System.out.println("Potongan harga : Rp " + diskon);
        System.out.println("Total setelah diskon : Rp " + hargaSetelahDiskon);

        input.close();
    }
}
