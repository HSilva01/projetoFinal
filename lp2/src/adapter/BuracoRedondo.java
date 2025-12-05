package adapter;

public class BuracoRedondo {

    private int raioBuraco;

    public BuracoRedondo(int raio) {
        this.raioBuraco = raio;
    }

    public int getRaioBuraco() {
        return raioBuraco;
    }

    public boolean encaixa(Cilindro c) {
        return c.obterRaio() <= raioBuraco;
    }
}
