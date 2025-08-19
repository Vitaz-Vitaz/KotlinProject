public class Guest extends User {
    public Guest(String userId, String name) {
        super(userId, name);
    }

    @Override
    public int getMaxBooks() { return 1; }

    @Override
    public int getLoanPeriod() { return 7; }
}