class FoodItem{
    // instance var
    int itemId;
    String itemName;
    double price;
    // static var
    static String cafeteriaName = "Ucampus Cafeteria";
    static double serviceCharge = 10.0;
    static int totalFoodItems = 0;
    // instance methods
    void addFoodItem(int id, String name, double price){
        this.itemId =  id;
        this.itemName = name;
        this.price = price;

        totalFoodItems += 1;
    }
    void calculateFinalPrice(){
        double finalPrice = price + (price * serviceCharge / 100);
        System.out.println(finalPrice);
    }
    void displayItemDetails(){
        double finalPrice = price + (price * serviceCharge / 100);
        System.out.println(itemId);
        System.out.println(itemName);
        System.out.println(price);
        System.out.println(finalPrice);
    }
    // static methods
    static void changeServiceCharge(double newCharge){
        serviceCharge = newCharge;
    }
    static void displayCafeteriaDetails(){
        System.out.println(cafeteriaName);
        System.out.println(serviceCharge);
        System.out.println(totalFoodItems);
    }
}
public class ucampusHW {
    public static void main(String args[]){
        FoodItem item1 = new FoodItem();
        FoodItem item2 = new FoodItem();
        FoodItem item3 = new FoodItem();

        item1.addFoodItem(101, "veg sandwich", 80);
        item2.addFoodItem(102, "cold coffee", 120);
        item3.addFoodItem(103, "Panner wrap", 150);

        FoodItem.displayCafeteriaDetails();

        item1.displayItemDetails();
        item2.displayItemDetails();
        item3.displayItemDetails();

        FoodItem.changeServiceCharge(15);

        System.out.println("After Updating Service Charge");

        item1.displayItemDetails();
        item2.displayItemDetails();
        item3.displayItemDetails();
    }
}
