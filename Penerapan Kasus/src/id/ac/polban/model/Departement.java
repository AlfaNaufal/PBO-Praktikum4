package id.ac.polban.model;

import java.util.ArrayList;
import java.util.List;

public class Departement {
    private int deptId;
    private String deptName;
    private static int deptCounter = 0;
    private List<Karyawan> daftarKaryawan;
    private Manager manager; // Manager departemen

    public Departement(String deptName) {
        deptCounter++;
        this.deptId = deptCounter;
        this.deptName = deptName;
        this.daftarKaryawan = new ArrayList<>();
    }

    // Constructor dengan manager
    public Departement(String deptName, Manager manager) {
        this(deptName);
        this.manager = manager;
        if (manager != null) {
            manager.setDepartement(this);
        }
    }

    // Getters
    public int getDeptId() {
        return deptId;
    }

    public String getDeptName() {
        return deptName;
    }
    
    public List<Karyawan> getDaftarKaryawan() {
        return new ArrayList<>(daftarKaryawan);
    }

    public Manager getManager() {
        return manager;
    }

    // Setters
    public void setDeptName(String newDeptName) {
        this.deptName = newDeptName;
    }

    public void setManager(Manager manager) {
        this.manager = manager;
        if (manager != null) {
            manager.setDepartement(this);
        }
    }
    
    // Method untuk menambah karyawan
    public void tambahKaryawan(Karyawan karyawan) {
        if (karyawan != null && !daftarKaryawan.contains(karyawan)) {
            daftarKaryawan.add(karyawan);
            karyawan.setDepartement(this);
            
            // Jika ada manager, update jumlah bawahan
            if (manager != null && !(karyawan instanceof Manager)) {
                manager.tambahBawahan();
            }
        }
    }
    
    // Method untuk menghapus karyawan
    public boolean hapusKaryawan(Karyawan karyawan) {
        if (daftarKaryawan.remove(karyawan)) {
            karyawan.setDepartement(null);
            
            // Jika ada manager, kurangi jumlah bawahan
            if (manager != null && !(karyawan instanceof Manager)) {
                manager.kurangiBawahan();
            }
            return true;
        }
        return false;
    }
    
    public int getJumlahKaryawan() {
        return daftarKaryawan.size();
    }
    
    // Method untuk menghitung total gaji departemen
    public int getTotalGaji() {
        int total = 0;
        for (Karyawan k : daftarKaryawan) {
            total += k.getGaji();
            if (k instanceof Manager) {
                total += ((Manager) k).getTunjangan();
            }
        }
        if (manager != null && !daftarKaryawan.contains(manager)) {
            total += manager.getTotalPendapatan();
        }
        return total;
    }

    // Method untuk menghitung total bonus departemen
    public double getTotalBonus() {
        double total = 0.0;
        for (Karyawan k : daftarKaryawan) {
            total += k.hitungBonus();
        }
        if (manager != null && !daftarKaryawan.contains(manager)) {
            total += manager.hitungBonus();
        }
        return total;
    }
    
    public static int getTotalDepartemen() {
        return deptCounter;
    }
    
    public String getInfoDepartemen() {
        String managerInfo = (manager != null) ? manager.getNama() : "Belum ada manager";
        return String.format("ID: %d | Nama: %s | Jumlah Karyawan: %d | Manager: %s", 
                            deptId, deptName, getJumlahKaryawan(), managerInfo);
    }
    
    @Override
    public String toString() {
        return getInfoDepartemen();
    }
}