 
package bangundatar;

 
public class PersegiPanjang extends Bentuk{
    int panjang,lebar;

    public PersegiPanjang(int panjang,int lebar) {
        this.lebar = lebar;
        this.panjang = panjang;
    }

    @Override
    int luas() {
        return panjang * lebar;
    }
    
    
}
