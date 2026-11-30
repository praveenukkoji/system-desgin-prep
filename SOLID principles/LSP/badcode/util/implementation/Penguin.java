package badcode;

public class Penguin implements Bird {

    @Override
    public void fly() {
        throw new UnsupportedOperationException(
            "Penguins cannot fly"
        );
    }

    @Override
    public void eat() {
        System.out.println("Penguin is eating");
    }
}