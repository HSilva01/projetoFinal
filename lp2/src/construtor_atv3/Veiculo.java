package construtor_atv3;


class Veiculo {
 private int qtdAssentos;
 private String tipoMotor;
 private String sistemaGPS;
 private String painelDigital;
 private String categoria;

 public void setAssentos(int qtdAssentos) {
     this.qtdAssentos = qtdAssentos;
 }

 public void setMotor(String tipoMotor) {
     this.tipoMotor = tipoMotor;
 }

 public void setGPS(String sistemaGPS) {
     this.sistemaGPS = sistemaGPS;
 }

 public void setPainelDigital(String painelDigital) {
     this.painelDigital = painelDigital;
 }

 public void setCategoria(String categoria) {
     this.categoria = categoria;
 }

 @Override
 public String toString() {
     return "\n=== VEÍCULO MONTADO ===" +
             "\nCategoria: " + categoria +
             "\nAssentos: " + qtdAssentos +
             "\nMotor: " + tipoMotor +
             "\nGPS: " + sistemaGPS +
             "\nPainel Digital: " + painelDigital;
 }
}
