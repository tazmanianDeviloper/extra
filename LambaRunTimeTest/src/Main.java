import java.util.*;

public class Main {
    public static void main(String[] args) {

        // Asking for user's input.
        System.out.println("How many entries do you want?");
        Scanner sc=new Scanner(System.in);
        Integer numberOfEntries=sc.nextInt();

        /// ////////////////////////////////////////////////////////////////////////////////////////////////
        // Regular functions:
        // Recording time before running regular functions.
        long normalStartTime = System.nanoTime();

        // Doing a variety of different tasks with regular functions.
        NormalFunction normalFunction=new NormalFunction();
        normalFunction.fillMap(numberOfEntries);
        normalFunction.printMap(normalFunction.testMap);
        normalFunction.findDuplicates();

        // Recording the time after last regular function.
        long normalElapsedTime = System.nanoTime() - normalStartTime;

        /// ////////////////////////////////////////////////////////////////////////////////////////////////
        // Lambda functions:
        // Recording time before running Lambda functions.
        long lambdaStartTime = System.nanoTime();

        // Doing a variety of different tasks with Lambda functions.
        LambdaFunction lambdaFunction=new LambdaFunction();
        lambdaFunction.fillMap(numberOfEntries);
        lambdaFunction.printMap(lambdaFunction.testMap);
        lambdaFunction.findDuplicates();

        // Recording the time after last Lambda function.
        long lambdaElapsedTime = System.nanoTime() - lambdaStartTime;

        /// ////////////////////////////////////////////////////////////////////////////////////////////////

        // subtracting the last recorded time from the first, to measure elapsed time.
        System.out.println("Total execution time using regular functions (in milliseconds): "
                + normalElapsedTime/1000000);

        System.out.println("\n");

        // subtracting the last recorded time (for Lambda) from the first (for lambda), to measure elapsed time.
        System.out.println("Total execution time using Lambda functions (in milliseconds): "
                + lambdaElapsedTime/1000000);

    }
}