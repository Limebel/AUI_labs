import java.util.*;

public class Main {
    public static void main(String[] args) {
        //Task 3
        List<GoTCharacter> test = new ArrayList<>();
        GoTCharacter tywin = new GoTCharacter("Lannister Tywin", 58, false);
        GoTCharacter jaime = new GoTCharacter("Lannister Jaime", 34, true);
        GoTCharacter cersei = new GoTCharacter("Lannister Cersei", 34, true);
        GoTCharacter myrcella = new GoTCharacter("Baratheon Myrcella", 10, true);
        GoTCharacter eddard = new GoTCharacter("Stark Eddard", 35, false); //True Age 36
        GoTCharacter bran = new GoTCharacter("Stark Brandon", 10, true);
        GoTCharacter sansa = new GoTCharacter("Stark Sansa", 14, true);
        GoTCharacter joffrey = new GoTCharacter("Baratheon Joffrey", 14, false);
        GoTCharacter walder = new GoTCharacter("Frey Walder", 92, true);
        GoTCharacter lothar = new GoTCharacter("Frey Lothar", 35, true);

        cersei.addChild(myrcella);
        cersei.addChild(joffrey);
        jaime.addChild(myrcella);
        jaime.addChild(joffrey);
        tywin.addChild(cersei);
        tywin.addChild(jaime);
        eddard.addChild(bran);
        eddard.addChild(sansa);
        walder.addChild(lothar);

        test = List.of(tywin, jaime, cersei, myrcella, eddard,
                bran, sansa, joffrey, walder, lothar);

        Set<GoTCharacter> set;
        System.out.println();
        System.out.println("Hash set: ");
        set = new HashSet<>(test);
        print_GoTCharacters(set);
        System.out.println();
        System.out.println("Tree set: ");
        set = new TreeSet<>(test);
        print_GoTCharacters(set);
        System.out.println();
        System.out.println("Tree set with custom comparator: ");
        set = new TreeSet<>(new YoungComparator());
        set.addAll(test);
        print_GoTCharacters(set);

        //task 4
        System.out.println();
        System.out.println("Genealogical tree: ");
        Set<GoTCharacter> family_roots = find_ancestors(set);
        for (GoTCharacter c :  family_roots) {
            c.printGenealogicalTree(0);
        }

        //task5
        System.out.println();
        System.out.println("Hash map: ");
        Map<GoTCharacter, Integer> map = mapWithDescendants(set, "hash");
        printDescendants(map);
        System.out.println();
        System.out.println("Tree map: ");
        map = mapWithDescendants(set, "tree");
        printDescendants(map);

    }
    // task 3
    public static void print_GoTCharacters(Set<GoTCharacter> set){
        for (GoTCharacter c : set) {
            System.out.println(c);
        }
    }

    //task 4
    public static Set<GoTCharacter> find_ancestors(Set<GoTCharacter> all){
        Set <GoTCharacter> ancestors = new HashSet<>();
        Set<GoTCharacter> children = new HashSet<>();
        for (GoTCharacter c : all) {
            Set<GoTCharacter> c_children = c.getChildren();
            children.addAll(c_children);
        }
        for (GoTCharacter c : all) {
            if (!children.contains(c)) {
                ancestors.add(c);
            }
        }
        return ancestors;
    }

    //task 5
    public static Map<GoTCharacter, Integer> mapWithDescendants(Set<GoTCharacter> all, String type){
        Map<GoTCharacter, Integer> descendantsMap;
        if (type.equals("hash")) {
            descendantsMap= new HashMap<GoTCharacter, Integer>();
        }
        else if (type.equals("tree")) {
            descendantsMap= new TreeMap<GoTCharacter, Integer>();
        }
        else {
            descendantsMap= new HashMap<GoTCharacter, Integer>();
        }
        for(GoTCharacter c : all){
            descendantsMap.put(c, c.countDescendants());
        }
        return descendantsMap;
    }

    public static void printDescendants (Map<GoTCharacter, Integer> map){
        for (Map.Entry<GoTCharacter, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " → " + entry.getValue());
        }
    }
}