import java.util.Scanner;

public class Stopwatch {

    private static long startTime;
    private static long endTime;
    private static boolean running = false;

    public static void start() {
        startTime = System.currentTimeMillis();
        running = true;
        System.out.println("Stopwatch started.");
    }

    public static void stop() {
        if (running) {
            endTime = System.currentTimeMillis();
            running = false;
            long elapsed = endTime - startTime;
            System.out.println("Elapsed time: " + (elapsed / 1000.0) + " seconds.");
        } else {
            System.out.println("Stopwatch is not running.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\nEnter command (start / stop / exit): ");
            String command = sc.nextLine();

            if (command.equalsIgnoreCase("start")) {
                start();
            } else if (command.equalsIgnoreCase("stop")) {
                stop();
            } else if (command.equalsIgnoreCase("exit")) {
                System.out.println("Exiting...");
                break;
            } else {
                System.out.println("Invalid command.");
            }
        }

        sc.close();
    }
}

// compile - javac Stopwatch.java
// Run - java Stopwatch
