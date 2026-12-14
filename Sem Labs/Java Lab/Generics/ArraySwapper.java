public class ArraySwapper{
public <T> void swap(T[] array, int index1, int index2){
T temp=array[index1];
array[index1]=array[index2];
array[index2]=temp;
}

public static void main(String[] args){
ArraySwapper swapper=new ArraySwapper();
String[] words={"First", "Second"};
swapper.swap(words,0,1);
System.out.println(words[0]+" "+words[1]);
Integer[] numbers={10, 20};
swapper.swap(numbers, 0, 1);
System.out.println(numbers[0]+" "+numbers[1]);
}
}
