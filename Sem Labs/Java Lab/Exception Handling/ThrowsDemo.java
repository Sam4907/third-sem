public class ThrowsDemo{
public static void checkAge(int age)throws ArithmeticException{
if(age<18){
throw new ArithmeticException("Access denied.");
}
else{
System.out.println("Access granted.");
}
}
public static void main(String[] args){
try{
checkAge(15);
}
catch(ArithmeticException e){
System.out.println("Exception caught: "+e.getMessage());
}
}
}
