 
package LanjutanBab9;

public class Game extends Produk {

    private int waktuMain;

    public Game(String judul, String penulis, int waktuMain) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    @Override
    void getInfoProduk() {
        System.out.println("Judul      : " + judul);
        System.out.println("Penulis    : " + penulis);
        System.out.println("Waktu Main : " + waktuMain + " jam");
    }
}
