package OOPS.Encapsulation;

/**
 * Encapsulation : 
 * attributes of a class will be private ( cannot be accessed directly)
 * in order to access , they can only be accessed by methods.
 */
public class Encap_intro {

public static void main(String[] args) {
    Car car = new Car("Chevrolet","Camaro", 2021);
    
    //now since we have made Car Class as an encapsulated class , 
    //we cannot use below variables
    //System.out.println(car.make);
    
    //now using public methods to get the variable would help
    String make_name= car.getMake();
    System.out.println("make name : "+make_name);
    String set_name= "Bugati";
    car.setModel(set_name);
    System.out.println("new name : "+car.getMake());
}
    

}

 class Car{

    private  String make;
    private String model;
    private int year;
    Car(String make, String model, int year)
    {
        this.make=make;
        this.model= model;
        this.year= year;
    }
    public String getMake(){
        return make;
    }
    public void setModel(String make){
        this.make =make;
    }
    
    
}