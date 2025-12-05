package construtor_atv3;

public class Main {
    public static void main(String[] args) {

        GerenteDeMontagem gm = new GerenteDeMontagem();

        System.out.println("\n--- VEÍCULO URBANO ---");
        MontadorUrbano urbano = new MontadorUrbano();
        gm.montarUrbano(urbano);
        System.out.println(urbano.resultado());

        System.out.println("\n--- VEÍCULO ESPORTIVO ---");
        MontadorEsportivo esportivo = new MontadorEsportivo();
        gm.montarEsportivo(esportivo);
        System.out.println(esportivo.resultado());

        System.out.println("\n--- VEÍCULO FAMILIAR ---");
        MontadorFamiliar suv = new MontadorFamiliar();
        gm.montarSUV(suv);
        System.out.println(suv.resultado());

        System.out.println("\n--- VEÍCULO EXECUTIVO ---");
        MontadorExecutivo exec = new MontadorExecutivo();
        gm.montarExecutivo(exec);
        System.out.println(exec.resultado());

        System.out.println("\n--- VEÍCULO PERSONALIZADO ---");
        MontadorUrbano custom = new MontadorUrbano();
        custom.iniciar();
        custom.definirAssentos(5);
        custom.definirMotor("1.8 Turbo");
        custom.definirPainel("Painel Touch");
        custom.definirGPS("GPS Avançado");
        System.out.println(custom.resultado());
    }
}

