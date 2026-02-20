import java.util.Scanner;
class Sensor {
    private String location;
    private double reading;
    public Sensor(String location, double reading) {
        this.location = location;
        if (reading < -50.0 || reading > 50.0) {
            this.reading = 0.0;
        } else {
            this.reading = reading;
        }
    }
    public String getlocation() {
        return location;
    }
    public double getreading() {
        return reading;
    }
}
public class Problem2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Sensor[] sensors = new Sensor[5];
        double total = 0;
        for (int i = 0; i < sensors.length; i++) {
            System.out.println("enter location" + (i + 1) + ": ");
            String location = input.nextLine();
            System.out.println("enter temperature ");
            double reading = input.nextDouble();
            input.nextLine();
            sensors[i] = new Sensor(location, reading);
            total += sensors[i].getreading();
        }
        double average = total / sensors.length;
        System.out.println("average temperature " + average);
    }
}