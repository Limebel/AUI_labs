import java.util.Comparator;

//Task 2
public class YoungComparator implements Comparator<GoTCharacter> {
    @Override
    public int compare(GoTCharacter a, GoTCharacter b) {
        if (a.getAge() != b.getAge()) {
            return Integer.compare(a.getAge(), b.getAge());
        }
        else if (a.getAlive() != b.getAlive()) {
            return Boolean.compare(a.getAlive(), b.getAlive());
        }
        else return a.getName().compareTo(b.getName());
    }
}
