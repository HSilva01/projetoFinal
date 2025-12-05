package construtor_atv3;

interface Montador {
 void iniciar();
 void definirMotor(String motor);
 void definirGPS(String gps);
 void definirPainel(String painel);
 void definirAssentos(int assentos);
 Veiculo resultado();
}

