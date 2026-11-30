public Main {
    public static void main(String[] args) {
        BirdService service = new BirdService();

    Bird penguin = new Penguin();
    Bird sparrow = new Sparrow();
    Bird eagle = new Eagle();

    service.makeBirdEat(penguin);
    service.makeBirdEat(sparrow);
    service.makeBirdEat(eagle);

    service.makeBirdFly((Flyable) sparrow);
    service.makeBirdFly((Flyable) eagle);
    // Penguin is never passed to the flying operation.
    }
}