public abstract class vehicle {
    protected String brand;
    protected int speed;
    
public vehicle(String brand) {
        this.brand = brand;
        this.speed = 0;
    }

    public abstract void accelerate(int increment);
    public abstract void stop();
    public abstract void gas();

    public String getBrand() {
        return brand;
    }


    
}
