import javax.xml.namespace.QName;

public class Student{
    String name;
    int age;
    char grade;
    public Student(String name,int age,char grade){
        this.name=name;
        this.age=age;
        this.grade=grade;
    }
public  void displayInfo(){
    //Student etd1 = new Student("ayoub",25,'B');
        System.out.println("votre nom est :"+name);
        System.out.println("votre age est :"+age);
        System.out.println("votre grade est :"+grade);
}

}