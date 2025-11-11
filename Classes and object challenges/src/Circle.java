public class Circle {
    float rayon;
    public Circle(float rayon){
        this.rayon=rayon;
    }
    public  double getArea(){
        return  3.14*(rayon)*(rayon);
    }
    public  double getCircumference(){
        return 3.14*(rayon)*2;
    }
    public void display(){
        System.out.println("Area est :"+getArea());
        System.out.println("Circumference :"+getCircumference());
    }
}
