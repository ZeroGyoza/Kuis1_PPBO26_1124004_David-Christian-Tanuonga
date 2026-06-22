package main;

public class Mobil extends Kendaraan {
    String nomorPolisi;
    String modelKendaraan;
    int kapasitas;
    String bahanBakar;

    public Mobil(String nomorPolisi, String modelKendaraan, int kapasitas, String bahanBakar){
        super(Jenis.MOBIL);
        this.nomorPolisi = nomorPolisi;
        this.modelKendaraan = modelKendaraan;
        this.kapasitas = kapasitas;
        this.bahanBakar = bahanBakar;
    }

    @Override
    public String getPrintDetail(){
        return ("Mobil " +modelKendaraan+ " dengan nomor polisi " +nomorPolisi+ " punya 4 roda dan kapasitas " +kapasitas + " orang meenggunakan bahan bakar " +bahanBakar);
    }

}
