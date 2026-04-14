public class Bus extends vehicle {
    public Bus(String brand) {
        super(brand);
    }

    @Override
    public void accelerate(int increment) {
        speed += increment;
        System.out.println(brand + " bus accelerates to " + speed + " km/h");
    }

    @Override
    public void stop() {
        speed = 0;
        System.out.println(brand + " bus stops.");
    }

    @Override
    public void gas() {
        System.out.println(brand + " bus refuels.");
    }
}
