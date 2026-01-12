import java.util.HashSet;
import java.util.Set;
import java.util.Objects;

//Task 1
public class GoTCharacter implements Comparable<GoTCharacter>{
            private String name;
    private int age;
    private boolean alive;
    private Set<GoTCharacter> children;
    public GoTCharacter(String name, int age, boolean alive) {
        this.name = name;
        this.age = age;
        this.alive = alive;
        this.children = new HashSet<>();
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public Integer getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public Boolean getAlive() {
        return alive;
    }
    public void setAlive(boolean alive) {
        this.alive = alive;
    }
    public Set<GoTCharacter> getChildren() {
        return children;
    }
    public void addChild(GoTCharacter child) {
        this.children.add(child);
    }

    @Override
    public int compareTo(GoTCharacter other){
        if(this.name.compareTo(other.name) != 0){
            return this.name.compareTo(other.name);
        }
        else if(this.age != other.age){
            return Integer.compare(this.age, other.age);
        }
        else return Boolean.compare(this.alive, other.alive);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof GoTCharacter)) return false;
        GoTCharacter that = (GoTCharacter) o;
        return this.age == that.age &&
                this.alive == that.alive &&
                Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, age, alive);
    }

    @Override
    public String toString() {
        return String.format("%s (age %d, %s)",
                name, age, alive ? "alive" : "dead");
    }

    //task4
    public void printGenealogicalTree(int level){
        for(int i = 0; i < level; i++){
            System.out.print("--");
        }
        System.out.print(">");
        System.out.println(this.toString());
        for(GoTCharacter child : this.children){
            child.printGenealogicalTree(level + 1);
        }
    }

    //task5
    public int countDescendants(){
        Set<GoTCharacter> descendants = getDescendants(new HashSet<>());
        return descendants.size();
    }

    public Set<GoTCharacter> getDescendants(Set<GoTCharacter> collector){
        for(GoTCharacter child : this.children){
            collector.add(child);
            child.getDescendants(collector);
        }
        return collector;
    }
}
