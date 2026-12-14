import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.stream.*;
public class Analyser{
public static void main(String[] args) throws Exception{
Path p=Paths.get("students.csv");
if(!Files.exists(p)){
System.out.println("File not found");
return;
}
List<String> ln=Files.lines(p).skip(1).collect(Collectors.toList());
List<Student> vs=new ArrayList<>();
List<String> inv=new ArrayList<>();
List<String> bm=new ArrayList<>();
List<String> ba=new ArrayList<>();
for(String l:ln){
if(l.trim().isEmpty()) continue;
String[] f=l.split(",");
if(f.length<5){
inv.add(l+" - Incomplete row");
continue;
}
String r=f[0].trim();
String n=f[1].trim();
String d=f[2].trim();
String mStr=f[3].trim();
String aStr=f[4].trim();
if(r.isEmpty()){
inv.add(l+"- Missing roll number");
continue;
}
int mk=0;
int at=0;
try{
mk=Integer.parseInt(mStr);
}catch(NumberFormatException e){
inv.add(l+"- Marks is not numeric");
continue;
}
try{
at=Integer.parseInt(aStr);
}catch(NumberFormatException e){
inv.add(l+"- Attendance is not numeric");
continue;
}
if(at<0||at>100){
inv.add(l+"- Attendance outside range 0 to 100");
continue;
}
Student s=new Student(r,n,d,mk,at);
vs.add(s);
if(mk<40){
bm.add(r+"- "+n+"- "+d+"- "+mk);
}
if(at<75){
ba.add(r+"- "+n+"- "+d+"- "+at+"%");
}
}
Files.write(Paths.get("below_marks.txt"),bm);
System.out.println("below_marks.txt:");
bm.forEach(System.out::println);
Files.write(Paths.get("below_attendance.txt"),ba);
System.out.println("\nbelow_attendance.txt");
ba.forEach(System.out::println);
Files.write(Paths.get("invalid_records.txt"),inv);
System.out.println("\ninvalid_records.txt: ");
inv.forEach(System.out::println);
List<Student> hg=vs.stream().filter(s->s.mk>=75).sorted((s1,s2)->Integer.compare(s2.mk,s1.mk)).collect(Collectors.toList());
double avg=vs.stream().mapToDouble(s->s.mk).average().orElse(0.0);
List<Student> top=vs.stream().sorted((s1,s2)->Integer.compare(s2.mk,s1.mk)).limit(3).collect(Collectors.toList());
Map<String,Double> dg=vs.stream().collect(Collectors.groupingBy(s->s.d,Collectors.averagingDouble(s->s.mk)));
String sId="2301";
Optional<Student> res=vs.stream().filter(s->s.r.equals(sId)).findFirst();
double lSum=0;
for(Student s:vs){
lSum+=s.mk;
}
double lAvg=vs.isEmpty()?0:lSum/vs.size();
String tStr=top.stream().map(s->s.n+" ("+s.mk+")").collect(Collectors.joining(", "));
List<String> rep=new ArrayList<>();
rep.add("Valid records: "+vs.size());
rep.add("Invalid records: "+inv.size());
rep.add("Class average: "+String.format("%.2f",avg));
rep.add("Top performers: "+tStr);
rep.add("Department averages: "+dg.toString());
rep.add("Below marks count: "+bm.size());
rep.add("Below attendance count: "+ba.size());
Files.write(Paths.get("summary_report.txt"),rep);
System.out.println("\nsummary_report.txt: ");
rep.forEach(System.out::println);
}
}
class Student{
String r,n,d;
int mk,at;
Student(String r,String n,String d,int mk,int at){
this.r=r;
this.n=n;
this.d=d;
this.mk=mk;
this.at=at;
}
}
