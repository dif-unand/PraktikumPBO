package Praktikum5;

public class Main {
    public static void main(String[] args) {
        Mobil avanza = new Mobil("Toyota", "Avanza", 2021, "Manual");
        avanza.tampilkanInfo();
        avanza.nyalakanMesin();
        System.out.println("Jenis bahan bakar: " + avanza.jenisBahanBakar());
        avanza.infoKonsumsi();
        avanza.fiturMobil();

        System.out.println();

        Bus busPariwisata = new Bus("Marcedes-Benz", "Bus Pariwisata", 2018, "Executive");
        busPariwisata.tampilkanInfo();
        busPariwisata.nyalakanMesin();
        System.out.println("Jenis bahan bakar: " + busPariwisata.jenisBahanBakar());
        busPariwisata.infoKonsumsi();
        System.out.println("Kapasitas Penumpang: " + busPariwisata.kapasitasPenumpang());
        busPariwisata.fiturBus();

        Bus.JadwalPerjalanan jadwal = busPariwisata.new JadwalPerjalanan("Jakarta-Bandung", "08.00");
        jadwal.infoJadwal();

        System.out.println();

        Pesawat garuda = new Pesawat("Garuda", "Boeing 737", 2020);
        garuda.tampilkanInfo();
        garuda.nyalakanMesin();
        System.out.println("Jenis bahan bakar: " + garuda.jenisBahanBakar());
    }
}
