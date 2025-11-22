public class MainHotel {
    public static void main(String[] args) {
        //object dari CleaningStaff
        CleaningStaff cs = new CleaningStaff("Budi", 30, "Jakarta", "08123456789", "Cleaner", 3500000, "Morning", 15, true);
        
        //object dari KitchenStaff
        KitchenStaff ks = new KitchenStaff("Siti", 28, "Bandung", "0897654321", "Chef", 5000000, "Evening", "Indonesian Cuisine", true);

        //object dari Guest
        Guest g = new Guest("Laras", 25, "Surabaya", "08767676766", 101, 3, "Paid");

        System.out.println("\n=== CLEANING STAFF ===");
        cs.display();

        System.out.println("\n=== KITCHEN STAFF ===");
        ks.display();

        System.out.println("\n=== GUEST ===");
        g.display();

        

    }
}