//import class/library java
import java.util.Scanner;
import java.text.NumberFormat;
import java.util.Locale;

//Deklarasi class dan method
public class Main { 
    public static void main(String[] args) {
        //membuat scanner dan formater
        Scanner sc = new Scanner(System.in);
        NumberFormat nf = NumberFormat.getCurrencyInstance(new Locale("in", "ID"));

        //Input golongan
        System.out.print("Masukkan golongan (A/B/C):");
        String gol = sc.nextLine().trim().toUpperCase();

        //input jam lembur
        System.out.print("Masukkan jam lembur (mis. 1/2/3/...):");
        int jamLembur;
        try {
            jamLembur = Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Input jam lembur tidak valid.");
            return;
        }

        //menentukan gaji pokok
        double gajiPokok;
        if (gol.equals("A")) {
            gajiPokok = 5_000_000;
        } else if (gol.equals("B")) {
            gajiPokok = 6_500_000;
        } else if (gol.equals("C")) {
            gajiPokok = 9_500_000;
        } else {
            System.out.println("Golongan tidak valid.");
            return;
        }

        //Menentukan persentase lembur
        double persenPerJam;
        if (jamLembur <= 0) {
            persenPerJam = 0.0;
        } else if (jamLembur == 1) {
            persenPerJam = 0.30;
        } else if (jamLembur == 2) {
            persenPerJam = 0.32;
        } else if (jamLembur == 3) {
            persenPerJam = 0.34;
        } else if (jamLembur == 4) {
            persenPerJam = 0.36;
        } else {
            persenPerJam = 0.38;
        }

        //Menghitung gaji lembur
        double gajiLembur = gajiPokok * persenPerJam * jamLembur;

        //Menghitung total gaji
        double totalGaji = gajiPokok + gajiLembur;

        //Menampilkan Output
        System.out.println("=== Rincian Gaji ===");
        System.out.println("Golongan     :" + gol);
        System.out.println("Gaji Pokok   :" + nf.format(gajiPokok));
        System.out.println("Jam Lembur   :" + jamLembur + "jam");
        System.out.println(String.format("Persen per Jam : %.2f%%", persenPerJam * 100));
        System.out.println("Gaji Lembur  :" + nf.format(gajiLembur));
        System.out.println("------------------------");
        System.out.println("Jumlah Penghasilan :" + nf.format(totalGaji));

        //menutup scanner
        sc.close();
    }
}