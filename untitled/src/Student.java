public class Student extends User {
    public Student(String userId, String name) {
        super(userId, name);
    }

    @Override
    public int getMaxBooks() { return 3; }

    @Override
    public int getLoanPeriod() { return 14; }
}