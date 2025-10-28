public class Zebra implements Animais {

    @Override
    public void alimentar() {
        System.out.println("Zelador está dando comida para as zebras");
    }

    @Override
    public void dando_agua(){
        System.out.println("Zelador está dando água para as zebras");

    }

    @Override
    public void dormindo_crescendo() {
        System.out.println("As zebras estão dormindo e crescendo...");
    }
}