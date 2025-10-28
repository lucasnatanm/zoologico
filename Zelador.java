public class Zelador {

    public Zelador() {
    }

    Elefante elefante = new Elefante();

    public void comecando_o_dia(){
        System.out.println("o zelador comeca o dia, primeiro ele vai ao elefantes para alimenta-los e depois para os animais restantes");
        Pausa.pausar(4000);
        elefante.alimentar();
    }

    public void dando_agua(){
        Pausa.pausar(3000);
        System.out.println("Agora o zelador vai dar água para os elefantes e restantes dos animais");
        Pausa.pausar(4000);
        elefante.dando_agua();
    }

    public void dormindo_acrescendo() {
        Pausa.pausar(4000);
        System.out.println("Os animais estão dormindo e crescendo...");
    }
}
