public class Leao implements Animais {

    Zebra zebra = new Zebra();

    @Override
    public void alimentar() {
        System.out.println("Zelador está dando comida para os leões");
        zebra.alimentar();
    }

    @Override
    public void dando_agua(){
        System.out.println("Zelador está dando água para os leões");
        zebra.dando_agua();
    }

    @Override
    public void dormindo_crescendo() {
        System.out.println("Os leões estão dormindo e crescendo...");
    }
}