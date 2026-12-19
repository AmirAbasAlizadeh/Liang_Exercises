import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Rectangle rectangle1 = new Rectangle();
        rectangle1.description();
        Rectangle rectangle2 = new Rectangle(4, 40);
        Rectangle rectangle3 = new Rectangle(3.5, 35.9);
        rectangle2.description();
        rectangle3.description();

        Stock stock1 = new Stock("ORCL", "Oracle Corporation");
        stock1.setPreviousClosingPrice(34.5);
        stock1.setCurrentPrice(34.35);
        stock1.getChangePercent();

//        Date class exercise
        Date date1 = new Date(10000);
        System.out.println(date1.toString());
        date1 = new Date(100000);
        System.out.println(date1.toString());
        date1 = new Date(1000000);
        System.out.println(date1.toString());
        date1 = new Date(10000000);
        System.out.println(date1);
        date1 = new Date(100000000);
        System.out.println(date1);

//        Random class exercise
        Random shuffled = new Random(1000);
        for (int i = 1; i <= 50; i++){
            System.out.print(shuffled.nextInt(101) + " ");
        }

//        Gregorian calendar exercise
        GregorianCalendar gregCalendar = new GregorianCalendar();
        System.out.println("\n" + gregCalendar.get(GregorianCalendar.YEAR));
        System.out.println(gregCalendar.get(GregorianCalendar.MONTH));
        System.out.println(gregCalendar.get(GregorianCalendar.DAY_OF_MONTH));

        gregCalendar.setTimeInMillis(1234567898765L);
        System.out.println(gregCalendar.get(GregorianCalendar.YEAR));
        System.out.println(gregCalendar.get(GregorianCalendar.MONTH));
        System.out.println(gregCalendar.get(GregorianCalendar.DAY_OF_MONTH));

//        Stopwatch exercise
        StopWatch stopWatch = new StopWatch();
        int[] test = new int[100000];
        System.out.println(test.length);
        Random random = new Random();
        for (int i = 0; i < test.length; i++){
            test[i] = random.nextInt(100001);
        }
//        stopWatch.start();
//        for (int i = 0; i < test.length; i++) {
//            int minIndex = i;
//            for (int j = i + 1; j < test.length; j++) {
//                if (test[minIndex] > test[j]) {
//                    minIndex = j;
//                }
//            }
//            int temp = test[i];
//            test[i] = test[minIndex];
//            test[minIndex] = temp;
//        }
//        stopWatch.stop();
//        stopWatch.getElapsedTime();

//        Account class exercise
        Account account = new Account(1122, 20000);
        account.setAnnualInterestRate(4.5);
        account.withdraw(2500);
        account.deposit(3000);
        System.out.println(account.getBalance());
        System.out.println(account.getMonthlyInterestRate());
        System.out.println(account.getMonthlyInterest());
        System.out.println(account.getDateCreated());

//        Fan class exercise
        Fan fan1 = new Fan();
        fan1.setOn(true);
        fan1.setColor("Yellow");
        fan1.setSpeed(3);
        fan1.setRadius(10);
        Fan fan2 = new Fan();
        fan2.setSpeed(2);
        System.out.println(fan1.toString());
        System.out.println(fan2.toString());

//        Regular polygon class exercise
        RegularPolygon polygon1 = new RegularPolygon();
        RegularPolygon polygon2 = new RegularPolygon(6,4);
        RegularPolygon polygon3 = new RegularPolygon(10,6,5.6,7.8);
        System.out.println(polygon1.getArea());
        System.out.println(polygon1.getPerimeter());
        System.out.println(polygon2.getArea());
        System.out.println(polygon2.getPerimeter());
        System.out.println(polygon3.getArea());
        System.out.println(polygon3.getPerimeter());

//      Linear equation exercise <-------------------------------------------------------------->
        Scanner input = new Scanner(System.in);
//        System.out.println("Enter a value: ");
//        double a = input.nextDouble();
//        System.out.println("Enter b value: ");
//        double b = input.nextDouble();
//        System.out.println("Enter c value: ");
//        double c = input.nextDouble();
//        System.out.println("Enter d value: ");
//        double d = input.nextDouble();
//        System.out.println("Enter e value: ");
//        double e = input.nextDouble();
//        System.out.println("Enter f value: ");
//        double f = input.nextDouble();

//        LinearEquation equation1 = new LinearEquation(a,b,c,d,e,f);
//        System.out.println(equation1.isSolvable());
//        System.out.println(equation1.getX());
//        System.out.println(equation1.getY());


//        Exercise intersecting point <------------------------------------------------------>
//        System.out.println("Enter X1 point: ");
//        double x1 = input.nextDouble();
//        System.out.println("Enter Y1 point: ");
//        double y1 = input.nextDouble();
//        System.out.println("Enter X2 point: ");
//        double x2 = input.nextDouble();
//        System.out.println("Enter Y2 point: ");
//        double y2 = input.nextDouble();
//        System.out.println("Enter X3 point: ");
//        double x3 = input.nextDouble();
//        System.out.println("Enter Y3 point: ");
//        double y3 = input.nextDouble();
//        System.out.println("Enter X4 point: ");
//        double x4 = input.nextDouble();
//        System.out.println("Enter Y4 point: ");
//        double y4 = input.nextDouble();
//        double a2 = y1 - y2;
//        double b2 = x1 - x2;
//        double e2 = (a2 * x1) - (b2 * y1);
//        double c2 = y3 - y4;
//        double d2 = x3 - x4;
//        double f2 = (c2 * x3) - (d2 * y3);
//        LinearEquation intersectingLines = new LinearEquation(a2, b2, c2, d2, e2, f2);
//        System.out.println(intersectingLines.isSolvable());
//        System.out.println(intersectingLines.getX());
//        System.out.println(intersectingLines.getY());

        System.out.println("Enter a value: ");
        double a = input.nextDouble();
        System.out.println("Enter b value: ");
        double b = input.nextDouble();
        System.out.println("Enter c value: ");
        double c = input.nextDouble();
        QuadraticEquations qeTest = new QuadraticEquations(a,b,c);
        System.out.println(qeTest.getDiscriminant());
        if (qeTest.getDiscriminant() > 0){
            System.out.println("Has two roots: " + qeTest.root1() + "/ " + qeTest.root2());
        } else if (qeTest.getDiscriminant() == 0){
            System.out.println("Has one root: " + qeTest.root1());
        } else {
            System.out.println("Equation has no actual root!");
        }
    }
}
