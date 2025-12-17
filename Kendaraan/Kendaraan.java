
package Kendaraan;

public abstract class Kendaraan {
    public String model;
    
    public Kendaraan(String model){
        this.model = model;
    }
    
    abstract void informasi();
}
