public class Tester implements Employee {
    
    @Override
    public void writeCode() {
        throw new UnsupportedOperationException();
    }

    @Override
    public void manageTeam() {
        throw new UnsupportedOperationException();
    }

    @Override
    public void testApplication() {
        System.out.println("Testing application");
    }
}