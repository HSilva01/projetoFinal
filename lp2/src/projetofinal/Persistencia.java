package projetofinal;

import java.util.ArrayList;

public interface Persistencia {
    ArrayList<Usuario> carregarUsuarios();
    ArrayList<Trilha> carregarTrilhas();
    void salvarUsuarios(ArrayList<Usuario> usuarios);
    void salvarTrilhas(ArrayList<Trilha> trilhas);
}
