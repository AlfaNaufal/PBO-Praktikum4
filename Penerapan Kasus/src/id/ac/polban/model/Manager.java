package id.ac.polban.model;

public class Manager extends Karyawan {
    private int tunjangan;
    private int jumlahBawahan;
    private static int managerCounter = 0;

    // Constructor dengan super
    public Manager(String nama, int umur, String jabatan, int gaji, int tunjangan) {
        super(nama, umur, jabatan, gaji); // Memanggil constructor parent class
        managerCounter++;
        this.tunjangan = tunjangan;
        this.jumlahBawahan = 0;
    }

    // Constructor overloading dengan departement
    public Manager(String nama, int umur, String jabatan, int gaji, int tunjangan, Departement departement) {
        super(nama, umur, jabatan, gaji, departement); // Memanggil constructor parent
        managerCounter++;
        this.tunjangan = tunjangan;
        this.jumlahBawahan = 0;
    }

    // Getters dan Setters
    public int getTunjangan() {
        return tunjangan;
    }

    public void setTunjangan(int tunjangan) {
        this.tunjangan = tunjangan;
    }

    public int getJumlahBawahan() {
        return jumlahBawahan;
    }

    public void setJumlahBawahan(int jumlahBawahan) {
        this.jumlahBawahan = jumlahBawahan;
    }

    public static int getTotalManager() {
        return managerCounter;
    }

    // Override method getInfo dari parent class
    @Override
    public String getInfo() {
        // Menggunakan super untuk memanggil method parent, lalu menambahkan info spesifik manager
        return super.getInfo() + String.format(" | Tunjangan: %d | Jumlah Bawahan: %d", 
                                              tunjangan, jumlahBawahan);
    }

    // Override method hitungBonus dengan perhitungan khusus manager
    @Override
    public double hitungBonus() {
        // Bonus dari parent class + bonus tunjangan + bonus per bawahan
        double bonusKaryawan = super.hitungBonus(); // Memanggil method parent
        double bonusTunjangan = tunjangan * 0.15; // 15% dari tunjangan
        double bonusBawahan = jumlahBawahan * 500000; // 500k per bawahan
        
        return bonusKaryawan + bonusTunjangan + bonusBawahan;
    }

    // Method khusus manager
    public int getTotalPendapatan() {
        return gaji + tunjangan;
    }

    public void tambahBawahan() {
        this.jumlahBawahan++;
    }

    public void kurangiBawahan() {
        if (this.jumlahBawahan > 0) {
            this.jumlahBawahan--;
        }
    }
}