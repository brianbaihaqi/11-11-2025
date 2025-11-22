public class KitchenStaff extends Staff {

    String spesialty;
    boolean handlesIventory;

    public KitchenStaff(String name, int age, String addres, String phoneNumber, String position, double salary, String workShift, String spesialty, boolean handlesIventory){
         super(name, age, addres, phoneNumber, position, salary, workShift);
          this.spesialty = spesialty;
          this.handlesIventory = handlesIventory;
    }

    public void display(){
        super.display();
        System.out.println("Spesialty: " +spesialty);
        System.out.println("HandlesIventory: " + handlesIventory);
    }
   
}


