import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of patients: ");
        int n=sc.nextInt();
        sc.nextLine();
        patient p[]=new patient[n];
        for(int i=0;i<n;i++){
            System.out.println("Enter details of Patient "+(i+1));
            System.out.println("Enter Patient ID: ");
            int a=sc.nextInt();
            sc.nextLine();
            System.out.println("Enter Name: ");
            String b=sc.nextLine();
            System.out.println("Enter Age: ");
            int c=sc.nextInt();
            sc.nextLine();
            System.out.println("Enter Gender: ");
            String d=sc.nextLine();
            System.out.println("Enter Disease: ");
            String e=sc.nextLine();
            System.out.println("Enter Doctor Name: ");
            String f=sc.nextLine();
            System.out.println("-------------------------------------");
            p[i]=new patient(a,b,c,d,e,f);
        }
        System.out.println("Patient Details");
        for(int i=0;i<n;i++){
            p[i].display();
        }
        sc.close();
    }
}
