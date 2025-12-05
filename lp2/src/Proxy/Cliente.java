package Proxy;

public class Cliente {
    public static void main(String[] args) {
        ServicoInterface servicoReal = new ServicoReal();

        
        ServicoInterface proxyUsuario = new ServicoProxy(servicoReal, "usuario");
        System.out.println("Tentativa com usuário comum:");
        proxyUsuario.executar();

        System.out.println();

        
        ServicoInterface proxyAdmin = new ServicoProxy(servicoReal, "admin");
        System.out.println("Tentativa com admin:");
        proxyAdmin.executar();
    }
}
