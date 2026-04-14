/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package akademis;
import akademis.Mahasiswa;
import akademis.MataKuliah;

/**
 *
 * @author ACER
 */
public class Main {
    public static void main(String[] args) {
        Mahasiswa mhs = new Mahasiswa("2410020129", "Airin Nur Safrina", 3.75, 4);
        MataKuliah mk = new MataKuliah("TF101", "Pemrograman Java");

        System.out.println("=== Data Mahasiswa ===");
        mhs.tampilData();

        System.out.println("\n=== Data Mata Kuliah ===");
        mk.tampilData();
    }
}
