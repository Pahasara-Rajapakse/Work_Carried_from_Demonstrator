public class StudentList {
    private int maxSize;
    private Student students[];
    private int position;

    public StudentList(int size) {
        maxSize = size;
        students = new Student[maxSize];
        position = -1;
    }

    boolean IsListFull() {
        return (position == maxSize - 1);
    }

    boolean IsListEmpty() {
        return (position == -1);
    }

    int ListSize() {
        return position + 1;
    }

    // Insert Last
    void insertLast(Student data) {
        if (IsListFull()) {
            System.out.println("List Full");
        } else {
            students[++position] = data;
        }
    }

    // Replace List
    void ReplaceList (int p, int examMarks){
        if (IsListEmpty())
            System.out.println("Attempt to replace an entry of an empty list");
        else if (p < 0 || p >= ListSize())
            System.out.println("attempt to replace an entry at a position not in the list");
        else
            students[p].Exam_Marks = examMarks;
    }

    // a) Display Initial Details
    void displayStudents() {
        System.out.println("------------------------------------------------------------------------------------------------------------------");
        System.out.printf("%-12s %-22s %-18s %-18s %-12s %-12s%n",
                "Student ID", "Student Name", "Course Category", "Assignment Marks", "Exam Marks", "Attendance");
        System.out.println("------------------------------------------------------------------------------------------------------------------");

        for (int i = 0; i <= position; i++) {
            System.out.printf("%-12s %-22s %-18s %-18d %-12d %-12d%n",
                    students[i].Student_ID,
                    students[i].Student_Name,
                    students[i].Course_Category,
                    students[i].Assignment_Marks,
                    students[i].Exam_Marks,
                    students[i].Attendance);
        }
    }

    // b) Calculate Performance Score
    void calculatePerformanceScore() {
        for (int i = 0; i <= position; i++) {
            students[i].Performance_Score = (students[i].Assignment_Marks * 0.4)
                    + (students[i].Exam_Marks * 0.5)
                    + (students[i].Attendance * 0.1);
        }
    }

    // c) Assign Performance Category
    void assignPerformanceCategory() {
        for (int i = 0; i <= position; i++) {
            double score = students[i].Performance_Score;
            if (score >= 85) {
                students[i].Performance_Category = "Excellent";
            } else if (score >= 70) {
                students[i].Performance_Category = "Good";
            } else if (score >= 50) {
                students[i].Performance_Category = "Average";
            } else {
                students[i].Performance_Category = "Needs Improvement";
            }
        }
    }

    // d) Calculate Learning Reward Points
    void calculateRewardPoints() {
        for (int i = 0; i <= position; i++) {
            double multiplier = 1.0;
            if (students[i].Course_Category.equalsIgnoreCase("AI & ML")) {
                multiplier = 1.5;
            } else if (students[i].Course_Category.equalsIgnoreCase("Data Science")) {
                multiplier = 1.3;
            } else if (students[i].Course_Category.equalsIgnoreCase("Cyber Security")) {
                multiplier = 1.2;
            }
            students[i].Reward_Points = students[i].Performance_Score * multiplier;
        }
    }

    // Display Updated Details (Score, Category, Points)
    void displayUpdatedDetails() {
        System.out.println("------------------------------------------------------------------------------------------------------------------");
        System.out.printf("%-12s %-22s %-18s %-18s %-15s%n",
                "Student ID", "Student Name", "Perf. Score", "Category", "Reward Points");
        System.out.println("------------------------------------------------------------------------------------------------------------------");

        for (int i = 0; i <= position; i++) {
            System.out.printf("%-12s %-22s %-18.2f %-18s %-15.2f%n",
                    students[i].Student_ID,
                    students[i].Student_Name,
                    students[i].Performance_Score,
                    students[i].Performance_Category,
                    students[i].Reward_Points);
        }
    }

    // e) Quick Sort (Morning) by Reward Points
    void quickSort(int low, int high) {
        if (low < high) {
            int pi = partition(low, high);
            quickSort(low, pi - 1);
            quickSort(pi + 1, high);
        }
    }

    int partition(int low, int high) {
        double pivot = students[high].Reward_Points;
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (students[j].Reward_Points < pivot) {
                i++;
                Student temp = students[i];
                students[i] = students[j];
                students[j] = temp;
            }
        }
        Student temp = students[i + 1];
        students[i + 1] = students[high];
        students[high] = temp;

        return i + 1;
    }

    // e) Selection (Evening) Sort by Reward Points
    void SelectionSort() {
        for (int i = students.length-1 ; i >= 0; i--) {
            int maxIndex = getMaxIndex(i);
            Student temp = students[maxIndex];
            students[maxIndex] = students[i];
            students[i] = temp;
        }
    }

    int getMaxIndex(int maxIndex) {
        int Index = maxIndex ;
        for (int i = maxIndex; i >=0 ; i--) {
            if(students[Index].Reward_Points < students[i].Reward_Points)
                Index = i;
        }
        return  Index;
    }

    // f) Sequential Search for High Performers
    int sequentialSearch(String performance, int attendance) {
        System.out.println("\nExcellent Students with Attendance >= 90%:");
        System.out.println("------------------------------------------------------------------------------------------------------------------");

        for (int i = 0; i <= position; i++) {
            if (students[i].Performance_Category.equalsIgnoreCase("Excellent") && students[i].Attendance >= 90) {
                return i;
            }

        }
        return 0;
    }

    void displayExcellentHighAttendance(String performance, int attendance){

        int index = sequentialSearch(performance, attendance);

        if (index == -1) {
            System.out.println("No entry found with the above details ----- Performance: " + performance + "Attendance: attendance");
            return;
        }

        int i = index;

        // Move to first occurrence
        while (i >= 0 && students[i].Performance_Category.equalsIgnoreCase("Excellent") && students[i].Attendance >= 90) {
            i--;
        }

        i++; // Move back to first matching record

        // Print all matching entries. change the logic according to the question
        while (i <= position && students[i].Performance_Category.equalsIgnoreCase("Excellent") && students[i].Attendance >= 90 ) {
            // add your columns that you want to display
            System.out.printf("%-12s %-22s %-18s %-12d %-15.2f%n",
                    students[i].Student_ID,
                    students[i].Student_Name,
                    students[i].Course_Category,
                    students[i].Attendance,
                    students[i].Performance_Score);

            i++;
        }
    }


    // g) Top 20% Scholarship Winners
    void displayVIPCustomers() {
        quickSort(0, position);
        int winnersCount = (ListSize() * 20) / 100;

        System.out.println("\nPlatform Scholarship Winners (Top 20%):");
        System.out.println("------------------------------------------------------------------------------------------------------------------");
        for (int i = position; i > position - winnersCount; i--) {
            System.out.printf("%-12s %-22s %-18s %-15.2f%n",
                    students[i].Student_ID,
                    students[i].Student_Name,
                    students[i].Course_Category,
                    students[i].Reward_Points);
        }
    }

    // h) Find Highest and Lowest Performing Students
    void displayHighestAndLowest() {
        if (IsListEmpty()) return;

        Student highest = students[0];
        Student lowest = students[0];

        for (int i = 1; i <= position; i++) {
            if (students[i].Performance_Score > highest.Performance_Score) {
                highest = students[i];
            }
            if (students[i].Performance_Score < lowest.Performance_Score) {
                lowest = students[i];
            }
        }

        System.out.println("\nHighest Performing Student:");
        System.out.printf("%-12s %-22s Score: %-15.2f Category: %-15s%n",
                highest.Student_ID, highest.Student_Name, highest.Performance_Score, highest.Performance_Category);

        System.out.println("\nLowest Performing Student:");
        System.out.printf("%-12s %-22s Score: %-15.2f Category: %-15s%n",
                lowest.Student_ID, lowest.Student_Name, lowest.Performance_Score, lowest.Performance_Category);
    }

    // i) Update Student Exam Marks and Recalculate

    int sequentialSearchID(String id) {
        for (int i = 0; i <= position; i++) {
            if (students[i].Student_ID.equals(id)) {
                return i;
            }

        }
        return 0;
    }

    void updateCustomer(String id) {
        for (int i = 0; i <= position; i++) {
            if (students[i].Student_ID.equals(id)) {

                // Recalculate Score
                students[i].Performance_Score = (students[i].Assignment_Marks * 0.4)
                        + (students[i].Exam_Marks * 0.5)
                        + (students[i].Attendance * 0.1);

                // Recalculate Category
                double score = students[i].Performance_Score;
                if (score >= 85) {
                    students[i].Performance_Category = "Excellent";
                } else if (score >= 70) {
                    students[i].Performance_Category = "Good";
                } else if (score >= 50) {
                    students[i].Performance_Category = "Average";
                } else {
                    students[i].Performance_Category = "Needs Improvement";
                }

                // Recalculate Reward Points
                double multiplier = 1.0;
                if (students[i].Course_Category.equalsIgnoreCase("AI & ML")) {
                    multiplier = 1.5;
                } else if (students[i].Course_Category.equalsIgnoreCase("Data Science")) {
                    multiplier = 1.3;
                } else if (students[i].Course_Category.equalsIgnoreCase("Cyber Security")) {
                    multiplier = 1.2;
                }
                students[i].Reward_Points = students[i].Performance_Score * multiplier;

                System.out.println("\nUpdated Student Record:");
                System.out.printf("%-12s %-22s Score: %-10.2f Cat: %-15s Points: %-10.2f%n",
                        students[i].Student_ID,
                        students[i].Student_Name,
                        students[i].Performance_Score,
                        students[i].Performance_Category,
                        students[i].Reward_Points);
                return;
            }
        }
        System.out.println("Student Not Found.");
    }

    // j) Calculate Average Performance Score of each Course Category
    void calculateCategoryAverages() {
        double aiSum = 0, dsSum = 0, csSum = 0;
        int aiCount = 0, dsCount = 0, csCount = 0;

        for (int i = 0; i <= position; i++) {
            if (students[i].Course_Category.equalsIgnoreCase("AI & ML")) {
                aiSum += students[i].Performance_Score;
                aiCount++;
            } else if (students[i].Course_Category.equalsIgnoreCase("Data Science")) {
                dsSum += students[i].Performance_Score;
                dsCount++;
            } else if (students[i].Course_Category.equalsIgnoreCase("Cyber Security")) {
                csSum += students[i].Performance_Score;
                csCount++;
            }
        }

        System.out.println("\nAverage Performance Score by Course Category:");
        System.out.printf("AI & ML:        %.2f%n", (aiCount > 0 ? aiSum / aiCount : 0));
        System.out.printf("Data Science:   %.2f%n", (dsCount > 0 ? dsSum / dsCount : 0));
        System.out.printf("Cyber Security: %.2f%n", (csCount > 0 ? csSum / csCount : 0));
    }
}
