import java.util.HashMap;
import java.util.Map;
public class HashMap {
public static void main(String[] args){
Map<String, Integer> ages = new HashMap<>();
ages.put("Alice",25);
ages.put("Bob",30);
ages.put("Carol",28);
ages.put("David",35);
System.out.println("Original map:" + ages);
int aliceAge = ages.get("Alice");
System.out.println("Alice's age:" + aliceAge);
ags.put("Alice", 26);
System.out.println("Updated map after chainging Alice's age:" + ages);
System.out.println("Contains key 'Bob'?" + ages.containsKey("Bob"));
System.out.println("Contains key 35?" + ages.containsValue(35));
ages.remove("David");
System.out.println("Map after removing David: " + ages);
}
}


