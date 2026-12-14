package CricketMatch;
public class BroadcastGraphics implements Runnable{
private MatchScoreBoard scoreboard;
private int totalBalls;

public BroadcastGraphics(MatchScoreBoard scoreboard,int totalBalls){
this.scoreboard=scoreboard;
this.totalBalls=totalBalls;
}

public void run(){
for(int i=0;i<totalBalls;i++){
try{
scoreboard.waitForNextBall();
System.out.println("Graphics: "+scoreboard.getScoreSnapshot());
}
catch(InterruptedException e){
Thread.currentThread().interrupt();
}
}
}
}