package construtor_atv3;

class MontadorExecutivo implements Montador {
    private Veiculo v;

    public MontadorExecutivo() {
        iniciar();
    }

    @Override
    public void iniciar() {
        v = new Veiculo();
        v.setCategoria("Executivo Longo");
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

