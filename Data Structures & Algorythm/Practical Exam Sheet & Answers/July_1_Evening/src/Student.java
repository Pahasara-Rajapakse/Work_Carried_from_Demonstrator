public class Student {
    String Student_ID;
    String Student_Name;
    String Course_Category;
    int Assignment_Marks;
    int Exam_Marks;
    int Attendance;

    double Performance_Score;
    String Performance_Category;
    double Reward_Points;

    public Student(String student_ID, String student_Name, String course_Category, int assignment_Marks, int exam_Marks, int attendance) {
        Student_ID = student_ID;
        Student_Name = student_Name;
        Course_Category = course_Category;
        Assignment_Marks = assignment_Marks;
        Exam_Marks = exam_Marks;
        Attendance = attendance;
    }
}
