public class Main {
    public static void main(String[] args) {
        // Data types and variables
        String name = "Njau";
        int age = 18;
        double gpa = 3.5;
        boolean isStudent = true;

        // Operators
        int sum = age + 2;
        boolean adult = age >= 18 && isStudent;

        // Control structure
        if (adult) {
            System.out.println("Hello, " + name + "! Java project is running.");
        } else {
            System.out.println("Hello, " + name + "!");
        }

        // Loop
        for (int i = 1; i <= 3; i++) {
            System.out.println("Loop iteration " + i);
        }

        // Array
        int[] numbers = {1, 2, 3, 4, 5};
        int total = 0;
        for (int n : numbers) {
            total += n;
        }
        System.out.println("Sum of array: " + total + ", sum var: " + sum + ", GPA: " + gpa);
    }
}
