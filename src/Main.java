public class Main{
    public static void main(String[] args){
        Car car1=new Car("Phantom", "Rolls-Royce", 2023, 550000.00, "Black", 4);
        System.out.println(car1.toString());
        car1.sell(1);
        car1.setColor("White");
        car1.setPrice(575000.00);
        car1.delivery(2);
        System.out.println("After updates:");
        System.out.println(car1.toString());


    }
}