public class DataContainer<T>{
private T data;
DataContainer(T data){
this.data=data;
}

public T getData(){
return data;
}

public static void main(String[] args){
DataContainer<String> name=new DataContainer<>("Hugo");
System.out.println("Name: "+name.getData());
DataContainer<Integer> age=new DataContainer<>(23);
System.out.println("Age: "+age.getData());
}
}
