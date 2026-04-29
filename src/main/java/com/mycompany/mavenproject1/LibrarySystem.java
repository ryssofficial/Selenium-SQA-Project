package com.mycompany.mavenproject1;

public class LibrarySystem {
    public boolean login(String user, String pass) {
        return user.equals("admin") && pass.equals("123");
    }

    public String cariBuku(boolean isLoggedIn, String judul) {
        if (!isLoggedIn) return "Harus login dulu!";
        return "Buku " + judul + " tersedia";
    }

    public String pinjamBuku(String statusBuku) {
        if (statusBuku.contains("tersedia")) {
            return "Peminjaman Berhasil";
        }
        return "Gagal Pinjam";
    }
}