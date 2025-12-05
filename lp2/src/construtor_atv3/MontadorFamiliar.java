package construtor_atv3;

class MontadorFamiliar implements Montador {
    private Veiculo v;

    public MontadorFamiliar() {
        iniciar();
    }

    @Override
    public void iniciar() {
        v = new Veiculo();
        v.setCategoria("Familiar SUV");
    }

    @Override
    public void definirMotor(String motor) {
        v.setMotor(motor);
    }

    @Override
    public void definirGPS(String gps) {
        v.setGPS(gps);
    }

    @Override
    public void definirPainel(String painel) {
        v.setPainelDigital(painel);
    }

    @Override
    public void definirAssentos(int assentos) {
        v.setAssentos(assentos);
    }

    @Override
    public Veiculo resultado() {
        return v;
    }
}
