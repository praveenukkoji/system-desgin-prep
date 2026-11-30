public class Manager implements Employee {

    @Override
    public void writeCode() {
        throw new UnsupportedOperationException();
    }

    @Override
    public void manageTeam() {
        System.out.println("Managing team");
    }

    @Override
    public void testApplication() {
        throw new UnsupportedOperationException();
    }
}