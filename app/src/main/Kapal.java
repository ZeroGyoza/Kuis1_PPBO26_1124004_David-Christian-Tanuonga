package main;

public class Kapal extends Kendaraan{
    double lebar;
    double panjang;
    String jenis;
    int kapasitas;

    public Kapal(double lebar, double panjang, String jenis, int kapasitas){
        super(Jenis.KAPAL);
        this.lebar = lebar;
        this.panjang = panjang;
        this.jenis = jenis;
        this.kapasitas = kapasitas;
    }

    @Override
    public String getPrintDetail(){
        return ("Kapal " +jenis+ " dengan lebar " +lebar+" meter dan panjang "+panjang+" meter punya kapasitas "+kapasitas+" orang");
    }
}
