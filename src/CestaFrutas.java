public class CestaFrutas implements Runnable {

    @Override
    public void run(){

        String[] ingredientes = {"Banana","Manga", "Maça", "Abacate"};
        System.out.println("Inicio do run()");

        for (String fruta : ingredientes){
            System.out.println(fruta);

            try {
                Thread.sleep(300);
            }catch(InterruptedException e){
                e.printStackTrace();
            }
        }
        System.out.println("Fim do run()");
    }
    
}