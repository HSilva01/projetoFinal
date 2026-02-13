package projetofinal;
import java.util.ArrayList;


public class ArquivoJsonAdapter implements Persistencia {

    BaseDados base = BaseDados.getInstancia();

    public void salvarUsuarios(ArrayList<Usuario> usuarios) {
        System.out.println("Salvando usuários em formato JSON...");
    }

    public void salvarTrilhas(ArrayList<Trilha> trilhas) {
        System.out.println("Salvando trilhas em formato JSON...");
    }

    public ArrayList<Usuario> carregarUsuarios() {
        System.out.println("Carregando usuários do JSON...");
        return new ArrayList<>();
    }

    @Override
    public ArrayList<Trilha> carregarTrilhas() {
        System.out.println("Carregando trilhas do JSON...");
        return new ArrayList<>();
    }

    public void carregar() {
        base.getUsuarios().addAll(carregarUsuarios());
        base.getTrilhas().addAll(carregarTrilhas());
    }
}