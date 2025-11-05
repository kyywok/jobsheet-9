import java.util.Scanner;

public class arrayRataNilai04 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double rata1 = 0, rata2 = 0, totalLulus = 0, totalTidak = 0, jumlahLulus = 0, jumlahTidak = 0;

        System.out.print("masukkan jumlah mahasiswa : ");
        int jumlahMhs = input.nextInt();

        int[] nilaiMhs = new int[jumlahMhs];
        for (int i = 0; i < nilaiMhs.length; i++) {
            System.out.print("masukkan nilai mahasiswa ke- " + (i + 1) + " : ");
            nilaiMhs[i] = input.nextInt();

            if (nilaiMhs[i] >= 70) {
                totalLulus += nilaiMhs[i];
                jumlahLulus++;
            } else {
                totalTidak += nilaiMhs[i];
                jumlahTidak++;
            }
        }

        if (jumlahLulus > 0) {
            rata1 = totalLulus / jumlahLulus;
        }
        if (jumlahTidak > 0) {
            rata2 = totalTidak / jumlahTidak;
        }

        System.out.println("rata rata nilai lulus= " + rata1);
        System.out.println("rata rata nilai tidak lulus= " + rata2);
    }
}
