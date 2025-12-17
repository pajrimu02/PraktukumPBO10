 
package bangundatar;

/**
 *
 * @author TUF
 */
public class BujurSangkar extends Bentuk{
    int sisi;

    public BujurSangkar(int sisi) {
        this.sisi = sisi;
    }

    @Override
    int luas() {
       return sisi * sisi;
       }
    
    
    
}
