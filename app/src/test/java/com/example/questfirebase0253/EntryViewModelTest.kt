package com.example.questfirebase0253

import com.example.questfirebase0253.fake.FakeRepositorySiswa
import com.example.questfirebase0253.modeldata.DetailSiswa
import com.example.questfirebase0253.viewmodel.EntryViewModel
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class EntryViewModelTest {

    @Test
    fun initialState_isInvalid() {
        val viewModel = EntryViewModel(FakeRepositorySiswa())

        assertFalse(viewModel.uiStateSiswa.isEntryValid)
    }

    @Test
    fun updateUiState_withBlankFields_remainsInvalid() {
        val viewModel = EntryViewModel(FakeRepositorySiswa())

        viewModel.updateUiState(DetailSiswa(nama = "Sazzad", alamat = "  ", telpon = "081234"))

        assertFalse(viewModel.uiStateSiswa.isEntryValid)
    }

    @Test
    fun updateUiState_withAllFieldsFilled_becomesValid() {
        val viewModel = EntryViewModel(FakeRepositorySiswa())

        viewModel.updateUiState(
            DetailSiswa(nama = "Sazzad", alamat = "Jogja", telpon = "01234546789")
        )

        assertTrue(viewModel.uiStateSiswa.isEntryValid)
    }

    @Test
    fun addSiswa_whenValid_savesRecordToRepository() = runTest {
        val repository = FakeRepositorySiswa()
        val viewModel = EntryViewModel(repository)

        viewModel.updateUiState(
            DetailSiswa(nama = "Sazzad", alamat = "Jogja", telpon = "01234546789")
        )
        viewModel.addSiswa()

        val saved = repository.getDataSiswa()
        assertEquals(1, saved.size)
        assertEquals("Sazzad", saved.first().nama)
        assertEquals("Jogja", saved.first().alamat)
        assertEquals("01234546789", saved.first().telpon)
    }

    @Test
    fun addSiswa_whenInvalid_doesNotSaveToRepository() = runTest {
        val repository = FakeRepositorySiswa()
        val viewModel = EntryViewModel(repository)

        viewModel.updateUiState(DetailSiswa(nama = "Sazzad", alamat = "", telpon = ""))
        viewModel.addSiswa()

        assertTrue(repository.getDataSiswa().isEmpty())
    }
}
