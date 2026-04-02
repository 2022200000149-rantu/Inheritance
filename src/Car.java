public class Car {
    private String model;
    private String color;
    private int year;
    private double price;
    private double fuelAmount;

    //Constructors
    public Car (){
        this.fuelAmount = fuelAmount;
    }
    public Car (String model, String color, int year, double price, double fuelAmount){
        this.model = model;
        this.color = color;
        this.year = year;
        this.price = price;
        this.fuelAmount = fuelAmount;
    }


    //Setter's and Getter's
    public void setModel(String model){
        this.model = model;
    }
    public String getModel(){
        return model;
    }

    public void setColor (String color) {
        this.color = color;
    }
    public String getColor () {
        return color;
    }

    public void setYear (int year) {
        this.year = year;
    }
    public int getYear () {
        return year;
    }

    public void setPrice (double price) {
        this.price = price;
    }
    public double getPrice () {
        return price;
    }

    public void setFuelAmount (double fuelAmount) {
        this.fuelAmount = fuelAmount;
    }
    public double getFuelAmount () {
        return fuelAmount;
    }

    public void horn(){
        IO.println(this.model + "Beep Beep");
    }

}
