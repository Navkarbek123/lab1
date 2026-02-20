import java.util.Scanner;
class StepCounter {
    private static int totalstepsallusers = 0;
    private int individualsteps = 0;
    public void walk(int steps) {
        individualsteps += steps;
        totalstepsallusers += steps;
    }
    public int getindividualsteps() {
        return individualsteps;
    }
    public static int gettotalstepsallusers() {
        return totalstepsallusers;
    }
    public static void resetglobalsteps() {
        totalstepsallusers = 0;
    }
}
public class Problem3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        StepCounter usera = new StepCounter();
        StepCounter userb = new StepCounter();
        System.out.print("enter steps for user a ");
        int a = input.nextInt();
        usera.walk(a);
        System.out.print("enter steps for user b ");
        int b = input.nextInt();
        userb.walk(b);

        System.out.println("user a steps " + usera.getindividualsteps());
        System.out.println("user b steps " + userb.getindividualsteps());
        System.out.println("total steps all users " + StepCounter.gettotalstepsallusers());
        StepCounter.resetglobalsteps();
        System.out.println("total steps after reset " + StepCounter.gettotalstepsallusers());
    }
}