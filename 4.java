import java.util.*;

public class LeakyBucket {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter bucket capacity: ");
        int capacity = sc.nextInt();

        System.out.print("Enter output rate: ");
        int rate = sc.nextInt();

        System.out.print("Enter number of packets: ");
        int n = sc.nextInt();

        int bucket = 0;

        for (int i = 1; i <= n; i++) {
            System.out.print("Enter packet size: ");
            int packet = sc.nextInt();

            if (packet <= capacity - bucket) {
                bucket += packet;
                System.out.println("Packet added.");
            } else {
                System.out.println("Overflow: " +
                    (packet - (capacity - bucket)) + " discarded.");
                bucket = capacity;
            }

            int sent = Math.min(bucket, rate);
            bucket -= sent;

            System.out.println("Transmitted: " + sent);
            System.out.println("Remaining: " + bucket);
        }

        while (bucket > 0) {
            int sent = Math.min(bucket, rate);
            bucket -= sent;
            System.out.println("Transmitted: " + sent);
            System.out.println("Remaining: " + bucket);
        }

        System.out.println("All packets processed.");
        sc.close();
    }
}
