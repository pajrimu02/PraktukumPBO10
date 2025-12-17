
package bangundatar;

public class Segitiga extends Bentuk {
    double alas, tinggi;

    Segitiga(double a, double t) {
        alas = a;
        tinggi = t;
    }

    @Override
    int luas() {
        return (int) (0.5 * alas * tinggi);
    }

}
    

