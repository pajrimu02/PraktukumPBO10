 
package Kendaraan;


public class Pesawat extends Kendaraan {
     public String nama,jenis;

    public Pesawat(String nama, String jenis, String model) {
        super(model);
        this.nama = nama;
        this.jenis = jenis;
    }

    @Override
    void informasi() {
       System.out.println("Nama \t\t: "+nama);    
        System.out.println("Nama jenis \t: "+jenis);
        System.out.println("Model \t\t: "+ model);
    }
    
    
}
