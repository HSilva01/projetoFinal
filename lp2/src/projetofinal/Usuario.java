package projetofinal;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;

public class Usuario implements Serializable, Observer {

    private static final long serialVersionUID = 1L;

    String nome;
    String senha;
    String endereco;
    LocalDate dataNascimento;
    ArrayList<Trilha> trilhasFavoritas;

    public Usuario(String nome, String senha, String endereco, LocalDate dataNascimento) {
        this.nome = nome;
        this.senha = senha;
        this.endereco = endereco;
        this.dataNascimento = dataNascimento;
        this.trilhasFavoritas = new ArrayList<>();
    }

    public void adicionarFavorita(Trilha trilha) {
        if (!trilhasFavoritas.contains(trilha)) {
            trilhasFavoritas.add(trilha);
            trilha.adicionarObservador(this);
            System.out.println("Trilha adicionada aos favoritos!");
        }
    }

    @Override
    public void atualizar(String mensagem) {
        System.out.println("Notificação para " + nome + ": " + mensagem);
    }

	public boolean validarSenha(String senha2) {
		// TODO Auto-generated method stub
		return false;
	}

	public Object getLogin() {
		// TODO Auto-generated method stub
		return null;
	}

	public void notificar(String string) {
		// TODO Auto-generated method stub
		
	}
}
