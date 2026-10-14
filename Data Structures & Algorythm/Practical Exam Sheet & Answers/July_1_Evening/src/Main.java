public class Main {
    public static void main(String[] args) {

        StudentList list = new StudentList(10);

        list.insertLast(new Student("ST001", "Kavindi Silva", "Data Science", 85, 90, 92));
        list.insertLast(new Student("ST002", "Ruwan Fernando", "Cyber Security", 70, 65, 80));
        list.insertLast(new Student("ST003", "Thilina Jayasuriya", "AI & ML", 95, 92, 96));
        list.insertLast(new Student("ST004", "Nadeesha Herath", "Data Science", 60, 72, 75));
        list.insertLast(new Student("ST005", "Dinesh Kumara", "AI & ML", 88, 85, 90));
        list.insertLast(new Student("ST006", "Kalani Perera", "Cyber Security", 78, 80, 85));
        list.insertLast(new Student("ST007", "Shehan Madushanka", "Data Science", 82, 75, 88));
        list.insertLast(new Student("ST008", "Hashini Weerasinghe", "AI & ML", 96, 98, 98));
        list.insertLast(new Student("ST009", "Pasan Dassanayake", "Cyber Security", 68, 70, 78));
        list.insertLast(new Student("ST010", "Ayesha Gunasekara", "Data Science", 90, 88, 94));

        // a) Display items
        System.out.println("Initial Student Records:");
        list.displayStudents();

        // b) Calculate Final Performance Score
        list.calculatePerformanceScore();

        // c) Assign Performance Category
        list.assignPerformanceCategory();

        // d) Calculate Learning Reward Points
        list.calculateRewardPoints();
        System.out.println("\nCalculated Scores, Categories, and Reward Points:");
        list.displayUpdatedDetails();

        // e) Sort student records according to Reward Points using Quick Sort
        list.quickSort(0, list.ListSize() - 1);
        System.out.println("\nAfter Quick Sort (by Reward Points):");
        list.displayUpdatedDetails();

        // f) Display details of Excellent Category & Attendance >= 90%
        list.displayExcellentHighAttendance("Excellent", 90);

        // g) Top 20% Scholarship Winners
        list.displayVIPCustomers();

        // h) Find highest and lowest performing students
        list.displayHighestAndLowest();

        // i) Update exam mark of ST004 to 85 and recalculate
        int id = list.sequentialSearchID("ST004");
        list.ReplaceList(id, 85);
        list.updateCustomer("ST004");

        // j) Calculate average Performance Score of each Course Category
        list.calculateCategoryAverages();
    }
}
