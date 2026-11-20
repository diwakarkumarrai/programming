
import java.util.Scanner;

public class Q1MonthlySalesAnalysis {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] months = {
                "Jan", "Feb", "Mar", "Apr", "May", "Jun",
                "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"
        };

        int[] sales = new int[12];

        System.out.println("Enter sales for 12 months:");

        // 1. Input validation
        for (int i = 0; i < 12; i++) {
            while (true) {
                int value = sc.nextInt();

                if (value >= 0) {
                    sales[i] = value;
                    break;
                } else {
                    System.out.println("Invalid negative value. Enter again:");
                }
            }
        }

        // 2. Total, average, highest and lowest
        int total = 0;
        int highest = sales[0];
        int lowest = sales[0];

        for (int i = 0; i < 12; i++) {
            total += sales[i];

            if (sales[i] > highest)
                highest = sales[i];

            if (sales[i] < lowest)
                lowest = sales[i];
        }

        double average = total / 12.0;

        System.out.println("Total = " + total);
        System.out.printf("Average = %.2f%n", average);

        System.out.print("Highest: ");
        for (int i = 0; i < 12; i++) {
            if (sales[i] == highest)
                System.out.print(months[i] + " (" + highest + ") ");
        }

        System.out.print("\nLowest: ");
        for (int i = 0; i < 12; i++) {
            if (sales[i] == lowest)
                System.out.print(months[i] + " (" + lowest + ") ");
        }

        // 3. Second-highest sales in a single traversal
        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for (int i = 0; i < 12; i++) {
            if (sales[i] > first) {
                second = first;
                first = sales[i];
            } else if (sales[i] > second && sales[i] < first) {
                second = sales[i];
            }
        }

        if (second == Integer.MIN_VALUE)
            System.out.println("\nSecond highest: Not available");
        else
            System.out.println("\nSecond highest = " + second);

        // 4. Months having sales above average
        System.out.print("Above average: ");

        for (int i = 0; i < 12; i++) {
            if (sales[i] > average)
                System.out.print(months[i] + " ");
        }

        // 5. Longest increasing consecutive streak
        int currentStart = 0;
        int bestStart = 0;
        int currentLength = 1;
        int bestLength = 1;

        for (int i = 1; i < 12; i++) {

            if (sales[i] > sales[i - 1]) {
                currentLength++;
            } else {
                currentStart = i;
                currentLength = 1;
            }

            if (currentLength > bestLength) {
                bestLength = currentLength;
                bestStart = currentStart;
            }
        }

        System.out.println("\nLongest increasing streak: "
                + months[bestStart] + " to "
                + months[bestStart + bestLength - 1]
                + " (" + bestLength + " months)");

        // 6. Horizontal bar chart
        System.out.println("\nMonthly Sales Chart:");

        for (int i = 0; i < 12; i++) {
            System.out.print(months[i] + " | ");

            for (int j = 0; j < sales[i] / 10; j++) {
                System.out.print("*");
            }

            System.out.println();
        }

        // 7. Quarterly report using switch
        int[] quarter = new int[4];

        for (int i = 0; i < 12; i++) {

            switch (i / 3) {
                case 0:
                    quarter[0] += sales[i];
                    break;

                case 1:
                    quarter[1] += sales[i];
                    break;

                case 2:
                    quarter[2] += sales[i];
                    break;

                case 3:
                    quarter[3] += sales[i];
                    break;
            }
        }

        System.out.println("\nQuarterly Report:");

        for (int i = 0; i < 4; i++) {
            System.out.println("Q" + (i + 1) + " = " + quarter[i]);
        }

        int bestQuarter = 0;

        for (int i = 1; i < 4; i++) {
            if (quarter[i] > quarter[bestQuarter])
                bestQuarter = i;
        }

        System.out.println("Best Quarter: Q"
                + (bestQuarter + 1) + " (" + quarter[bestQuarter] + ")");

        // 8. Month lookup and rank
        sc.nextLine();

        System.out.print("Enter month: ");
        String search = sc.nextLine();

        int index = -1;

        for (int i = 0; i < 12; i++) {
            if (months[i].equalsIgnoreCase(search)) {
                index = i;
                break;
            }
        }

        if (index == -1) {
            System.out.println("Invalid month");
        } else {

            int rank = 1;

            for (int i = 0; i < 12; i++) {
                if (sales[i] > sales[index])
                    rank++;
            }

            System.out.println(months[index]
                    + ": sales = " + sales[index]
                    + ", rank = " + rank);
        }

        sc.close();
    }
}
