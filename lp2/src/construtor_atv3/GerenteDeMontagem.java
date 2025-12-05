package construtor_atv3;


class GerenteDeMontagem {

 public void montarUrbano(Montador m) {
     m.iniciar();
     m.definirAssentos(4);
     m.definirMotor("1.0 Flex");
 }

 public void montarEsportivo(Montador m) {
     m.iniciar();
     m.definirAssentos(2);
     m.definirMotor("2.4 Turbo");
 }

 public void montarSUV(Montador m) {
     m.iniciar();
     m.definirAssentos(7);
     m.definirMotor("3.0 V6");
 }

 public void montarExecutivo(Montador m) {
     m.iniciar();
     m.definirAssentos(4);
     m.definirMotor("2.0 Premium");
     m.definirGPS("GPS Integrado");
     m.definirPainel("Painel Executivo");
 }
}

