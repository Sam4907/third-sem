package CricketMatch;
public class MatchScoreBoard{
private int runs=0;
private int wickets=0;
private int overs=0;

public synchronized void recordBall(int runs,boolean isWicket){
this.runs+=runs;

if(isWicket){
this.wickets++;
}

this.overs++;

notifyAll();
}

public synchronized String getScoreSnapshot(){
return "Runs: "+runs+", Wickets: "+wickets+", Balls: "+overs;
}

public synchronized void waitForNextBall() throws InterruptedException{
wait();
}

public synchronized String getFinalScore(){
return "Runs: "+runs+", Wickets: "+wickets+", Balls: "+overs;
}
}