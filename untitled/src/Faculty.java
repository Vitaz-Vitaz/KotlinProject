public class Faculty extends User {
    public Faculty(String userId, String name) {
        super(userId, name);
    }

    @Override
    public int getMaxBooks() { return 10; }

    @Override
    public int getLoanPeriod() { return 30; }
}