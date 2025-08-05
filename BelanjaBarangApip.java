
import java.util.Scanner;

public class BelanjaBarangApip {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        System.out.println("masukkan nama barang");
        String barang1 = input.nextLine();
        System.out.println("masukan harga "+barang1);
        double harga1 = input.nextDouble();

        System.out.println("masukkan nama barang ke 2");
        String barang2 = input.next();
        System.out.println("masukan harga "+barang2);
        double harga2 = input.nextDouble();
    
        System.out.println("nama barang: "+barang1 + " | harga: RP."+harga1);
        System.out.println("nama barang: "+barang2 + " | harga: RP."+harga2);
    }
}
