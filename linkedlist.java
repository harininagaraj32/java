import java.util.Linkedlist;
import java.util.Lists;
public class linkedList {
public static void main(String[] args) {
List<String> LinkedList = new LinkedList<> ();
linkedList.add("Dog");
linkedList.add("cat");
linkedList.add("Cow");
System.out.println("LinkedList: " + linkedList);
String animal = linkedList.get(0);
System. out.println("Accessed element in LinkedList: " + animal);
linkedList.set(2,"Horse");
System.out.println("Modified LinkedList: " + linkedList);
linkedList.remove(1);
System.out.println("LinkedList after removal: " + linkedList);
((LinkedList<String>) linkedList).addFirst("Zebra");
System.out.println("LinkedList after addFirst: " + linkedList);
  }
}

