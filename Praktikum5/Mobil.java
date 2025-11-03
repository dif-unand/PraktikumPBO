package Praktikum5;

public class Mobil extends Kendaraan implements BahanBakar {
    private String jenisTransmisi;

    public Mobil(String merk, String model, int tahunProduksi, String jenisTransmisi) {
        super(merk, model, tahunProduksi);
        this.jenisTransmisi = jenisTransmisi;
    }

    public void nyalakanMesin() {
        System.out.println("Nyalakan mesin, tekan tombol start");
    }

    public String jenisBahanBakar() {
        return "Bensin";
    }

    public void fiturMobil() {
        System.out.println("Memiliki AC dan audio premium");
    }
}
