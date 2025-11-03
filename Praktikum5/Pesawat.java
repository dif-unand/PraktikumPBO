package Praktikum5;

public class Pesawat extends Kendaraan implements TransportasiUdara, Maskapai {

    public Pesawat(String merk, String model, int tahunProduksi) {
        super(merk, model, tahunProduksi);
    }

    public void nyalakanMesin() {
        System.out.println("Nyalakan mesin, bersiap lepas landas");
    }

    public String jenisBahanBakar() {
        return "Avtur";
    }

    public String namaMaskapai() {
        return "Garuda";
    }

    public String jenisPenerbangan() {
        return "Komersial";
    }
}
