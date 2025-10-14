//We extend the duck class obviously because we are creating a duck from the duck class.
public class MallardDuck extends Duck{
    //Now we set the behavior for the duck in the constructor of the extended class.
    public MallardDuck(){
        quackBehavior = new Quack();
        flyBehavior = new FlyWithWings();
    }
    public void display(){
        System.out.println("I'm a Mallard Duck");
    }
}
