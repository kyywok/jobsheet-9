import java.util.Scanner;

public class tugas2_04 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int total = 0;

        System.out.print("masukkan jumlah pesanan : ");
        int jumlah = input.nextInt();
        String[] pesanan = new String[jumlah];
        int[] harga = new int[jumlah];

        for (int i = 0; i < jumlah; i++) {
            System.out.print("masukkan nama makanan/minuman : ");
            pesanan[i] = input.next();
            System.out.print("masukkan harga : ");
            harga[i] = input.nextInt();

            total += harga[i];

        }

        System.out.println("total harga adalah : " + total);

        for (int j = 0; j < jumlah; j++) {
            System.out.println("harga dari pesanan " + (j + 1) + " adalah : " + pesanan[j]);
        }
    }
}
