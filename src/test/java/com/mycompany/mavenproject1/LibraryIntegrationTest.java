package com.mycompany.mavenproject1;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LibraryIntegrationTest {
    LibrarySystem lib = new LibrarySystem();

    @Test
    void testIntegrasiLoginKeKatalog() {
        boolean loginStatus = lib.login("admin", "123");
        
        String hasilCari = lib.cariBuku(loginStatus, "Laskar Pelangi");
        
        assertEquals("Buku Laskar Pelangi tersedia", hasilCari);
    }

    @Test
    void testIntegrasiAlurLengkap() {
        boolean status = lib.login("admin", "123");
        String buku = lib.cariBuku(status, "Java 101");
        String finalStep = lib.pinjamBuku(buku);
        
        assertEquals("Peminjaman Berhasil", finalStep);
    }
}