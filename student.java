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
        student Safi = new student("safi Mal", 37, 3.00f);
        student Shawon = new student("Shawon Sheikh", 47, 4.00f);
        student Sadia = new student("Sadia Sheikh", 37, 3.67f);
        student Joya = new student("Joya Henna", 33, 3.67f);

        Sakib.showInfo();
        Judan.showInfo();
        Safi.showInfo();
        Shawon.showInfo();
        Sadia.showInfo();
        Joya.showInfo();
    }
}
