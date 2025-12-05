package construtor;

import java.util.ArrayList;
import java.util.List;

public class ListaFesta {

    private static ListaFesta unicaInstancia;

    private List<Pessoa> convidados;

    private ListaFesta() {
        convidados = new ArrayList<>();
        inicializarConvidados();
    }

    public static ListaFesta getInstancia() {
        if (unicaInstancia == null) {
            unicaInstancia = new ListaFesta();
        }
        return unicaInstancia;
    }

    private void inicializarConvidados() {
        convidados.add(new Pessoa("Luiz"));
        convidados.add(new Pessoa("José"));
        convidados.add(new Pessoa("Maria"));
        convidados.add(new Pessoa("João"));
    }

    public void exibirLista() {
        System.out.println("== LISTA DE CONVIDADOS ==");
        for (Pessoa p : convidados) {
            System.out.println("- " + p.getNome());
        }
    }
}

