import java.util.ArrayList;
import java.util.Scanner;

class Student {
    String name;
    double grade;

    public Student(String name,double grade){
        this.name = name;
        this.grade = grade;

    }
}

public class StudentGradeTracker {

    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        System.out.print("Enter number of students");
        int n = sc.nextInt();
        sc.nextLine();
    
        for(int i=0; i<n; i++){
            System.out.println(" \nStudent "  +  (i+1)  + " details: ");
            System.out.print("Enter name: ");
                String name = sc.nextLine();
                System.out.print("Enter grade: ");
                double grade = sc.nextDouble();
                sc.nextLine();

                students.add(new Student(name, grade));

        }
        double total = 0;
        double highest = Double.MIN_VALUE;
        double lowest = Double.MAX_VALUE;
        String topStudent = "";
        String lowStudent = "";

        for (Student s : students){
            total += s.grade;

            if (s.grade > highest){
                highest = s.grade;
                topStudent = s.name;
            }

            if (s.grade < lowest){
                lowest = s.grade;
                lowStudent = s.name;
            }
        }

        double average = total /students.size();

        System.out.println("\n---student summery Report----");
        System.out.println("Name\tGrade");
            for (Student s : students){
                System.out.println(s.name + "\t"+ s.grade);
            }
            System.out.println("\nAverageGrade: " + average);
            System.out.println("HighestGrade: " + highest + "("+ topStudent + ")");
            System.out.println("LowestGrade: " + lowest + "(" + lowStudent + ")");


        }
    
    }
    

