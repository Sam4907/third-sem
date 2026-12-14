public class Calculator<T extends Number>{
private T number;
Calculator(T number){
this.number=number;
}

public double getDoubleValue(){
return number.doubleValue();
}

public static void main(String[] args){
Calculator<Integer> intCalc=new Calculator<>(10);
System.out.println("Value: "+intCalc.getDoubleValue());
Calculator<Double> doubleCalc=new Calculator<>(5.5);
System.out.println("Value: "+doubleCalc.getDoubleValue());
}
}
