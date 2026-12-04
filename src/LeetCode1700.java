import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class LeetCode1700 {

    static class Solution {
        public int countStudents(int[] students, int[] sandwiches) {
            int n = students.length;
            Queue<Integer> queue = new LinkedList<>();

            int count0 = 0;
            int count1 = 0;

            for (int student : students) {
                queue.add(student);

                if (student == 0) {
                    count0++;
                } else {
                    count1++;
                }
            }

            for (int sandwich : sandwiches) {
                if (sandwich == 0 && count0 == 0) {
                    break;
                }

                if (sandwich == 1 && count1 == 0) {
                    break;
                }

                int student = queue.remove();

                while (student != sandwich) {
                    queue.add(student);
                    student = queue.remove();
                }

                if (student == 0) {
                    count0--;
                } else {
                    count1--;
                }
            }

            return queue.size();
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = scanner.nextInt();

        int[] students = new int[n];
        int[] sandwiches = new int[n];

        System.out.println("Enter students preference values, 0 or 1:");
        for (int i = 0; i < n; i++) {
            students[i] = scanner.nextInt();
        }

        System.out.println("Enter sandwiches values, 0 or 1:");
        for (int i = 0; i < n; i++) {
            sandwiches[i] = scanner.nextInt();
        }

        Solution solution = new Solution();
        int result = solution.countStudents(students, sandwiches);

        System.out.println("Number of students unable to eat: " + result);

        scanner.close();
    }
}
