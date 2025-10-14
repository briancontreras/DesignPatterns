// Why are we making the duck class abstract -> we make this class abstract so that we force all duck objects to inherit the behaviors.
public abstract class Duck {
    //
    FlyBehavior flyBehavior;
    QuackBehavior quackBehavior;

    public Duck(){ }

    public abstract void display();

    public void performFly(){
        flyBehavior.fly();
    }

    public void performQuack(){
        quackBehavior.quack();
    }

    public void swim(){
        System.out.println("All ducks know how to swim");
    }

    public void setFlyBehavior(FlyBehavior fb){
        flyBehavior = fb;
    }
    public void setQuackBehavior(QuackBehavior qb){
        quackBehavior = qb;
    }
}