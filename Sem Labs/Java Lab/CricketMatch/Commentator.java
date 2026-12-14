package CricketMatch;
public class Commentator implements Runnable{
private MatchScoreBoard scoreboard;
private int totalReadings;

public Commentator(MatchScoreBoard scoreboard,int totalReadings){
this.scoreboard=scoreboard;
this.totalReadings=totalReadings;
}

public void run(){
for(int i=0;i<totalReadings;i++){
System.out.println("Commentator: "+scoreboard.getScoreSnapshot());

try{
Thread.sleep(300);
}
catch(InterruptedException e){
Thread.currentThread().interrupt();
}
}
}
}