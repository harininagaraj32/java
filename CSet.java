import java.util.HashSet;
import java.util.TreeSet;
import java.util.Set;
public class CSet {
public static void main(String[] args) {
Set<String> hashSet = new HashSet<>();
hashSet.add("Mango");
hashSet.add("Mango");
hashSet.add("Apple");
hashSet.add("Bananna");
hashSet.add("Mango");
hashSet.add("Cherry");
hashSet.add("null");
System.out.println("HashSet elements (unordered): " + hashSet);
System.out.println("Does HashSet contain 'Apple'?" + hashSet.contains("Apple"));
hashSet.remove("Mango");
System.out.println("HashSet after removing 'Mango':" + hashSet);

Set<String> treeSet = new TreeSet<>();
treeSet.add("Mango");
treeSet.add("Apple");
treeSet.add("Banana");
treeSet.add("Mango");
treeSet.add("Cherry");

System.out.println("\nTreeSet elements (sorted): " + treeSet);

System.out.println("Does TreeSet contain 'Banana'?" + treeSet.contains("Banana"));
System.out.println("First element in TreeSet: " + ((TreeSet<String>)treeSet).first());
}
}