import java.io.*;
public class ReaderExample {
public static void main(String[] args) {
try {
Reader reader = new FileReader("Dvarshi.txt");
int data = reader.read();
while (data != -1){
System.out.println((char) data);
data = reader.read();
}
