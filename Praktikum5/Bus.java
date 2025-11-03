package Praktikum5;

public class Bus extends Kendaraan implements TransportasiUmum {
    private String kelasBus;

    public Bus(String merk, String model, int tahunProduksi, String kelasBus) {
        super(merk, model, tahunProduksi);
        this.kelasBus = kelasBus;
    }

    public void nyalakanMesin() {
        System.out.println("Nyalakan mesin: putar kunci untuk menyalakan");
    }

    public String jenisBahanBakar() {
        return "Solar";
    }

    public int kapasitasPenumpang() {
        return 40;
    }

    public void fiturBus() {
        System.out.println("Bus dilengkapi kursi nyaman dan fasilitas hiburan");
    }

    public class JadwalPerjalanan {
        String rute;
        String waktuBerangkat;

        public JadwalPerjalanan(String rute, String waktuBerangkat) {
            this.rute = rute;
            this.waktuBerangkat = waktuBerangkat;
        }

        public void infoJadwal() {
            System.out.println("Perjalanan Jakarta - Bandung, berangkat pukul 08.00");
        }
    }
}
