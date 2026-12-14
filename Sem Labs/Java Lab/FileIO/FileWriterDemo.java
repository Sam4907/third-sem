import java.io.*;
class FileWriterDemo{
public static void main(String[] args)throws IOException{
FileWriter fw=new FileWriter("cricket.txt", true);
fw.write(99);
fw.write("cbit\nsoftware solutions");
fw.write("\n");
char[] ch={'a','b','c'};
fw.write(ch);
fw.write("\n");
fw.flush();
fw.close();
}
}
