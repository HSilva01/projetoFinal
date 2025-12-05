package adapter;

public class CuboParaCilindroAdapter extends Cilindro {

    private Cubo bloco;

    public CuboParaCilindroAdapter(Cubo cubo) {
        this.bloco = cubo;
    }

    @Override
    public int obterRaio() {
        // Fórmula equivalente: diagonal / 2
        double diagonal = bloco.obterLado() * Math.sqrt(2);
        return (int) (diagonal / 2);
    }
}
