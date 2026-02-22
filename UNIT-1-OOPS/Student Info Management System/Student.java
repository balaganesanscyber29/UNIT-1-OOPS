class student{
    int roll;
    int year;
    String dob;
    String name;
    String degree;
    String department;
    student(int a, int b, String c, String d, String e, String f){
        this.roll=a;
        this.year=b;
        this.dob=c;
        this.name=d;
        this.degree=e;
        this.department=f;
    }
    void display(){
        System.out.println("Roll number: "+roll);
        System.out.println("Year: "+year);
        System.out.println("Date of Birth: "+dob);
        System.out.println("Student Name: "+name);
        System.out.println("Degree: "+degree);
        System.out.println("Department: "+department);
    }
}