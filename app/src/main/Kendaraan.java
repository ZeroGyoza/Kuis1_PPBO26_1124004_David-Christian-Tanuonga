package main;

public abstract class Kendaraan {
    private Jenis jenisKendaraan;
    public abstract String getPrintDetail();
    
    public Kendaraan(Jenis jenis) {
        this.jenisKendaraan = jenis;
    }

    public String jenisGetter() {
        if (jenisKendaraan == Jenis.MOTOR) {
            return "MOTOR";
        }
        else if (jenisKendaraan == Jenis.MOBIL) {
            return "MOBIL";
        }
        else if (jenisKendaraan == Jenis.HELIKOPTER) {
            return "HELIKOPTER";
        }
        else if (jenisKendaraan == Jenis.KAPAL) {
            return "KAPAL";
        }
        else{
            return "TIDAK ADA";
        }
    }
}
