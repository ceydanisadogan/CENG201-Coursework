public class Main {

    public static void main(String[] args) {
        StudentQueue waitingQueue = new StudentQueue();
        StudentDoublyList studentList = new StudentDoublyList();

        // TODO 1: Create five Student objects.
        Student ali = new Student(24444001, "Ali", 0);
        Student ayse = new Student(24444002, "Ayse", 0);
        Student mehmet = new Student(24444003, "Mehmet", 0);
        Student zeynep = new Student(24444004, "Zeynep", 0);
        Student can = new Student(24444005, "Can", 0);

        // TODO 2: Insert all students into studentList.
        studentList.insertEnd(ali);
        studentList.insertEnd(ayse);
        studentList.insertEnd(mehmet);
        studentList.insertEnd(zeynep);
        studentList.insertEnd(can);

        // TODO 3: Enqueue all students into waitingQueue.
        waitingQueue.enqueue(ali);
        waitingQueue.enqueue(ayse);
        waitingQueue.enqueue(mehmet);
        waitingQueue.enqueue(zeynep);
        waitingQueue.enqueue(can);

        // TODO 4: Display the initial waiting queue.
        waitingQueue.display();

        // TODO 5: Grade the first three students.
        System.out.println("\n--- Grading Assignments ---");

        Student gradedStudent = waitingQueue.dequeue();
        if (gradedStudent != null) {
            studentList.updateGrade(gradedStudent.studentId, 80);
            System.out.println(gradedStudent.name + " graded: 80");
        }

        gradedStudent = waitingQueue.dequeue();
        if (gradedStudent != null) {
            studentList.updateGrade(gradedStudent.studentId, 95);
            System.out.println(gradedStudent.name + " graded: 95");
        }

        gradedStudent = waitingQueue.dequeue();
        if (gradedStudent != null) {
            studentList.updateGrade(gradedStudent.studentId, 65);
            System.out.println(gradedStudent.name + " graded: 65");
        }

        // TODO 6: Display the remaining waiting queue.
        waitingQueue.display();

        // TODO 7: Search for student ID 24444004.
        System.out.println("\n--- Search Student ---");
        Student foundStudent = studentList.search(24444004);

        if (foundStudent != null) {
            System.out.println("Student found: " + foundStudent);
        } else {
            System.out.println("Student not found.");
        }

        // TODO 8: Delete student ID 24444005.
        System.out.println("\n--- Delete Student ---");
        if (studentList.delete(24444005)) {
            System.out.println("Student 24444005 deleted successfully.");
        } else {
            System.out.println("Student 24444005 was not found.");
        }

        // TODO 9: Display all student records.
        studentList.displayForward();

        // TODO 10: Apply Selection Sort and display the records.
        studentList.selectionSort();
        System.out.println("\n--- Selection Sort Result ---");
        studentList.displayForward();

        // Also demonstrate backward traversal and the second sorting method.
        studentList.displayBackward();
        studentList.insertionSort();
        System.out.println("\n--- Insertion Sort Result ---");
        studentList.displayForward();
    }
}
