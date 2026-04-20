public class Student {
    private String name;
    private int rollNumber;
    private int[] marks;

    // Constructor
    public Student(String name, int rollNumber, int[] marks) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks;
    }

    // Method to calculate GPA
    public double calculateGPA() {
        int sum = 0;
        for (int mark : marks) {
            sum += mark;
        }
        return (double) sum / marks.length;
    }

    // Method to get grade
    public String getGrade() {
        double gpa = calculateGPA();
        if (gpa >= 9)
            return "A+";
        else if (gpa >= 8)
            return "A";
        else if (gpa >= 7)
            return "B";
        else if (gpa >= 6)
            return "C";
        else
            return "F";
    }

    // Display student details
    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("GPA: " + calculateGPA());
        System.out.println("Grade: " + getGrade());
    }
}
