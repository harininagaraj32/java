import java.io.FileInputStream;
public class DataStreamExample {
public static void main(String[]args) {
try{
FileInputStream fis = new FileInputStream("testout.txt");
int i=fin.read();
System.out.println((char)i);
fin.close();
}catch(Exception e){System.out.println(e);}
}
}