package com.example.questfirebase0253

import com.example.questfirebase0253.modeldata.DetailSiswa
import com.example.questfirebase0253.modeldata.Siswa
import com.example.questfirebase0253.modeldata.toDataSiswa
import com.example.questfirebase0253.modeldata.toDetailSiswa
import com.example.questfirebase0253.modeldata.toUiStateSiswa
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class SiswaModelTest {

    @Test
    fun siswaToDetailSiswa_mapsAllFields() {
        val siswa = Siswa(
            id = 42L,
            nama = "Budi Santoso",
            alamat = "Yogyakarta",
            telpon = "08123456789"
        )

        val detail = siswa.toDetailSiswa()

        assertEquals(42L, detail.id)
        assertEquals("Budi Santoso", detail.nama)
        assertEquals("Yogyakarta", detail.alamat)
        assertEquals("08123456789", detail.telpon)
    }

    @Test
    fun detailSiswaToDataSiswa_mapsAllFields() {
        val detail = DetailSiswa(
            id = 7L,
            nama = "Ani Wijaya",
            alamat = "Bandung",
            telpon = "08987654321"
        )

        val siswa = detail.toDataSiswa()

        assertEquals(7L, siswa.id)
        assertEquals("Ani Wijaya", siswa.nama)
        assertEquals("Bandung", siswa.alamat)
        assertEquals("08987654321", siswa.telpon)
    }

    @Test
    fun siswaToUiStateSiswa_preservesValidityFlag() {
        val siswa = Siswa(id = 1L, nama = "Citra", alamat = "Jakarta", telpon = "0811111111")

        val defaultState = siswa.toUiStateSiswa()
        val validState = siswa.toUiStateSiswa(isEntryValid = true)

        assertFalse(defaultState.isEntryValid)
        assertTrue(validState.isEntryValid)
        assertEquals(siswa.toDetailSiswa(), validState.detailSiswa)
    }
}
