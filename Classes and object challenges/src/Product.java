public class Product{
    int id;
    String name;
    float Price;
    public Product(int id,String name,float Price){
        this.id=id;
        this.name=name;
        this.Price=Price;
    }
    public   void displayProduct(){
        Product prd=new Product(1,"LAPTOP",1500);
        System.out.println("id :"+id);
        System.out.println("name :"+name);
        System.out.println("Price :"+Price);
    }

}