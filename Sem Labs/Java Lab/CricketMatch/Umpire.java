package CricketMatch;
import java.util.Random;

public class Umpire extends Thread{
private MatchScoreBoard scoreboard;
private int totalBalls;
private Random random=new Random();

public Umpire(MatchScoreBoard scoreboard,int totalBalls){
this.scoreboard=scoreboard;
this.totalBalls=totalBalls;
}

public void run(){
for(int i=1;i<=totalBalls;i++){
int value=random.nextInt(10);
boolean isWicket=value==9;
int runs=0;

if(!isWicket){
runs=random.nextInt(7);
}

scoreboard.recordBall(runs,isWicket);

if(isWicket){
System.out.println("Umpire: WICKET");
}
else{
System.out.println("Umpire: "+runs+" run(s)");
}

try{
Thread.sleep(500);
}
catch(InterruptedException e){
Thread.currentThread().interrupt();
}
}

System.out.println("Umpire: Innings completed");
}
}