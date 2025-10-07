import java.util.Scanner;
import java.util.Arrays;

public class MarksAnalyzer {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] marks = new int[6];

        // 1) Input marks and print them
        for (int i = 0; i < marks.length; i++) {
            System.out.print("Enter mark " + (i + 1) + ": ");
            marks[i] = sc.nextInt();
        }

        System.out.println("\nMarks entered:");
        for (int mark : marks) {
            System.out.print(mark + " ");
        }
        System.out.println();

        // 2) Categorize marks
        int fail = 0, pass = 0, twoTwo = 0, twoOne = 0, first = 0;

        for (int mark : marks) {
            if (mark < 40) {
                fail++;
            } else if (mark <= 49) {
                pass++;
            } else if (mark <= 59) {
                twoTwo++;
            } else if (mark <= 69) {
                twoOne++;
            } else {
                first++;
            }
        }

        System.out.println("\nGrade Distribution:");
        System.out.println("Fail (<40): " + fail);
        System.out.println("Pass (40–49): " + pass);
        System.out.println("2:2 (50–59): " + twoTwo);
        System.out.println("2:1 (60–69): " + twoOne);
        System.out.println("First (>=70): " + first);

        // 3) Compute average
        double average = computeAverage(marks);
        System.out.println("\nAverage mark: " + average);

        // 4) Compute maximum
        int max = findMaximum(marks);
        System.out.println("Maximum mark: " + max);

        // 5) Compute minimum
        int min = findMinimum(marks);
        System.out.println("Minimum mark: " + min);

        // 6) Sort marks
        int[] sortedMarks = sortMarks(marks);
        System.out.println("\nSorted marks (ascending order): " + Arrays.toString(sortedMarks));

        sc.close();
    }

    // Method to compute average
    public static double computeAverage(int[] marks) {
        int sum = 0;
        for (int mark : marks) {
            sum += mark;
        }
        return (double) sum / marks.length;
    }

    // Method to find maximum
    public static int findMaximum(int[] marks) {
        int max = marks[0];
        for (int mark : marks) {
            if (mark > max) {
                max = mark;
            }
        }
        return max;
    }

    // Method to find minimum
    public static int findMinimum(int[] marks) {
        int min = marks[0];
        for (int mark : marks) {
            if (mark < min) {
                min = mark;
            }
        }
        return min;
    }

    // Method to sort marks in ascending order
    public static int[] sortMarks(int[] marks) {
        int[] sorted = marks.clone(); // avoid modifying original array
        Arrays.sort(sorted);
        return sorted;
    }
}



