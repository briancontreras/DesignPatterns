public class ModelDuck extends Duck {
    public ModelDuck(){

        //I guess since we are calling from the behavior class we are going to need to create a new instance of the behavior class.
        flyBehavior = new FlyNoWays();
        quackBehavior = new Quack();
    }

    @Override
    public void display() {
        System.out.println("I'm not a real duck");
    }
}
