package main;

public class Motor extends Kendaraan {
    String nomorPolisi;
    String modelKendaraan;

    public Motor(String nomorPolisi, String modelKendaraan){
        super(Jenis.MOTOR);
        this.nomorPolisi = nomorPolisi;
        this.modelKendaraan = modelKendaraan;
    }

    @Override
    public String getPrintDetail(){
        return ("Motor " +modelKendaraan+ " dengan nomor polisi " + nomorPolisi + " punya 2 roda dan punya kapasitas 2 orang");
    }
}
