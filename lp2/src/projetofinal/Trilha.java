package projetofinal;

import java.util.ArrayList;

public class Trilha {

    private String nome;
    private ArrayList<Ponto> pontos = new ArrayList<>();
    private ArrayList<Usuario> observadores = new ArrayList<>();

    public Trilha(String nome) {
        this.nome = nome;
    }

    public void adicionarPonto(Ponto ponto) {
        pontos.add(ponto);
        notificarObservadores();
    }

    public void adicionarObservador(Usuario usuario) {
        if (!observadores.contains(usuario)) {
            observadores.add(usuario);
        }
    }

    private void notificarObservadores() {
        for (Usuario u : observadores) {
            u.notificar("Novo ponto adicionado na trilha: " + nome);
        }
    }

    @Override
    public String toString() {
        return nome + " (" + pontos.size() + " pontos)";
    }
}