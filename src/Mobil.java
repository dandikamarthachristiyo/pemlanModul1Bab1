public class Mobil {
    private String noPlat;
    private String warna;
    private String manufaktur;
    private int kecepatan;
    private double waktu;
    public void setNoPlat(String s) {
        noPlat = s;
    }

    public void setWarna(String s){
        warna = s;
    }

    public void setManufaktur(String s){
        manufaktur = s;
    }

    public void setKecepatan(int i){
        kecepatan = i;
        rubahKecepatan(i);
    }
    
    public void setWaktu(double w) {
        waktu = w;
        rubahSekon(w);
    }

    private double rubahSekon(double waktuSekon) {
        return waktuSekon * 3600;
    }

    private double rubahKecepatan(int kecepatanMPerS) {
        return kecepatanMPerS / 3.6;
    }

    public double hitungJarak() {
        return kecepatan * waktu;
    }

    public void displayMessage(){
        System.out.print("Mobil anda adalah bermerek "+manufaktur);
        System.out.print(", mempunyai nomor plat "+noPlat);
        System.out.print(" serta memililki warna "+warna);
        System.out.print(" dan mampu menempuh kecepatan "+kecepatan + " km/jam");
        System.out.print(" dengan waktu perjalanan: " + waktu + " jam");
        System.out.print(" atau " + (waktu * 3600) + " detik.\n");
        System.out.print("Kecepatan dalam m/s adalah " + (kecepatan / 3.6)  + " m/s\n");
        System.out.println("Jarak yang dapat ditempuh oleh mobil tersebut: " + (hitungJarak() * 1000) + " meter atau " + hitungJarak() + " km");
    }
}