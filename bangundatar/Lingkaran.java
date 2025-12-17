 
package bangundatar;

/**
 *
 * @author TUF
 */
public class Lingkaran extends Bentuk{
     double r;

    Lingkaran(double r) {
        this.r = r;
    }

    @Override
    int luas() {
        return (int) (Math.PI * r * r);
    }
}
