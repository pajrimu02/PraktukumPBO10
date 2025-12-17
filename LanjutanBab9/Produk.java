 
package LanjutanBab9;

 
public abstract class Produk {
    

    // protected (Nomor 4)
    protected String judul;
    protected String penulis;

    public Produk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    // GETTER & SETTER (Nomor 5)
    public String getJudul() {
        return judul;
    }

    public void setJudul(String judul) {
        this.judul = judul;
    }

    public String getPenulis() {
        return penulis;
    }

    public void setPenulis(String penulis) {
        this.penulis = penulis;
    }

    // abstract method (Nomor 6)
    abstract void getInfoProduk();
}
