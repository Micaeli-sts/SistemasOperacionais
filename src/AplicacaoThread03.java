public class AplicacaoThread03 {
    
    public static void main(String[] args) {
        System.out.println("Inicio da Aplicação");

        GeradorRelatorio relatorio = new GeradorRelatorio();
        BarraDeProgresso barra = new BarraDeProgresso();

        Thread threadRelatorio = new Thread(relatorio);
        Thread threadBarra = new Thread(barra);

        threadRelatorio.start();
        threadBarra.start();

        System.out.println("Fim da Aplicação");
    }
}