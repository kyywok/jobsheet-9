import java.util.Scanner;

public class searchnilai04 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("masukkan nilai yang akan diinput : ");
        int diinput = input.nextInt();
        int[] arrNilai = new int[diinput];

        for (int u = 0; u < arrNilai.length; u++) {
            System.out.print("masukkan nilai ke-" + u + " : ");
            arrNilai[u] = input.nextInt();
        }

        System.out.print("masukkan nilai yang akan dicari : ");
        int key = input.nextInt();

        int hasil = 0;
        boolean ketemu = false;
        for (int i = 0; i < arrNilai.length; i++) {
            if (key == arrNilai[i]) {
                hasil = i;
                ketemu = true;
                break;
            }
        }

        System.out.println();
        System.out.println("nilai " + key + " ketemu di indeks ke " + hasil);
        System.out.println();
        if (!ketemu) {
            System.out.println("nilai yang dicari tidak ditemukan");
        }
    }
}
