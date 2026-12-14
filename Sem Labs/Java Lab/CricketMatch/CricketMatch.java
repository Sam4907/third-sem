package CricketMatch;
public class CricketMatch{
public static void main(String[] args) throws InterruptedException{
int totalBalls=12;

MatchScoreBoard scoreboard=new MatchScoreBoard();

Umpire umpire=new Umpire(scoreboard,totalBalls);
Thread commentator=new Thread(new Commentator(scoreboard,totalBalls*2));
Thread graphics=new Thread(new BroadcastGraphics(scoreboard,totalBalls));

umpire.setPriority(Thread.MAX_PRIORITY);
commentator.setPriority(Thread.NORM_PRIORITY);
graphics.setPriority(Thread.NORM_PRIORITY);

System.out.println("Umpire state after creation: "+umpire.getState());

umpire.start();
commentator.start();
graphics.start();

Thread.sleep(250);

System.out.println("Umpire state while sleeping: "+umpire.getState());

umpire.join();

commentator.join();
graphics.join();

System.out.println("Umpire state after finishing: "+umpire.getState());
System.out.println("Final Match Summary: "+scoreboard.getFinalScore());
}
}