public class Rectangle_Area {
    int length;
    int width;
    public  Rectangle_Area(int length,int width){
        this.length=length;
        this.width=width;}
   public int calculateArea(){
        return length*width;}
    public void display(){
        System.out.println("langeur :"+length);
        System.out.println("largeur :"+width);
        System.out.println("larea est :"+calculateArea());
    }
    }
