public class Sportscar extends vehicle implements automobile {
    public Sportscar(String brand) {
        super(brand);
    }

    @Override
    public void accelerate(int increment) {
        speed += increment;
        System.out.println(brand + " sportscar accelerates to " + speed + " km/h");
    }

    // Overloading: accelerate() with no parameters
    public void accelerate() {
        speed += 20;
        System.out.println(brand + " sportscar accelerates to " + speed + " km/h");
    }

    @Override
    public void stop() {
        speed = 0;
        System.out.println(brand + " sportscar stops.");
    }

    @Override
    public void gas() {
        System.out.println(brand + " sportscar refuels.");
    }

    @Override
    public void honk() {
        System.out.println(brand + " sportscar honks: Beep beep!");
    }

    @Override
    public void opendoors() {
        System.out.println(brand + " sportscar opens its doors.");
    }

    @Override
    public void playmusic() {
        System.out.println(brand + " sportscar plays music.");
    }

}
