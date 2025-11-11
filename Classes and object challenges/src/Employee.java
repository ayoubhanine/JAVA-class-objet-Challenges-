public class Employee {
    String name;
    float salary;
    public Employee(String name,float salary){
        this.name=name;
        this.salary=salary;
    }
    public float annualSalary(){
        return salary*12;
    }
    public void display(){
        System.out.println("votre nom :"+name);
        System.out.println("votre salaire :"+salary);
        System.out.println("votre salaire annual :"+annualSalary());
    }
}
