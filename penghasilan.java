import java.text.DecimalFormat;
import java.util.Scanner;

public class penghasilan {
  public static void main(String[] args) {
    // Masukkan golongan
    Scanner userInput = new Scanner(System.in);
    System.out.print("Masukkan golongan : ");
    String golongan = userInput.next();

    // Masukkan jam lembur
    Scanner inputLembur = new Scanner(System.in);
    System.out.print("masukkan waktu lembur : ");
    String lemburInput = inputLembur.next();  
    int lembur = Integer.parseInt(lemburInput); 
    

    // Kondisi golongan
    int gajiGolongan = 0;
    if ("A".equals(golongan)) {
      gajiGolongan = 5000000;
      System.out.println("Gaji golongan = " + gajiGolongan);
    } else if ("B".equals(golongan)) {
      gajiGolongan = 6500000;
      System.out.println("Gaji golongan = " + gajiGolongan);
    } else if ("C".equals(golongan)) {
      gajiGolongan = 9500000;
      System.out.println("Gaji golongan = " + gajiGolongan);
    } else {
      System.out.println("masukkan golongan dengan benar");
    }

    // Kondisi jam lembur
    int gajiLembur = 0;
    if (lembur == 1) {
      gajiLembur = (int) (0.30 * gajiGolongan);
      System.out.println("Gaji Lembur = " + gajiLembur);
    } else if (lembur == 2) {
      gajiLembur = (int) (0.32 * gajiGolongan);
      System.out.println("Gaji Lembur = " + gajiLembur);
    } else if (lembur == 3) {
      gajiLembur = (int) (0.34 * gajiGolongan);
      System.out.println("Gaji Lembur = " + gajiLembur);
    } else if (lembur == 4) {
      gajiLembur = (int) (0.36 * gajiGolongan);
      System.out.println("Gaji Lembur = " + gajiLembur);
    } else {
      gajiLembur = (int) (0.38 * gajiGolongan);
      System.out.println("Gaji Lembur = " + gajiLembur);
    }

    // Jumlah penghasilan
    int jumlahPenghasilan = gajiGolongan + gajiLembur;

    // Format hasil akhir pakai koma ribuan (hanya di akhir)
    DecimalFormat format = new DecimalFormat("#,###");
    System.out.println("Jumlah penghasilan akhir: Rp " + format.format(jumlahPenghasilan));
  }
}
