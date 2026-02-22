import java.io.*;
import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the number of students: ");
        int n= sc.nextInt();
        sc.nextLine();
        student s[] = new student[n];
        for(int i=0; i<n; i++){
            System.out.println("Enter the details of Student "+(i+1));
            System.out.println("Enter the Roll no: ");
            int a= sc.nextInt();
            System.out.println("Enter the Year: ");
            int b= sc.nextInt();
            sc.nextLine();
            System.out.println("Enter the DOB(DD/MM/YYYY): ");
            String c= sc.nextLine();
            System.out.println("Enter the Name: ");
            String d= sc.nextLine();
            System.out.println("Enter the degree: ");
            String e= sc.nextLine();
            System.out.println("Enter the Department: ");
            String f= sc.nextLine();
            System.out.println("----------------------------------------");
            s[i]= new student(a,b,c,d,e,f);
        }
        System.out.println("Student Details");
        for(int i=0; i<n; i++){
            s[i].display();
        }
        System.out.println("---------------------------------------");
    }
}