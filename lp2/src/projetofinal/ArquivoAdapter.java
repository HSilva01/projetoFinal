package projetofinal;
import java.util.ArrayList;

public class ArquivoAdapter implements Persistencia {

    @Override
    public ArrayList<Usuario> carregarUsuarios() {
        return ArquivoUtil.carregarUsuarios();
    }

    @Override
    public ArrayList<Trilha> carregarTrilhas() {
        return ArquivoUtil.carregarTrilhas();
    }

    @Override
    public void salvarUsuarios(ArrayList<Usuario> usuarios) {
        ArquivoUtil.salvarUsuarios(usuarios);
    }

    @Override
    public void salvarTrilhas(ArrayList<Trilha> trilhas) {
        ArquivoUtil.salvarTrilhas(trilhas);
    }
}
