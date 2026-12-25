package com.example.questfirebase0253

import androidx.lifecycle.SavedStateHandle
import com.example.questfirebase0253.fake.FakeRepositorySiswa
import com.example.questfirebase0253.modeldata.DetailSiswa
import com.example.questfirebase0253.modeldata.Siswa
import com.example.questfirebase0253.rules.MainDispatcherRule
import com.example.questfirebase0253.view.route.DestinasiDetail
import com.example.questfirebase0253.viewmodel.EditViewModel
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class EditViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    @Test
    fun init_loadsExistingSiswaIntoUiState() = runTest {
        val existing = Siswa(id = 99L, nama = "Sazzad", alamat = "Jogja", telpon = "01234546789")
        val repository = FakeRepositorySiswa(listOf(existing))
        val savedStateHandle = SavedStateHandle(mapOf(DestinasiDetail.itemIdArg to "99"))

        val viewModel = EditViewModel(savedStateHandle, repository)

        assertTrue(viewModel.uiStateSiswa.isEntryValid)
        assertEquals("Sazzad", viewModel.uiStateSiswa.detailSiswa.nama)
        assertEquals("Jogja", viewModel.uiStateSiswa.detailSiswa.alamat)
        assertEquals("01234546789", viewModel.uiStateSiswa.detailSiswa.telpon)
    }

    @Test(expected = IllegalStateException::class)
    fun init_missingIdSiswaInSavedStateHandle_throwsError() {
        EditViewModel(SavedStateHandle(), FakeRepositorySiswa())
    }

    @Test
    fun updateUiState_validatesBlankInputs() = runTest {
        val existing = Siswa(id = 10L, nama = "Ani", alamat = "Bantul", telpon = "08111")
        val repository = FakeRepositorySiswa(listOf(existing))
        val savedStateHandle = SavedStateHandle(mapOf(DestinasiDetail.itemIdArg to "10"))
        val viewModel = EditViewModel(savedStateHandle, repository)

        viewModel.updateUiState(DetailSiswa(id = 10L, nama = "", alamat = "Bantul", telpon = "08111"))

        assertFalse(viewModel.uiStateSiswa.isEntryValid)
    }

    @Test
    fun editSatuSiswa_persistsUpdatedRecordInRepository() = runTest {
        val existing = Siswa(id = 77L, nama = "Sazzad", alamat = "Jogja", telpon = "01234546789")
        val repository = FakeRepositorySiswa(listOf(existing))
        val savedStateHandle = SavedStateHandle(mapOf(DestinasiDetail.itemIdArg to "77"))
        val viewModel = EditViewModel(savedStateHandle, repository)

        viewModel.updateUiState(
            DetailSiswa(id = 77L, nama = "Sazzad Updated", alamat = "Yogyakarta", telpon = "089999999")
        )
        viewModel.editSatuSiswa()

        val updated = repository.getSatuSiswa(77L)
        assertEquals("Sazzad Updated", updated?.nama)
        assertEquals("Yogyakarta", updated?.alamat)
        assertEquals("089999999", updated?.telpon)
    }
}
