 
package Kendaraan;

 
public class Main {
    public static void main(String[] args) {
        Kendaraan k1 = new Mobil("Civic", "TypeR","MPV" );
        Kendaraan k2 = new Pesawat("Boing", "Pesawat penampung","Boing734" );
        Kendaraan k3 = new KapalLaut("KM kelud", "Kapal penumpang","Pesanggar Ship" );
    
        System.out.println("Informasi Mobil");
        k1.informasi();
        System.out.println("\nInformasi Pesawat");
        k2.informasi();
        System.out.println("\nInformasi Kepal Laut");
        k3.informasi();
    }
}
