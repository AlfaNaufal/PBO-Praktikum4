package id.ac.polban.service;

import id.ac.polban.model.Karyawan;
import id.ac.polban.model.Manager;
import id.ac.polban.model.Person;
import id.ac.polban.model.Departement;

import java.util.Scanner;
import java.util.ArrayList;

public class Perkantoran {
    private static ArrayList<Karyawan> listKaryawan = new ArrayList<>();
    private static ArrayList<Manager> listManager = new ArrayList<>();
    private static ArrayList<Departement> listDept = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int pilihan;

        do {
            tampilkanMenu();
            pilihan = scanner.nextInt();
            scanner.nextLine();

            switch (pilihan) {
                case 1:
                    tambahDepartemen();
                    break;
                case 2:
                    tambahKaryawan();
                    break;
                case 3:
                    tambahManager();
                    break;
                case 4:
                    lihatDepartemen();
                    break;
                case 5:
                    lihatKaryawan();
                    break;
                case 6:
                    lihatManager();
                    break;
                case 7:
                    assignKaryawanKeDepartemen();
                    break;
                case 8:
                    assignManagerKeDepartemen();
                    break;
                case 9:
                    lihatKaryawanPerDepartemen();
                    break;
                case 10:
                    tampilkanStatistik();
                    break;
                case 11:
                    demonstrasiPolymorphism();
                    break;
                case 0:
                    System.out.println("Terima kasih, program selesai.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        } while (pilihan != 0);

        scanner.close();
    }

    private static void tampilkanMenu() {
        System.out.println("\n|======= Manajemen Perkantoran =======|");
        System.out.println("  |=======   MENU UTAMA   =======|");
        System.out.println("1. Tambah Departemen");
        System.out.println("2. Tambah Karyawan");
        System.out.println("3. Tambah Manager");
        System.out.println("4. Lihat Departemen");
        System.out.println("5. Lihat Karyawan");
        System.out.println("6. Lihat Manager");
        System.out.println("7. Assign Karyawan ke Departemen");
        System.out.println("8. Assign Manager ke Departemen");
        System.out.println("9. Lihat Karyawan per Departemen");
        System.out.println("10. Tampilkan Statistik");
        System.out.println("11. Demo Polymorphism & Override");
        System.out.println("0. Keluar");
        System.out.print("Pilih menu: ");
    }

    private static void tambahDepartemen() {
        System.out.print("Masukkan Nama Departemen: ");
        String namaDept = scanner.nextLine();
        
        if (namaDept.trim().isEmpty()) {
            System.out.println("Nama departemen tidak boleh kosong!");
            return;
        }
        
        listDept.add(new Departement(namaDept));
        System.out.println("Departemen '" + namaDept + "' berhasil ditambahkan!");
    }

    private static void tambahKaryawan() {
        System.out.print("Nama: ");
        String nama = scanner.nextLine();
        
        if (nama.trim().isEmpty()) {
            System.out.println("Nama tidak boleh kosong!");
            return;
        }
        
        System.out.print("Umur: ");
        int umur = scanner.nextInt();
        scanner.nextLine();
        
        if (umur < 17 || umur > 65) {
            System.out.println("Umur harus antara 17-65 tahun!");
            return;
        }
        
        System.out.print("Jabatan: ");
        String jabatan = scanner.nextLine();
        System.out.print("Gaji: ");
        int gaji = scanner.nextInt();
        scanner.nextLine();

        if (gaji < 0) {
            System.out.println("Gaji tidak boleh negatif!");
            return;
        }

        Karyawan karyawan = new Karyawan(nama, umur, jabatan, gaji);
        listKaryawan.add(karyawan);
        System.out.println("Karyawan '" + nama + "' berhasil ditambahkan!");
    }

    private static void tambahManager() {
        System.out.print("Nama: ");
        String nama = scanner.nextLine();
        
        if (nama.trim().isEmpty()) {
            System.out.println("Nama tidak boleh kosong!");
            return;
        }
        
        System.out.print("Umur: ");
        int umur = scanner.nextInt();
        scanner.nextLine();
        
        if (umur < 25 || umur > 65) {
            System.out.println("Umur manager harus antara 25-65 tahun!");
            return;
        }
        
        System.out.print("Jabatan: ");
        String jabatan = scanner.nextLine();
        System.out.print("Gaji: ");
        int gaji = scanner.nextInt();
        System.out.print("Tunjangan: ");
        int tunjangan = scanner.nextInt();
        scanner.nextLine();

        if (gaji < 0 || tunjangan < 0) {
            System.out.println("Gaji dan tunjangan tidak boleh negatif!");
            return;
        }

        Manager manager = new Manager(nama, umur, jabatan, gaji, tunjangan);
        listManager.add(manager);
        listKaryawan.add(manager); // Manager juga adalah Karyawan
        System.out.println("Manager '" + nama + "' berhasil ditambahkan!");
    }

    private static void lihatDepartemen() {
        System.out.println("\n========== Data Departemen ==========");
        if (listDept.isEmpty()) {
            System.out.println("Belum ada departemen yang terdaftar.");
        } else {
            for (Departement d : listDept) {
                System.out.println(d.getInfoDepartemen());
                System.out.printf("Total Gaji Departemen: Rp %,d\n", d.getTotalGaji());
                System.out.printf("Total Bonus Departemen: Rp %.2f\n", d.getTotalBonus());
                System.out.println("---");
            }
        }
    }

    private static void lihatKaryawan() {
        System.out.println("\n========== Data Karyawan ==========");
        if (listKaryawan.isEmpty()) {
            System.out.println("Belum ada data karyawan.");
        } else {
            for (Karyawan k : listKaryawan) {
                System.out.println(k.getInfo());
                System.out.printf("Bonus: Rp %.2f\n", k.hitungBonus());
                System.out.println("---");
            }
        }
    }

    private static void lihatManager() {
        System.out.println("\n========== Data Manager ==========");
        if (listManager.isEmpty()) {
            System.out.println("Belum ada data manager.");
        } else {
            for (Manager m : listManager) {
                System.out.println(m.getInfo());
                System.out.printf("Total Pendapatan: Rp %,d\n", m.getTotalPendapatan());
                System.out.printf("Bonus: Rp %.2f\n", m.hitungBonus());
                System.out.println("---");
            }
        }
    }

    private static void assignKaryawanKeDepartemen() {
        if (listKaryawan.isEmpty() || listDept.isEmpty()) {
            System.out.println("Pastikan sudah ada karyawan dan departemen!");
            return;
        }

        lihatKaryawan();
        System.out.print("Pilih ID Karyawan: ");
        int idKaryawan = scanner.nextInt();
        scanner.nextLine();

        Karyawan karyawan = cariKaryawanById(idKaryawan);
        if (karyawan == null) {
            System.out.println("Karyawan tidak ditemukan!");
            return;
        }

        lihatDepartemen();
        System.out.print("Pilih ID Departemen: ");
        int idDept = scanner.nextInt();
        scanner.nextLine();

        Departement dept = cariDepartemenById(idDept);
        if (dept == null) {
            System.out.println("Departemen tidak ditemukan!");
            return;
        }

        dept.tambahKaryawan(karyawan);
        System.out.println("Karyawan " + karyawan.getNama() + 
                          " berhasil di-assign ke departemen " + dept.getDeptName());
    }

    private static void assignManagerKeDepartemen() {
        if (listManager.isEmpty() || listDept.isEmpty()) {
            System.out.println("Pastikan sudah ada manager dan departemen!");
            return;
        }

        lihatManager();
        System.out.print("Pilih ID Manager: ");
        int idManager = scanner.nextInt();
        scanner.nextLine();

        Manager manager = cariManagerById(idManager);
        if (manager == null) {
            System.out.println("Manager tidak ditemukan!");
            return;
        }

        lihatDepartemen();
        System.out.print("Pilih ID Departemen: ");
        int idDept = scanner.nextInt();
        scanner.nextLine();

        Departement dept = cariDepartemenById(idDept);
        if (dept == null) {
            System.out.println("Departemen tidak ditemukan!");
            return;
        }

        dept.setManager(manager);
        System.out.println("Manager " + manager.getNama() + 
                          " berhasil di-assign ke departemen " + dept.getDeptName());
    }

    private static void lihatKaryawanPerDepartemen() {
        if (listDept.isEmpty()) {
            System.out.println("Belum ada departemen yang terdaftar.");
            return;
        }

        System.out.println("\n===== Karyawan per Departemen =====");
        for (Departement dept : listDept) {
            System.out.println("\nDepartemen: " + dept.getDeptName());
            
            if (dept.getManager() != null) {
                System.out.println("Manager: " + dept.getManager().getNama() + 
                                 " (" + dept.getManager().getJabatan() + ")");
            }
            
            if (dept.getDaftarKaryawan().isEmpty()) {
                System.out.println("  - Belum ada karyawan");
            } else {
                System.out.println("Karyawan:");
                for (Karyawan k : dept.getDaftarKaryawan()) {
                    String tipe = (k instanceof Manager) ? " [Manager]" : " [Karyawan]";
                    System.out.println("  - " + k.getNama() + " (" + k.getJabatan() + ")" + tipe);
                }
            }
        }
    }

    private static void demonstrasiPolymorphism() {
        System.out.println("\n===== Demonstrasi Polymorphism & Override =====");
        
        if (listKaryawan.isEmpty()) {
            System.out.println("Belum ada data karyawan untuk demonstrasi.");
            return;
        }

        System.out.println("Memanggil method yang sama pada objek berbeda:\n");
        
        for (Karyawan k : listKaryawan) {
            System.out.println("=== " + k.getClass().getSimpleName() + " ===");
            
            // Polymorphism - method yang sama dipanggil pada objek berbeda
            System.out.println("getInfo(): " + k.getInfo());
            System.out.printf("hitungBonus(): Rp %.2f\n", k.hitungBonus());
            
            // Demonstrasi instanceof dan casting
            if (k instanceof Manager) {
                Manager manager = (Manager) k;
                System.out.printf("getTotalPendapatan(): Rp %,d\n", manager.getTotalPendapatan());
            }
            System.out.println();
        }
    }

    private static void tampilkanStatistik() {
        System.out.println("\n========== Statistik Perkantoran ==========");
        System.out.println("Total Departemen: " + Departement.getTotalDepartemen());
        System.out.println("Total Person: " + Person.getTotalPerson());
        System.out.println("Total Karyawan: " + Karyawan.getTotalKaryawan());
        System.out.println("Total Manager: " + Manager.getTotalManager());
        
        if (!listKaryawan.isEmpty()) {
            int totalGaji = 0;
            double totalBonus = 0.0;
            
            for (Karyawan k : listKaryawan) {
                totalGaji += k.getGaji();
                totalBonus += k.hitungBonus();
                
                if (k instanceof Manager) {
                    totalGaji += ((Manager) k).getTunjangan();
                }
            }
            
            double rataGaji = (double) totalGaji / listKaryawan.size();
            System.out.printf("Total Gaji Semua Karyawan: Rp %,d\n", totalGaji);
            System.out.printf("Total Bonus Semua Karyawan: Rp %.2f\n", totalBonus);
            System.out.printf("Rata-rata Gaji: Rp %.2f\n", rataGaji);
        }
    }

    private static Karyawan cariKaryawanById(int id) {
        for (Karyawan k : listKaryawan) {
            if (k.getId() == id) {
                return k;
            }
        }
        return null;
    }

    private static Manager cariManagerById(int id) {
        for (Manager m : listManager) {
            if (m.getId() == id) {
                return m;
            }
        }
        return null;
    }

    private static Departement cariDepartemenById(int id) {
        for (Departement d : listDept) {
            if (d.getDeptId() == id) {
                return d;
            }
        }
        return null;
    }
}