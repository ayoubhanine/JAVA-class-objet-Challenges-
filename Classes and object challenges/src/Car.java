public class Car {
    String brand;
    String model;
    int year;
    public Car(){
        this.brand="toyota";
        this.model="carolla";
        this.year=2012;
    }
    public  Car(String brand,String model,int year){
        this.brand=brand;
        this.model=model;
        this.year=year;
    }
    public  void displaycar(){
        System.out.println("brand :"+brand);
        System.out.println("model :"+model);
        System.out.println("year :"+year);
    }
}
