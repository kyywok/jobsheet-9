import java.util.Arrays;
import java.util.Scanner;

public class tugas1_04 {
    public static void main(String[] args) {
        double rata, total = 0;
        Scanner input = new Scanner(System.in);

        System.out.print("masukkan berapa nilai yang ingin diinputkan : ");
        int jumlah = input.nextInt();
        int[] arrNilai = new int[jumlah];

        for (int i = 0; i < arrNilai.length; i++) {
            System.out.print("masukkan nilai ke-" + i + " : ");
            arrNilai[i] = input.nextInt();
            total += arrNilai[i];
        }

        int tertinggi = 0, terendah = 100;
        for (int j = 0; j < arrNilai.length; j++) {
            if (arrNilai[j] > tertinggi) {
                tertinggi = arrNilai[j];
            }
            if (arrNilai[j] < terendah) {
                terendah = arrNilai[j];
            }
        }

        total /= arrNilai.length;

        System.out.println("rata rata nilai adalah : " + total);
        System.out.println("nilai tertinggi adalah : " + tertinggi);
        System.out.println("nilai terendah adalah : " + terendah);
        System.out.println(Arrays.toString(arrNilai));
    }
}