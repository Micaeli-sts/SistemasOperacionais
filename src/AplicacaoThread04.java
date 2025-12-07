public class AplicacaoThread04 {
    
    public static void main(String[] args) {
        
        CestaFrutas salada = new CestaFrutas();
        Thread executar = new Thread(salada);

        executar.start();
    }
}