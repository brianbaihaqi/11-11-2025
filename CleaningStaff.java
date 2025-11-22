public class CleaningStaff extends Staff {
    int roomsCleanedPerDay;
    boolean usedCleaningRobot;

    public CleaningStaff(String name, int age, String addres, String phoneNumber, String position, double salary, String workShift, int roomsCleanedPerDay, boolean usedCleaningRobot){
        super(name, age,addres, phoneNumber, position, salary, workShift);
        this.roomsCleanedPerDay = roomsCleanedPerDay;
        this.usedCleaningRobot = usedCleaningRobot;

    
    }
    public CleaningStaff() {
        name = "haki";
        age = 16;
        addres = "tulungagung";
        phoneNumber = "755777";
        position = "kitchem staff";
        salary = 30000;
        workShift = "siang";
        roomsCleanedPerDay = 15;
        usedCleaningRobot = false;
        
    }

    public void display(){
        super.display();
        System.out.println("RoomsCleanedPerDay: " + roomsCleanedPerDay);
        System.out.println("UsedCleaningRobot: " +usedCleaningRobot);
    }

}