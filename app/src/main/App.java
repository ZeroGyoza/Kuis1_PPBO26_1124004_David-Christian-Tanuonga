package main;

import java.util.ArrayList;

public class App {
    static ArrayList<Kendaraan> kendaraan = new ArrayList<>();
    
    static public void createKendaraan (String nomorPolisi, String modelKendaraan){
        //Motor
        Motor newMotor = new Motor(nomorPolisi, modelKendaraan);
        kendaraan.add(newMotor);
    }

    static public void createKendaraan (String nomorPolisi, String modelKendaraan, int kapasitas, String bahanBakar){
        //Mobil
        Mobil newMobil = new Mobil(nomorPolisi, modelKendaraan, kapasitas, bahanBakar);
        kendaraan.add(newMobil);
    }

    static public void createKendaraan (int kapasitas, String penggunaan){
        //Helikopter
        Helikopter newHelikopter = new Helikopter(kapasitas, penggunaan);
        kendaraan.add(newHelikopter);
    }

    static public void createKendaraan (double lebar, double panjang, String jenis, int kapasitas){
        //Kapal
        Kapal newKapal = new Kapal(lebar, panjang, jenis, kapasitas);
        kendaraan.add(newKapal);
    }




    public static void main(String[] args) {
        System.out.println("1. Add new Kendaraan\n 2. Print All\n 3. Exit");
        int menu = Utility.sc.nextInt();
        while (menu != 0) {
            switch (menu) {
                case 1:
                    addNewKendaraan();
                    break;
                case 2:
                    for (Kendaraan kendaraan : kendaraan) {
                        System.out.println("Name : " + kendaraan.jenisGetter() + "\n " + kendaraan.getPrintDetail());
                    }
                    break;
            }
            System.out.println("1. Add new Kendaraan\n2. Print All\n0. Exit");
            menu = Utility.sc.nextInt();
        }
    }

    public static void addNewKendaraan(){
        System.out.println("1. Motor\n2. Mobil\n3. Helikopter\n4. Kapal");
        int menu = Utility.sc.nextInt();
        Utility.sc.nextLine();
        switch (menu) {
            case 1:
                System.out.println("Nomor polisi : ");
                String nopolMotor = Utility.sc.nextLine();
                System.out.println("Model : ");
                String modelMotor = Utility.sc.nextLine();
                createKendaraan(nopolMotor, modelMotor);
                break;
            case 2:
                System.out.println("Nomor polisi : ");
                String nopolMobil = Utility.sc.nextLine();
                System.out.println("Model : ");
                String modelMobil = Utility.sc.nextLine();
                System.out.println("Kapasitas : ");
                int kapasitasMobil = Utility.sc.nextInt();
                Utility.sc.nextLine();
                System.out.println("Jenis Bahan bakar (diesel/bensin) : ");
                String jenisBahanBakarMobil = Utility.sc.nextLine();
                createKendaraan(nopolMobil, modelMobil, kapasitasMobil, jenisBahanBakarMobil);
                break;
            case 3:
                System.out.println("Kapasitas : ");
                int kapasitasHelikopter = Utility.sc.nextInt();
                Utility.sc.nextLine();
                System.out.println("Penggunaan (militer/komersil) : ");
                String penggunaan = Utility.sc.nextLine();
                createKendaraan(kapasitasHelikopter, penggunaan);
                break;
            case 4: 
                System.out.println("Lebar : ");
                double lebar = Utility.sc.nextDouble();
                System.out.println("Panjang : ");
                double panjang = Utility.sc.nextDouble();
                Utility.sc.nextLine();
                System.out.println("Jenis (layar/mesin) : ");
                String jenisKapal  = Utility.sc.nextLine();
                System.out.println("Kapasitas : ");
                int kapasitasKapal = Utility.sc.nextInt();
                createKendaraan(lebar, panjang, jenisKapal, kapasitasKapal);
                break;

        }
    }
}
