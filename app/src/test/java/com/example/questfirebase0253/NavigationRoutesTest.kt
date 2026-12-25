package com.example.questfirebase0253

import com.example.questfirebase0253.view.route.DestinasiDetail
import com.example.questfirebase0253.view.route.DestinasiEdit
import com.example.questfirebase0253.view.route.DestinasiEntry
import com.example.questfirebase0253.view.route.DestinasiHome
import org.junit.Assert.assertEquals
import org.junit.Test

class NavigationRoutesTest {

    @Test
    fun destinasiHome_hasExpectedRoute() {
        assertEquals("home", DestinasiHome.route)
        assertEquals(R.string.app_name, DestinasiHome.titleRes)
    }

    @Test
    fun destinasiEntry_hasExpectedRoute() {
        assertEquals("item_entry", DestinasiEntry.route)
        assertEquals(R.string.entry_siswa, DestinasiEntry.titleRes)
    }

    @Test
    fun destinasiDetail_hasExpectedRouteWithArgs() {
        assertEquals("detail_siswa", DestinasiDetail.route)
        assertEquals("idSiswa", DestinasiDetail.itemIdArg)
        assertEquals("detail_siswa/{idSiswa}", DestinasiDetail.routeWithArgs)
        assertEquals(R.string.detail_siswa, DestinasiDetail.titleRes)
    }

    @Test
    fun destinasiEdit_hasExpectedRouteWithArgs() {
        assertEquals("item_edit", DestinasiEdit.route)
        assertEquals("idSiswa", DestinasiEdit.itemIdArg)
        assertEquals("item_edit/{idSiswa}", DestinasiEdit.routeWithArgs)
        assertEquals(R.string.edit_siswa, DestinasiEdit.titleRes)
    }
}
