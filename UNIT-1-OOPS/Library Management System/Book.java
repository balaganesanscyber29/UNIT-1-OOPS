class book{
    int id;
    String name;
    String author;
    String publisher;
    double price;
    String availability;
    book(int a,String b,String c,String d,double e,String f){
        this.id=a;
        this.name=b;
        this.author=c;
        this.publisher=d;
        this.price=e;
        this.availability=f;
    }
    void display(){
        System.out.println("Book ID: "+id);
        System.out.println("Book Name: "+name);
        System.out.println("Author: "+author);
        System.out.println("Publisher: "+publisher);
        System.out.println("Price: "+price);
        System.out.println("Availability: "+availability);
        System.out.println("-------------------------------------");
    }
}