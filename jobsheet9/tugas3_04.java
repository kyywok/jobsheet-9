import java.util.Scanner;

public class tugas3_04 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int hasil = 0;
        String[] menu = new String[] { "nasi goreng", "mie goreng", "cappucino", "kentang goreng" };

        for (int j = 0; j < menu.length; j++) {
            System.out.println((j + 1) + ". " + menu[j]);
        }
        System.out.print("masukkan nama makanan/minuman yang ingin dipesan : ");
        String pesanan = input.next();

        boolean ketemu = false;
        for (int i = 0; i < menu.length; i++) {
            if (menu[i].equalsIgnoreCase(pesanan)) {
                ketemu = true;
                break;
            }
        }

        if (ketemu == true) {
            System.out.println(pesanan + " tersedia di menu");
        } else {
            System.out.println(pesanan + " tidak ada di menu");

        }
    }
}
