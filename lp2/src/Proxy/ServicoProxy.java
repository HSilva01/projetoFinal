package Proxy;

//ServicoProxy.java
public class ServicoProxy implements ServicoInterface {

 private ServicoInterface servicoReal;
 private String usuario; // opcional: info sobre quem está solicitando

 public ServicoProxy(ServicoInterface servicoReal) {
     this.servicoReal = servicoReal;
     this.usuario = "convidado";
 }

 public ServicoProxy(ServicoInterface servicoReal, String usuario) {
     this.servicoReal = servicoReal;
     this.usuario = usuario;
 }


 private boolean verificarAcesso() {
     System.out.println("Proxy: verificando permissões do usuário '" + usuario + "'...");
     
     if ("admin".equalsIgnoreCase(usuario)) {
         return true;
     }
     
     return false;
 }

 
 public void executar() {
     if (verificarAcesso()) {
         System.out.println("Proxy: acesso permitido. Encaminhando para o serviço real...");
         servicoReal.executar();
     } else {
         System.out.println("Proxy: acesso NEGADO. Operação não será executada.");
     }
 }
}
