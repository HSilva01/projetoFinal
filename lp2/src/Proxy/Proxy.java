package Proxy;


public class Proxy implements ServicoInterface {

	private ServicoReal servicoReal;


	public Proxy(ServicoReal servico) {
        this.servicoReal = servico;
    }

    private boolean verificarAcesso() {
        System.out.println("Proxy: verificando permissões de acesso...");
        return true; 
    }

    
    public void executar() {
        if (verificarAcesso()) {
            System.out.println("Proxy: acesso permitido. Chamando o serviço real...");
            servicoReal.executar();
        } else {
            System.out.println("Proxy: acesso NEGADO!");
        }
    }
}



