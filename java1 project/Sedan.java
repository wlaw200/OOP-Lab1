public class Sedan extends vehicle implements automobile {
    public Sedan(String brand) {
        super(brand);
    }

    @Override
    public void accelerate(int increment) {
        speed += increment;
        System.out.println(brand + " sedan accelerates to " + speed + " km/h");
    }

    // Overloading: accelerate() with no parameters
    public void accelerate() {
        speed += 10;
        System.out.println(brand + " sedan accelerates to " + speed + " km/h");
    }

    @Override
    public void stop() {
        speed = 0;
        System.out.println(brand + " sedan stops.");
    }

    @Override
    public void gas() {
        System.out.println(brand + " sedan refuels.");
    }

    @Override
    public void honk() {
        System.out.println(brand + " sedan honks: Beep beep!");
    }

    @Override
    public void opendoors() {
        System.out.println(brand + " sedan opens its doors.");
    }

    @Override
    public void playmusic() {
        System.out.println(brand + " sedan plays music.");
    }

}
