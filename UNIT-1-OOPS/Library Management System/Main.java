import java.io.*;
import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of books: ");
        int n=sc.nextInt();
        sc.nextLine();
        book b[]=new book[n];
        for(int i=0;i<n;i++){
            System.out.println("Enter details of Book "+(i+1));
            System.out.println("Enter Book ID: ");
            int a=sc.nextInt();
            sc.nextLine();
            System.out.println("Enter Book Name: ");
            String c=sc.nextLine();
            System.out.println("Enter Author: ");
            String d=sc.nextLine();
            System.out.println("Enter Publisher: ");
            String e=sc.nextLine();
            System.out.println("Enter Price: ");
            double f=sc.nextDouble();
            sc.nextLine();
            System.out.println("Enter Availability (Yes/No): ");
            String g=sc.nextLine();
            b[i]=new book(a,c,d,e,f,g);
        }
        System.out.println("Book Details");
        for(int i=0;i<n;i++){
            b[i].display();
        }
        sc.close();
    }
} 
