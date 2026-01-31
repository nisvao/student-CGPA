public class student {

    String name;
    int id;
    float gpa;

    // Constructor
    student(String name, int id, float gpa) {
        this.name = name;
        this.id = id;
        this.gpa = gpa;
    }

    // Method to show student information
    void showInfo() {
        System.out.println("Name of student: " + name);
        System.out.println("ID of student: " + id);
        System.out.println("GPA of student: " + gpa);
        System.out.println("----------------------");
    }

    // Main method
    public static void main(String[] args) {

        student Sakib = new student("Sakib Mal", 37, 3.00f);
        student Judan = new student("Judan Sheikh", 67, 2.11f);

        Sakib.showInfo();
        Judan.showInfo();
    }
}
