public class Developer implements Employee {

    @Override
    public void writeCode() {
        System.out.println("Writing code");
    }

    @Override
    public void manageTeam() {
        throw new UnsupportedOperationException();
    }

    @Override
    public void testApplication() {
        throw new UnsupportedOperationException();
    }
}