public class miniDuckSimulator {
    public static void main(String[] args) {
        Duck model = new ModelDuck();

        model.display();
        model.performFly();
        model.setFlyBehavior(new FlyRocketPowered());
        model.performFly();

    }
}
