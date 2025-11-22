public class Staff extends Person {
    String position;
    double salary;
    String workShift;

    public Staff(String name, int age, String addres, String phoneNumber, String position, double salary, String workShift){
        super(name, age, addres,  phoneNumber);
        this.position = position;
        this.salary =salary;
        this. workShift =  workShift;
     }
     
     @Override
     public void display(){
        super.display();
        System.out.println("Position: " + position);
        System.out.println("Salary: " + salary);
        System.out.println("WorkShift: " + workShift);
     }
    
    }


