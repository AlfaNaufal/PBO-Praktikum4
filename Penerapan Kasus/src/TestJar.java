import id.ac.polban.model.Person;
import id.ac.polban.model.Karyawan;
import id.ac.polban.model.Manager;
import id.ac.polban.model.Departement;

public class TestJar {
    public static void main(String[] args) {
        System.out.println("=== TEST PROGRAM INHERITANCE ===");
        System.out.println();

        // Test 1: Membuat objek dengan inheritance
        System.out.println("1. Testing Object Creation:");
        
        Person person = new Person("John Doe", 30);
        Karyawan karyawan = new Karyawan("Jane Smith", 28, "Developer", 8000000);
        Manager manager = new Manager("Bob Johnson", 35, "Team Lead", 12000000, 3000000);
        
        System.out.println("Person: " + person.getInfo());
        System.out.println("Karyawan: " + karyawan.getInfo());
        System.out.println("Manager: " + manager.getInfo());
        System.out.println();

        // Test 2: Testing Method Override
        System.out.println("2. Testing Method Override (hitungBonus):");
        System.out.printf("Person Bonus: Rp %.2f\n", person.hitungBonus());
        System.out.printf("Karyawan Bonus: Rp %.2f\n", karyawan.hitungBonus());
        System.out.printf("Manager Bonus: Rp %.2f\n", manager.hitungBonus());
        System.out.println();

        // Test 3: Testing Polymorphism
        System.out.println("3. Testing Polymorphism:");
        Person[] people = {person, karyawan, manager};
        
        for (Person p : people) {
            System.out.println("Class: " + p.getClass().getSimpleName());
            System.out.println("Info: " + p.getInfo());
            System.out.printf("Bonus: Rp %.2f\n", p.hitungBonus());
            System.out.println("---");
        }

        // Test 4: Testing instanceof dan Casting
        System.out.println("4. Testing instanceof dan Casting:");
        
        for (Person p : people) {
            System.out.print(p.getNama() + " adalah: ");
            
            if (p instanceof Manager) {
                System.out.print("Manager ");
                Manager m = (Manager) p;
                System.out.printf("(Total Pendapatan: Rp %,d)", m.getTotalPendapatan());
            } else if (p instanceof Karyawan) {
                System.out.print("Karyawan ");
                Karyawan k = (Karyawan) p;
                System.out.printf("(Gaji: Rp %,d)", k.getGaji());
            } else {
                System.out.print("Person");
            }
            System.out.println();
        }
        System.out.println();

        // Test 5: Testing Department dengan Manager
        System.out.println("5. Testing Department dengan Manager:");
        
        Departement dept = new Departement("IT Department", manager);
        dept.tambahKaryawan(karyawan);
        
        Karyawan karyawan2 = new Karyawan("Alice Brown", 26, "Junior Dev", 6000000);
        dept.tambahKaryawan(karyawan2);
        
        System.out.println("Department Info: " + dept.getInfoDepartemen());
        System.out.printf("Total Gaji Department: Rp %,d\n", dept.getTotalGaji());
        System.out.printf("Total Bonus Department: Rp %.2f\n", dept.getTotalBonus());
        System.out.println("Manager Jumlah Bawahan: " + manager.getJumlahBawahan());
        System.out.println();

        // Test 6: Testing Static Methods
        System.out.println("6. Testing Static Methods:");
        System.out.println("Total Person: " + Person.getTotalPerson());
        System.out.println("Total Karyawan: " + Karyawan.getTotalKaryawan());
        System.out.println("Total Manager: " + Manager.getTotalManager());
        System.out.println("Total Departemen: " + Departement.getTotalDepartemen());
        System.out.println();

        // Test 7: Testing Method Overloading di Constructor
        System.out.println("7. Testing Constructor Overloading:");
        
        Departement dept2 = new Departement("HR Department");
        Manager manager2 = new Manager("Carol Wilson", 40, "HR Manager", 15000000, 4000000, dept2);
        
        System.out.println("Manager2 Department: " + 
            (manager2.getDepartement() != null ? manager2.getDepartement().getDeptName() : "None"));
        System.out.println();

        System.out.println("=== TEST SELESAI ===");
    }
}