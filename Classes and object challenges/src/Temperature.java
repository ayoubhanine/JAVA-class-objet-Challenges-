public class Temperature {
    double celsuis;
    public Temperature(double celsuis){
        this.celsuis=celsuis;
    }
   public double toFahrenheit(){
        return (celsuis *9/5) + 32;
   }
   public void display(){
        System.out.println("en celsuis :"+celsuis);
       System.out.println("en Fahrenheit :"+toFahrenheit());
   }
}
