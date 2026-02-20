class StopWatch {
    private long starttime;
    private long endtime;

    public void start() {
        starttime = System.currentTimeMillis();
    }
    public void stop() {
        endtime = System.currentTimeMillis();
    }
    public long getelapsedtime() {
        return endtime - starttime;
    }
}
class MathTool {
    public long factorialRecursive(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }
        return n * factorialRecursive(n - 1);
    }
    public long factorialIterative(int n) {
        long result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }
}
public class Problem4 {
    public static void main(String[] args) {
        MathTool tool = new MathTool();
        StopWatch watch = new StopWatch();
        watch.start();
        for (int i = 0; i < 1000000; i++) {
            tool.factorialRecursive(20);
        }
        watch.stop();
        long recursivetime = watch.getelapsedtime();
        watch.start();
        for (int i = 0; i < 1000000; i++) {
            tool.factorialIterative(20);
        }
        watch.stop();
        long iterativetime = watch.getelapsedtime();
        System.out.println("recursive time " + recursivetime);
        System.out.println("iterative time " + iterativetime);
    }
}