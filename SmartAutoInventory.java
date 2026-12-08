import java.util.*;
abstract class Car{
    private String brand;
    private String model;
    private int year;
    public Car(String brand, String model, int year){
        this.brand=brand;
        this.model=model;
        this.year=year;
    }
    public abstract void start();
    public void stop(){
        System.out.println("Car stopped");
    }
    public abstract String getType();
    public String getDetails(){
        return getType()+"-"+brand+" "+model+" ("+year+")";
    }

}
class ElectricCar extends Car{
    public ElectricCar(String brand, String model, int year){
        super(brand,model,year);
    }
    public void start(){
        System.out.println("Electric car started silently");
    }
    public String getType(){
        return "Electric";
    }
}
class GasCar extends Car{
    public GasCar(String brand, String model, int year){
        super(brand,model,year);
    }
    public void start(){
        System.out.println("Gas car started with engine sound.");
    }
    public String getType(){
        return "Gas";
    }
}
public class SmartAutoInventory {
    public static void main(String[] args) {
Scanner sc=new Scanner(System.in);
System.out.println("Enter the number of cars:");
int n=sc.nextInt();
List<Car> cars=new ArrayList<>();
for(int i=0;i<n;i++){
    System.out.println("Enter details:");
    String type=sc.next();
    String brand=sc.next();
    String model=sc.next();
    int year=sc.nextInt();
    if(type.equals("Electric")){
        cars.add(new ElectricCar(brand,model,year));
    }
    else if(type.equals("Gas")){
        cars.add(new GasCar(brand,model,year));
    }}
    for(Car car:cars){
        System.out.println(car.getDetails());
    }
    for(Car car:cars){
        car.start();
    }
   
}}
