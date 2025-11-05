
import java.util.Scanner;

public class arrayNilai04 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] nilaiAkhir = new int[5];

        for (int i = 0; i < nilaiAkhir.length; i++) {
            System.out.print("masukkan nilai akhir ke " + (i + 1) + " : ");
            nilaiAkhir[i] = input.nextInt();
        }

        for (int j = 0; j < nilaiAkhir.length; j++) {
            if (nilaiAkhir[j] > 70) {
                System.out.println("nilai akhir ke " + (j + 1) + " adalah : LULUS");
            } else {
                System.out.println("nilai akhir ke " + (j + 1) + " adalah : TIDAK LULUS");
            }
        }
    }
}
