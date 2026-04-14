public class motorcycle extends vehicle {
    public motorcycle(String brand) {
        super(brand);
    }

    @Override
    public void accelerate(int increment) {
        speed += increment;
        System.out.println(brand + " motorcycle accelerates to " + speed + " km/h");
    }

    @Override
    public void stop() {
        speed = 0;
        System.out.println(brand + " motorcycle stops.");
    }

    @Override
    public void gas() {
        System.out.println(brand + " motorcycle refuels.");
    }
}

