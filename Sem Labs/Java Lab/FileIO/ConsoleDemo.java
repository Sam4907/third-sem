import java.io.*;
public class ConsoleDemo{
public static void main(String[] args){
Console console=System.console();
if(console==null){
System.out.println("No console: non-interactive mode!");
System.exit(0);
}
System.out.print("Enter your username: ");
String username=console.readLine();
System.out.print("Enter your password: ");
String password=console.readLine();
}
}
