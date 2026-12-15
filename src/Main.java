import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static Scanner input = new Scanner(System.in);
    static int currStudentNumber = 0;
    static int studentNumbers;
    static String [] studentNames;
    static String [] subjectNames = new String[]{"hindi","english","science","math","social science"};
    static int [][] marks;
    public static void main(String[] args) {
            System.out.println("Welcome to the Student Management System");
            System.out.println("Please enter the number of the students:");
            studentNumbers = input.nextInt();
            while(studentNumbers < 1) {
                System.out.println("Please enter a valid student number");
                System.out.println("Please reenter the number of the students:");
                studentNumbers = input.nextInt();
            }
            studentNames = new String[studentNumbers];
            marks = new int[studentNumbers][subjectNames.length];
            for(int i = 0; i < studentNumbers; i++)
                for(int j = 0; j < subjectNames.length; j++)
                    marks[i][j] = -1;

            while(true){
                if(currStudentNumber == 0 ){
                    System.out.println("There is currently zero students.");
                    addStudent();
                }
                System.out.println("Please choose an option:");
                System.out.print("1. Add Student");
                if(currStudentNumber == studentNumbers){
                    System.out.print(" (Not Available Reached the maximum Numbers)");
                }
                System.out.println();
                System.out.println("2. Update Student Marks");
                System.out.println("3. Get Student Details");
                System.out.println("4. Get Student Marks");
                System.out.println("5. Get Subject List");
                System.out.println("6. Get Topper");
                System.out.println("7. Get Current Student Count");
                System.out.println("8. Exit");
                int choice = input.nextInt();
                if(choice == 8){
                    System.out.println("Exiting........");
                    break;
                }
                if(currStudentNumber == studentNumbers && choice == 1){
                    System.out.println("Not Available Reached the maximum Numbers");
                    continue;
                }
                switch(choice){
                    case 1:
                        addStudent();
                        break;
                    case 2:
                        updateStudentMarks();
                        break;
                    case 3:
                        getStudentDetails();
                        break;
                    case 4:
                        getStudentMarks();
                        break;
                    case 5:
                        getSubjectList();
                        break;
                    case 6:
                        getTopper();
                        break;
                    case 7:
                        System.out.println(getCurrentStudentCount());
                        break;
                    default:
                        System.out.println("Invalid choice.");
                }
            }
//        }


    }

    private static int getCurrentStudentCount() {
        return currStudentNumber;
    }

    private static void getTopper() {
        int max = -1;
        int topper = -1;
        for(int i = 0; i < currStudentNumber; i++){
            int sum =0;
            for(int j = 0; j < subjectNames.length; j++){
                if(marks[i][j] != -1){
                    sum += marks[i][j];
                }
            }
            if(sum > max){
                max = sum;
                topper =i;
            }
        }
        if(max == -1){
            System.out.println("No top student found.");
        }
        else{
            System.out.println("Top student found: " + studentNames[topper]);
        }
    }

    private static void getSubjectList() {
        System.out.println("Subject list:");
        for(int i = 0; i < subjectNames.length; i++){
            System.out.println((i+1) + ". " + subjectNames[i]);
        }
    }

    private static void getStudentMarks() {
        int buffer = 0;

        while (true) {

            System.out.println("Please enter the Id of the student:");

            if (buffer == -1) {
                System.out.println("Exiting.......");
                break;
            }
            int studentId = input.nextInt();
            if (studentId > currStudentNumber && studentId != -1) {
                System.out.println("Please enter a valid student ID or press -1 to exit");
                buffer= input.nextInt();
                continue;
            }
            System.out.println("Please enter the subjectId for which you want to update marks: ");
            int subjectId = input.nextInt();
            if (subjectId > subjectNames.length) {
                System.out.println("Please enter a valid subject ID or press -1 to exit");
                buffer= input.nextInt();
                continue;
            }

            if (marks[studentId - 1][subjectId - 1] == -1) {
                System.out.println("Student Marks is not updated for this subject");
            }
            System.out.println("Student Marks In " + subjectNames[subjectId-1] + " " + marks[studentId - 1][subjectId - 1]);
            break;
        }
    }

    private static void getStudentMarks(int studentId){
        for(int i = 0; i < subjectNames.length; i++){
            if(marks[studentId-1][i] != -1){
                System.out.println("Student " + studentNames[studentId-1] + "'s Marks in " + subjectNames[i] + ": " + marks[studentId-1][i]);
            }
        }
    }

    private static void getStudentDetails() {
        System.out.println("Enter the student Id ");
        int studentId = input.nextInt();
        if(studentId < 1 || studentId > studentNumbers){
            System.out.println("Invalid Student ID");
            return;
        }
        System.out.println("Current Student Name: " + studentNames[studentId-1]);
        getStudentMarks(studentId);
    }

    private static void addStudent() {
        if(currStudentNumber == studentNumbers){
            System.out.println("We have reached the maximum number of the student you can add: ");
            System.out.println("Please Choose another option:");
            return ;
        }
        if(currStudentNumber == 0) {
            System.out.println("You have to add atleast one student. Thanks!");
        }
        System.out.println("Please enter the name of the student you want to add:");
        String studentName = input.next();
        studentNames[currStudentNumber]= studentName;

        currStudentNumber++;
        System.out.println("Student: " + studentName + " has been successfully added.");
    }

    private static void updateStudentMarks() {
        int buffer = 0;

        while (true) {

        System.out.println("Please enter the Id of the student you want to update:");

        if (buffer == -1) {
            System.out.println("Exiting.......");
            break;
        }
       int studentId = input.nextInt();
        if (studentId > currStudentNumber && studentId != -1) {
            System.out.println("Please enter a valid student ID or press -1 to exit");
            buffer= input.nextInt();
            continue;
        }
        System.out.println("Please enter the subjectId for which you want to update marks: ");
        int subjectId = input.nextInt();
        if (subjectId > subjectNames.length) {
            System.out.println("Please enter a valid subject ID or press -1 to exit");
            buffer= input.nextInt();
            continue;
        }
        System.out.println("Please enter the Marks of the student you want to update:");
        int mark = input.nextInt();
        if (mark < 0) {
            System.out.println("Please enter a valid Marks of the student you want to update or  press -1 to exit");
            continue;
        }
        if (marks[studentId - 1][subjectId - 1] != -1) {
            System.out.println("Updating marks from " + marks[studentId - 1][subjectId - 1] + " to " + mark);
        }
        marks[studentId - 1][subjectId - 1] = mark;
        System.out.println("Student Marks: " + marks[studentId - 1][subjectId - 1] + " has been successfully updated.");
        break;
      }
    }


}

/*  heelo */