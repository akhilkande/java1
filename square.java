import java.util.Random;

// Class to calculate and print the square of a number
class Square implements Runnable {
    int n;

    Square(int n) {
        this.n = n;
    }

    public void run() {
        System.out.println("Square of " + n + " is: " + (n * n));
        try {
            Thread.sleep(1000); // Pause for demonstration
        } catch (InterruptedException e) {
            System.out.println("Square thread interrupted.");
        }
    }
}

// Class to calculate and print the cube of a number
class Cube implements Runnable {
    int n;

    Cube(int n) {
        this.n = n;
    }

    public void run() {
        System.out.println("Cube of " + n + " is: " + (n * n * n));
        try {
            Thread.sleep(1000); // Pause for demonstration
        } catch (InterruptedException e) {
            System.out.println("Cube thread interrupted.");
        }
    }
}

// Main class
public class MultiThreadApp {
    public static void main(String[] args) {
        Random random = new Random();

        // Run a fixed number of iterations to demonstrate the threads (to avoid infinite loop)
        for (int i = 0; i < 10; i++) {
            int n = random.nextInt(50) + 1; // Generate random number between 1 and 50
            System.out.println("Generated number is: " + n);

            // Create threads for square and cube calculations
            Thread t1 = new Thread(new Square(n));
            Thread t2 = new Thread(new Cube(n));

            // Start the threads
            t1.start();
            t2.start();

            // Optionally wait for threads to complete before starting new ones
            try {
                t1.join();
                t2.join();
            } catch (InterruptedException e) {
                System.out.println("Main thread interrupted.");
            }
        }
    }
}
