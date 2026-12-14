import java.io.*;
import java.util.Scanner;
public class InputDemo{
public static void main(String[] args)throws IOException{
BufferedReader reader=new BufferedReader(new InputStreamReader(System.in));
System.out.print("Enter your name: ");
String name=reader.readLine();
System.out.println("Your name is: "+name);

Scanner scanner=new Scanner(System.in);
System.out.print("Enter your nationality: ");
String nationality=scanner.nextLine();
System.out.print("Enter your age: ");
int age=scanner.nextInt();
}
}
