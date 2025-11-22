public class Guest extends Person {
    int roomNumber;
    int stayDuration;
    String paymentStatus;

    public Guest(String name, int age, String addres, String phoneNumber, int roomNumber, int  stayDuration, String paymentStatus){
        super(name, age, addres, phoneNumber);
        this.roomNumber = roomNumber;
        this. stayDuration =  stayDuration;
        this.paymentStatus = paymentStatus;
    }

    public void display(){
        super.display();
        System.out.println("RoomNumber: " + roomNumber);
        System.out.println("StayDuration: " +  stayDuration);
        System.out.println("PaymentStatus: " + paymentStatus);

        
    }
    
}
