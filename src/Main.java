void main () {
    IO.println("Hello from Car class");

    Car c1 = new Car();
    c1.setModel("BMW");
    // IO.println(c1.getModel());
    c1.setFuelAmount(100);
    // IO.println(c1.getFuelAmount());

    Car c2 = new Car("Axio", "Black", 2000, 8888.58, 45.36);
    // IO.println(c2.getModel());
    // c2.horn();

    BatteryCar tesla = new BatteryCar();
     tesla.setModel("TATA");
     IO.println(tesla.getModel());

    BatteryCar battery = new BatteryCar("Tesla", "Blue", 2004, 999.999, 108.108);
    battery.setFuelAmount(108.1);
    // IO.println(battery.getFuelAmount());
    // battery.horn();

    WaterCar water = new WaterCar();
    water.horn();


}