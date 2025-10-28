public class Pausa {

    public static void pausar(long milissegundos) {
        try {
            Thread.sleep(milissegundos);
        } catch (InterruptedException e) {
            System.err.println("A thread foi interrompida durante a pausa.");
            e.printStackTrace();
        }
    }
}
