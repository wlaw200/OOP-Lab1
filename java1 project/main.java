public class main {
    public static void main(String[] args) {
        Sedan mySedan = new Sedan("Toyota");

        // Demonstrating Overriding (from Vehicle abstract class)
        mySedan.accelerate(50);

        // Demonstrating Overloading (two accelerate methods with different signatures)
        mySedan.accelerate(); // calls accelerate() with no parameters
        mySedan.accelerate(120); // calls accelerate(int) with parameter

        mySedan.stop();
        mySedan.gas();
        mySedan.honk();
    }
}
