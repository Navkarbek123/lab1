//prob1
//import java.util.Scanner;
//public class main {
//    public static void main(String[] args) {
//        Scanner sc= new Scanner(System.in);
//        double cappucinop = 4.5;
//        double muffinp = 3.0;
//        System.out.print("how many cappucinos you want");
//        int cappucino = sc.nextInt();
//        System.out.print("how many mufins you want");
//        int muffin = sc.nextInt();
//        double total= ((cappucinop*cappucino)+(muffinp*muffin));
//        double tax = total*0.08;
//        double tip= 5.0;
//        double grandtotal= tip+ tax+ total;
//        System.out.println("grandtotal: " + grandtotal);
//
//    }
//}
//prob2
//import java.util.Scanner;
//public class main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.println("input distance");
//        double dis = sc.nextDouble();
//        double price = 12.500;
//        double totalf = (dis / 100) * 8.5;
//        double totalp = totalf * price;
//        System.out.println(" Distance: " + dis);
//        System.out.println("Fuel needed: " + totalf);
//        System.out.println("Total cost: " + totalp);
//    }
//}
//prob3
//import java.util.Scanner;
//public class main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.print("Enter total seconds: ");
//        int totalsecond = sc.nextInt();
//        int hour = totalsecond/3600;
//        int rem = totalsecond%3600;
//        int minute = rem/60;
//        int second = rem%60;
//        System.out.println(hour + " hours, " + minute + " minutes, " + second + " seconds");
//    }
//}
//prob4
//import java.util.Scanner;
//public class main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.print("enter age: ");
//        int age = sc.nextInt();
//        int price;
//        if (age <= 12) {
//            price = 7;
//        }
//        else if (age <= 17) {
//            price = 10;
//        }
//        else if (age <= 64) {
//            price = 15;
//        }
//        else {
//            price = 10;
//        }
//        System.out.println("ticket Price:" + price);
//        sc.close();
//    }
//}
//prob5
//import java.util.Scanner;
//public class main {
//    public static void main(String[] args) {
//        Scanner sc =new Scanner(System.in);
//        System.out.print("enter year: ");
//        int year=sc.nextInt();
//        if ((year% 4 == 0 && year% 100>0) || (year%400 == 0)) {
//            System.out.println("leap year");
//        } else {
//            System.out.println("not leap year");
//        }
//        sc.close();
//    }
//}
//prob6
//import java.util.Scanner;
//public class main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.println("enter weigh: ");
//        double weight = sc.nextDouble();
//        double cost;
//        if (weight <= 2) {
//            cost = 5.00;
//        }
//        else if (weight <= 10) {
//            cost = 10.00;
//        }
//        else {
//            cost = 10.00 + (weight - 10) * 2.00;
//        }
//        System.out.println("cost: "+ cost);
//    }
//}
//prob7
//import java.util.Scanner;
//public class main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        int cpin = 1234;
//        int attempt = 0;
//        while (attempt < 3) {
//            System.out.print("enter pin ");
//            int pin = sc.nextInt();
//            if (pin == cpin) {
//                System.out.println("access granted");
//                return;
//            } else {
//                attempt++;
//                if (attempt < 3) {
//                    System.out.println("try again");
//                } else {
//                    System.out.println(" account locked");
//                }
//            }
//        }
//    }
//}
//prob8
//public class main {
//    public static void main(String[] args) {
//        int population = 100000;
//        int year = 0;
//        while (population < 200000) {
//            year++;
//            population = population + (int)(population* 0.05);
//            System.out.println("year " + year + population);
//        }
//            System.out.println("it will take " + year + " years to double.");
//    }
//}
//prob9
//public class main {
//    public static void main(String[] args) {
//        for (int i = 1; i <= 50; i++) {
//            if (i % 3 == 0 && i % 5 == 0) {
//                System.out.println("FizzBuzz");
//            }
//            else if (i % 3 == 0) {
//                System.out.println("Fizz");
//            }
//            else if (i % 5 == 0) {
//                System.out.println("Buzz");
//            }
//            else {
//                System.out.println(i);
//            }
//        }
//    }
//}
//prob10
//import java.util.Scanner;
//public class main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        double balance = 1000.0;
//        double interest = 0.05;
//        System.out.print("enter year: ");
//        int years = sc.nextInt();
//        for (int i = 1; i <= years; i++) {
//            balance = balance + (balance * interest);
//            System.out.println("Year "+ i+ " "+ balance);
//        }
//    }
//}


