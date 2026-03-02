import java.util.Scanner;
public class MainMobil {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //instan objek bernama m1
        Mobil m1 = new Mobil();
        System.out.print("Masukkan Kecepatan Mobil : ");
        int kecepatan = sc.nextInt();
        sc.nextLine();
        m1.setKecepatan(kecepatan);
        System.out.print("Masukkan Manufaktur Mobil : ");
        String manufaktur = sc.nextLine();
        m1.setManufaktur(manufaktur);
        System.out.print("Masukkan Plat Mobil : ");
        String plat = sc.nextLine();
        m1.setNoPlat(plat);
        System.out.print("Masukkan Warna Mobil : ");
        String warna = sc.nextLine();
        m1.setWarna(warna);
        System.out.print("Masukkan Waktu Berkendara(Jam) : ");
        double waktu = sc.nextDouble();
        m1.setWaktu(waktu);
        System.out.println("============================");
        m1.displayMessage();
        System.out.println("============================");
    }
}