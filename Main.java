public class Main {
    public static void main(String[] args) {
        int[] marks1 = { 85, 90, 78, 92, 88 };
        Student s1 = new Student("Shailendra pal", 272, marks1);

        int[] marks2 = { 60, 55, 70, 65, 58 };
        Student s2 = new Student("rahul", 102, marks2);

        s1.displayInfo();
        System.out.println("-------------------");
        s2.displayInfo();
    }
}
