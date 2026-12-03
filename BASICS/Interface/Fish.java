package BASICS.Interface;

public class Fish implements predator, prey{
    @Override
    public void flee() {
        
        System.out.println("Fish can flee");
    }
    @Override
    public void hunt() {
        System.out.println("Fish can hunt");// TODO Auto-generated method stub
        
    }

}
