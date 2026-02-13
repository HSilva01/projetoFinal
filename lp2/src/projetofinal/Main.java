package projetofinal;

import java.util.Scanner;

public class Main {

    static BaseDados base = BaseDados.getInstancia();
    static ArquivoJsonAdapter persistencia = new ArquivoJsonAdapter();
    static Usuario usuarioLogado = null;

    public static void main(String[] args) {

        // Carrega usuários e trilhas do "JSON"
        persistencia.carregar();

        Scanner sc = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("1 - Login");
System.out.println("2 - Criar trilha");
System.out.println("3 - Listar trilhas");
System.out.println("4 - Favoritar trilha");
System.out.println("5 - Logout");
System.out.println("0 - Sair");

            while (!sc.hasNextInt()) {
                System.out.println("Digite um número válido!");
                sc.nextLine();
            }

            opcao = sc.nextInt();
            sc.nextLine(); // limpa buffer

            switch (opcao) {
                case 1 -> login(sc);
                case 2 -> criarTrilha(sc);
                case 3 -> listarTrilhas();
                case 4 -> favoritar(sc);
                case 0 -> System.out.println("Encerrando...");
                default -> System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        sc.close();
    }

    // ---------------- MÉTODOS ----------------

    static void login(Scanner sc) {
    System.out.print("Login: ");
    String login = sc.nextLine();

    System.out.print("Senha: ");
    String senha = sc.nextLine();

    for (Usuario u : base.getUsuarios()) {
        if (u.getLogin().equals(login) && u.validarSenha(senha)) {
            usuarioLogado = u;
            System.out.println("Login realizado com sucesso!");
            return;
        }
    }

    System.out.println("Usuário não encontrado. Criando novo usuário...");

    Usuario novo = new Usuario(login, login, senha, null);
    base.addUsuario(novo);
    persistencia.salvarUsuarios(base.getUsuarios());

    usuarioLogado = novo;
    System.out.println("Usuário criado e logado com sucesso!");
}


    // ---------------- CRIAR TRILHA ----------------
    static void criarTrilha(Scanner sc) {
        if (usuarioLogado == null) {
            System.out.println("Faça login primeiro.");
            return;
        }

        System.out.print("Nome da trilha: ");
        String nomeTrilha = sc.nextLine();

        Trilha trilha = new Trilha(nomeTrilha);

        System.out.print("Quantidade de pontos: ");
        int qtd;

        try {
            qtd = Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Número inválido. Cancelando criação da trilha.");
            return;
        }

        for (int i = 0; i < qtd; i++) {
            try {
                System.out.print("Longitude: ");
                double lon = Double.parseDouble(sc.nextLine().replace(",", "."));

                System.out.print("Latitude: ");
                double lat = Double.parseDouble(sc.nextLine().replace(",", "."));

                trilha.adicionarPonto(new Ponto(lon, lat, lat, lat));
            } catch (NumberFormatException e) {
                System.out.println("Valor inválido. Tente novamente.");
                i--;
            }
        }

        base.addTrilha(trilha);
        persistencia.salvarTrilhas(base.getTrilhas());

        System.out.println("Trilha salva com sucesso!");
    }

    // ---------------- LISTAR TRILHAS ----------------
    static void listarTrilhas() {
        if (base.getTrilhas().isEmpty()) {
            System.out.println("Nenhuma trilha cadastrada.");
            return;
        }

        for (int i = 0; i < base.getTrilhas().size(); i++) {
            System.out.println(i + " - " + base.getTrilhas().get(i));
        }
    }

    // ---------------- FAVORITAR TRILHA ----------------
    static void favoritar(Scanner sc) {
        if (usuarioLogado == null) {
            System.out.println("Faça login primeiro!");
            return;
        }

        listarTrilhas();

        if (base.getTrilhas().isEmpty()) return;

        System.out.print("Escolha o índice da trilha: ");
        int idx = sc.nextInt();
        sc.nextLine();

        if (idx < 0 || idx >= base.getTrilhas().size()) {
            System.out.println("Índice inválido!");
            return;
        }

        Trilha trilha = base.getTrilhas().get(idx);
        trilha.adicionarObservador(usuarioLogado);

        System.out.println("Trilha favoritada! Agora você será notificado.");
    }
}