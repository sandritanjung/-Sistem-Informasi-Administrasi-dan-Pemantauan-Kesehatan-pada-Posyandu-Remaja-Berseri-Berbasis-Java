/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author sandr
 */
public class UserSession {
    // Variabel statis untuk menyimpan nama petugas
    private static String namaPetugas;

    public static void setNamaPetugas(String nama) {
        namaPetugas = nama;
    }

    public static String getNamaPetugas() {
        return namaPetugas;
    }
}
