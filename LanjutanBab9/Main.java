 
package LanjutanBab9;

 
 
public class Main {
    public static void main(String[] args) {

        Produk komik = new Komik("One Piece", "Eiichiro Oda", 200);
        Produk game  = new Game("Mobile Legends", "Moonton", 5);

        System.out.println("=== DATA KOMIK ===");
        komik.getInfoProduk();

        System.out.println("\n=== DATA GAME ===");
        game.getInfoProduk();
    }
}
