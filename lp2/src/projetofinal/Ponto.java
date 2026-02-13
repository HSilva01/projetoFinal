package projetofinal;
import java.io.Serializable;

public class Ponto implements Serializable {

    private static final long serialVersionUID = 1L;

    double log;
    double lat;

    public Ponto(double log2, double lat2, double log, double lat) {
        this.log =  log;
        this.lat = lat;
    }

    @Override
    public String toString() {
        return "(" + log + ", " + lat + ")";
    }
}
