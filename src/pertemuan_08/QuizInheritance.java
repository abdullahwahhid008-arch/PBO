public class QuizInheritance {
    public static void main(String[] args) {
        Employee employee = new Lecturer("Andi", 9000000);
        employee.tampilkanData();

        Fruits fruit = new Apple("Apel", "Merah");
        fruit.tampilkanBuah();

        Person person = new Student("Budi", 20, "2024001");
        person.tampilkanData();
    }
}

class Employee {
    protected String name;
    protected int salary;

    public Employee(String name, int salary) {
        this.name = name;
        this.salary = salary;
    }

    public void tampilkanData() {
        System.out.println("Nama  : " + name);
        System.out.println("Gaji  : Rp" + salary);
    }
}

class Lecturer extends Employee {
    public Lecturer(String name, int salary) {
        super(name, salary);
    }

    @Override
    public void tampilkanData() {
        System.out.println("\nData Dosen");
        super.tampilkanData();
    }
}

class Staff extends Employee {
    public Staff(String name, int salary) {
        super(name, salary);
    }

    @Override
    public void tampilkanData() {
        System.out.println("\nData Staff");
        super.tampilkanData();
    }
}

class Fruits {
    protected String name;

    public Fruits(String name) {
        this.name = name;
    }

    public void tampilkanBuah() {
        System.out.println("\nNama buah: " + name);
    }
}

class Apple extends Fruits {
    private String color;

    public Apple(String name, String color) {
        super(name);
        this.color = color;
    }

    @Override
    public void tampilkanBuah() {
        System.out.println("\nData Buah");
        super.tampilkanBuah();
        System.out.println("Warna    : " + color);
    }
}

class Mango extends Fruits {
    private String type;

    public Mango(String name, String type) {
        super(name);
        this.type = type;
    }

    @Override
    public void tampilkanBuah() {
        System.out.println("\nData Buah");
        super.tampilkanBuah();
        System.out.println("Jenis    : " + type);
    }
}

class Person {
    protected String name;
    protected int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void tampilkanData() {
        System.out.println("\nData Orang");
        System.out.println("Nama : " + name);
        System.out.println("Umur : " + age);
    }
}

class Student extends Person {
    private String studentNumber;

    public Student(String name, int age, String studentNumber) {
        super(name, age);
        this.studentNumber = studentNumber;
    }

    @Override
    public void tampilkanData() {
        super.tampilkanData();
        System.out.println("NIM  : " + studentNumber);
    }
}
