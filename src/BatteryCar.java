public class BatteryCar extends Car {
    private double chargeAmount;


    //
    public BatteryCar(){
    }

    public BatteryCar(String model, String color, int year, double price, double fuelAmount){
        super(model, color, year, price, fuelAmount);
    }


    public void horn () {
        IO.println("Peep Peep");
    }
}
