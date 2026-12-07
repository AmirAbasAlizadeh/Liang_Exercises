import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Random;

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

        Fan fan1 = new Fan();
        fan1.setOn(true);
        fan1.setColor("Yellow");
        fan1.setSpeed(3);
        fan1.setRadius(10);
        Fan fan2 = new Fan();
        fan2.setSpeed(2);
        System.out.println(fan1.toString());
        System.out.println(fan2.toString());
    }
}
