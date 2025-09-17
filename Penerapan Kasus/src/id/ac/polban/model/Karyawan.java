package id.ac.polban.model;

public class Karyawan extends Person {
    protected String jabatan;
    protected int gaji;
    protected static int karyawanCounter = 0;
    protected Departement departement;

    // Constructor dengan super
    public Karyawan(String nama, int umur, String jabatan, int gaji) {
        super(nama, umur); // Memanggil constructor parent class
        karyawanCounter++;
        this.jabatan = jabatan;
        this.gaji = gaji;
    }

    // Constructor overloading dengan departement
    public Karyawan(String nama, int umur, String jabatan, int gaji, Departement departement) {
        this(nama, umur, jabatan, gaji); // Memanggil constructor yang lain
        this.departement = departement;
    }

    // Getters
    public String getJabatan() {
        return jabatan;
    }

    public int getGaji() {
        return gaji;
    }

    public Departement getDepartement() {
        return departement;
    }

    // Setters
    public void setJabatan(String jabatan) {
        this.jabatan = jabatan;
    }

    public void setGaji(int gaji) {
        this.gaji = gaji;
    }

    public void setDepartement(Departement departement) {
        this.departement = departement;
    }

    // Static method
    public static int getTotalKaryawan() {
        return karyawanCounter;
    }

    // Override method getInfo dari parent class
    @Override
    public String getInfo() {
        String deptInfo = (departement != null) ? departement.getDeptName() : "Belum ada departemen";
        // Menggunakan super untuk memanggil method parent, lalu menambahkan info tambahan
        return super.getInfo() + String.format(" | Jabatan: %s | Gaji: %d | Departemen: %s", 
                                              jabatan, gaji, deptInfo);
    }

    // Override method hitungBonus
    @Override
    public double hitungBonus() {
        return gaji * 0.1; // Bonus 10% dari gaji
    }

    // Method khusus untuk karyawan
    public String getInfoKaryawan() {
        return getInfo();
    }

    @Override
    public String toString() {
        return getInfo();
    }
}