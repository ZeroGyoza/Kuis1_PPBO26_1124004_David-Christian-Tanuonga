package main;

public class Helikopter extends Kendaraan {
    int kapasitas;
    String penggunaan;

    public Helikopter(int kapasitas, String penggunaan){
        super(Jenis.HELIKOPTER);
        this.kapasitas = kapasitas;
        this.penggunaan = penggunaan;
    }

    @Override
    public String getPrintDetail(){
        return ("Helikopter " + penggunaan + " dengan kapasitas " +kapasitas+ " Orang");
    }
}
