//lab task 1
import java.util.Date;
class Person {
    String name;
    String address;
    String phone;
    String email;
    Person(String name, String address, String phone, String email) {
        this.name = name;
        this.address = address;
        this.phone = phone;
        this.email = email;
    }
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Address: " + address);
        System.out.println("Phone: " + phone);
        System.out.println("Email: " + email);
    }
}
class Student extends Person {
    String status;

    Student(String name, String address, String phone,
            String email, String status) {
        super(name, address, phone, email);
        this.status = status;
    }
    void display() {
        super.display();
        System.out.println("Status: " + status);
    }
}
class Employee extends Person {
    String office;
    double salary;
    Date dateHired;
    Employee(String name, String address, String phone,
             String email, String office, double salary, Date dateHired) {
        super(name, address, phone, email);
        this.office = office;
        this.salary = salary;
        this.dateHired = dateHired;
    }
    void display() {
        super.display();
        System.out.println("Office: " + office);
        System.out.println("Salary: " + salary);
        System.out.println("Date Hired: " + dateHired);
        }
}
class Faculty extends Employee {
    int officeHours;
    String rank;
    Faculty(String name, String address, String phone, String email,
            String office, double salary, Date dateHired,
            int officeHours, String rank) {

        super(name, address, phone, email, office, salary, dateHired);
        this.officeHours = officeHours;
        this.rank = rank;
      }
    void display() {
        super.display();
        System.out.println("Office Hours: " + officeHours);
        System.out.println("Rank: " + rank);
    }
}
class Staff extends Employee {
    String title;
    Staff(String name, String address, String phone, String email,
          String office, double salary, Date dateHired, String title) {
        super(name, address, phone, email, office, salary, dateHired);
        this.title = title;
    }
    void display() {
        super.display();
        System.out.println("Title: " + title);
    }
}
public class Main {
    public static void main(String[] args) {
        Student s = new Student("Ali", "Lahore",
                "03001234567", "ali@gmail.com", "Freshman");
        Faculty f = new Faculty("Ahmed", "Islamabad",
                "03001111111", "ahmed@gmail.com",
                "Room 10", 60000, new Date(), 5, "Professor");
        Staff st = new Staff("Usman", "Rawalpindi",
                "03002222222", "usman@gmail.com",
                "Room 20", 40000, new Date(), "Manager");
        System.out.println("STUDENT");
        s.display();
        System.out.println("\nFACULTY");
        f.display();
        System.out.println("\nSTAFF");
        st.display();
     }
 }
 //lab task 2
import java.util.Scanner;
class Publication {
    String title;
    double price;
    void setData(String title, double price) {
        this.title = title;
        this.price = price;
    }
    String getTitle() {
        return title;
    }
    double getPrice() {
        return price;
    }
    void display() {
        System.out.println("Title: " + title);
        System.out.println("Price: " + price);
    }
}
class Book extends Publication {
    int pageCount;
    void setData(String title, double price, int pageCount) {
        super.setData(title, price);
        this.pageCount = pageCount;
    }
    int getPageCount() {
        return pageCount;
    }
    void display() {
        super.display();
        System.out.println("Page Count: " + pageCount);
    }
}
class Tape extends Publication {
    double playingTime;
    void setData(String title, double price, double playingTime) {
        super.setData(title, price);
        this.playingTime = playingTime;
    }
    double getPlayingTime() {
        return playingTime;
    }
    void display() {
        super.display();
        System.out.println("Playing Time: " + playingTime + " minutes");
    }
}
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Book b = new Book();
         Tape t = new Tape();
    System.out.println("Enter Book Details:");
        System.out.print("Title: ");
          String bookTitle = sc.nextLine();
        System.out.print("Price: ");
         double bookPrice = sc.nextDouble();
        System.out.print("Page Count: ");
          int pages = sc.nextInt();
            sc.nextLine();
        b.setData(bookTitle, bookPrice, pages);
         System.out.println("\nEnter Tape Details:");
        System.out.print("Title: ");
            String tapeTitle = sc.nextLine();
        System.out.print("Price: ");
          double tapePrice = sc.nextDouble();
        System.out.print("Playing Time in minutes: ");
           double time = sc.nextDouble();
        t.setData(tapeTitle, tapePrice, time);
         System.out.println("\nBOOK DETAILS");
             b.display();
        System.out.println("\nTAPE DETAILS");
             t.display();
             sc.close();
    }
}
//lab 3
class Computer {
    int wordSize;
    int memorySize;
    int storageSize;
    Computer() {
        wordSize = 0;
        memorySize = 0;
        storageSize = 0;
    }
    Computer(int wordSize, int memorySize, int storageSize) {
        this.wordSize = wordSize;
        this.memorySize = memorySize;
        this.storageSize = storageSize;
    }
    void display() {
        System.out.println("Word Size: " + wordSize + " bits");
        System.out.println("Memory Size: " + memorySize + " MB");
        System.out.println("Storage Size: " + storageSize + " MB");
    }
}
class Laptop extends Computer {
    double length;
    double width;
    double height;
    double weight;
    Laptop() {
        super();
        length = 0;
        width = 0;
        height = 0;
        weight = 0;
    Laptop(int wordSize, int memorySize, int storageSize, double length, double width, double height, double weight) {
        super(wordSize, memorySize, storageSize);
        this.length = length;
        this.width = width;
        this.height = height;
        this.weight = weight;
    }
    void display() {
            super.display();
        System.out.println("Length: " + length);
        System.out.println("Width: " + width);
        System.out.println("Height: " + height);
        System.out.println("Weight: " + weight);
    }
}
public class Main {
    public static void main(String[] args) {
        Computer c = new Computer(32, 4096, 500);
        Laptop l = new Laptop(64, 8192, 1000, 14, 10, 1, 2.5);
        System.out.println("COMPUTER DETAILS");
            c.display();
        System.out.println("\nLAPTOP DETAILS");
           l.display();
    }
}