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
        System.out.println("Mobil anda adalah bermerek"+manufaktur);
        System.out.println("mempunyai nomor plat "+noPlat);
        System.out.println("serta memililki warna "+warna);
        System.out.println("dan mampu menempuh kecepatan "+kecepatan);
        System.out.println("dengan waktu perjalan " + waktu + " jam");
    }
}