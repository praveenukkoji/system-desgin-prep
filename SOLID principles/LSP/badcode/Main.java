public class Main {

    public static void main(String[] args) {

        BirdService service = new BirdService();

        Bird sparrow = new Sparrow();
        Bird penguin = new Penguin();
        Bird eagle = new Eagle();

        service.makeBirdFly(sparrow);

        service.makeBirdFly(penguin); // throws error or function not supported

        service.makeBirdFly(eagle);

        // output:
        // Sparrow is flying

        // Exception in thread "main"
        // UnsupportedOperationException:
        // Penguins cannot fly

        // Eagle is flying
    }
}