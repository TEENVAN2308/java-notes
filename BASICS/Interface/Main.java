package BASICS.Interface;

public class Main {
    //Interface -- a blueprint for class
    //specifies a set of abstract methods that implementing classes must define.
    public static void main(String[] args) {
        Rabbit rabbit = new Rabbit();
        rabbit.flee();
        Hawk hawk = new Hawk();
        hawk.hunt();
        Fish fish = new Fish();
        fish.flee();
        fish.hunt();
    }
}
