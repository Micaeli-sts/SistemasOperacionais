public class AplicacaoThread02 {
    
    public static void main(String[] args) {
        System.out.println("Inicio da aplicação");

        GeradorRelatorio relatorio = new GeradorRelatorio();
        Thread executor = new Thread(relatorio);

        executor.start();

        System.out.println("Fim da aplicação");
    }
}