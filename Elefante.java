public class Elefante implements Animais {

    Leao leao = new Leao();

    @Override
    public void alimentar() {
        System.out.println("Zelador está dando comida para os elefantes");
        leao.alimentar();
    }

    @Override
    public void dando_agua(){
        System.out.println("Zelador está dando água para os elefantes");
        leao.dando_agua();
    }

    @Override
    public void dormindo_crescendo() {
        System.out.println("Os elefantes estão dormindo e crescendo...");
    }

}
