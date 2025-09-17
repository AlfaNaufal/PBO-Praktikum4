package id.ac.polban.model;

public class Person {
    protected int id;
    protected String nama;
    protected int umur;
    protected static int personCounter = 0;

    // Constructor
    public Person(String nama, int umur) {
        personCounter++;
        this.id = personCounter;
        this.nama = nama;
        this.umur = umur;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getNama() {
        return nama;
    }

    public int getUmur() {
        return umur;
    }

    // Setters
    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setUmur(int umur) {
        this.umur = umur;
    }

    // Static method
    public static int getTotalPerson() {
        return personCounter;
    }

    // Method yang akan di-override oleh subclass
    public String getInfo() {
        return String.format("ID: %d | Nama: %s | Umur: %d", id, nama, umur);
    }

    @Override
    public String toString() {
        return getInfo();
    }

    // Method untuk menghitung bonus (akan di-override)
    public double hitungBonus() {
        return 0.0;
    }
}