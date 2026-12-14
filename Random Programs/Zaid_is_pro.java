import java.util.*;
import java.util.concurrent.TimeUnit;
public class Zaid_is_pro
{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("I can Guess the time !");
        try {
            // Pause for 3 seconds
            TimeUnit.SECONDS.sleep(2); 
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("What is the time now ?");
        String str=in.nextLine();
        System.out.println("the time is "+str+" !!!");
    }
}