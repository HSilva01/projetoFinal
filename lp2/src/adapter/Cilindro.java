package adapter;

public class Cilindro {
    private int raioBase;

    public Cilindro(int raio) {
        this.raioBase = raio;
    }

    public Cilindro() { }

    public int obterRaio() {
        return raioBase;
    }
}
