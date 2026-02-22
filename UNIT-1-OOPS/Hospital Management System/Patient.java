class patient{
    int id;
    String name;
    int age;
    String gender;
    String disease;
    String doctor;
    patient(int a,String b,int c,String d,String e,String f){
        this.id=a;
        this.name=b;
        this.age=c;
        this.gender=d;
        this.disease=e;
        this.doctor=f;
    }
    void display(){
        System.out.println("Patient ID: "+id);
        System.out.println("Name: "+name);
        System.out.println("Age: "+age);
        System.out.println("Gender: "+gender);
        System.out.println("Disease: "+disease);
        System.out.println("Doctor: "+doctor);
        System.out.println("-------------------------------------");
    }
}