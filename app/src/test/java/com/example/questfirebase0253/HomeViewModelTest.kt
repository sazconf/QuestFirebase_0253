package com.example.questfirebase0253

import com.example.questfirebase0253.fake.FakeRepositorySiswa
import com.example.questfirebase0253.modeldata.Siswa
import com.example.questfirebase0253.rules.MainDispatcherRule
import com.example.questfirebase0253.viewmodel.HomeViewModel
import com.example.questfirebase0253.viewmodel.StatusUiSiswa
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class HomeViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    @Test
    fun init_loadsSiswaListIntoSuccessState() = runTest {
        val sampleList = listOf(
            Siswa(id = 1L, nama = "Sazzad", alamat = "Jogja", telpon = "01234546789"),
            Siswa(id = 2L, nama = "Budi", alamat = "Sleman", telpon = "08123456789")
        )
        val repository = FakeRepositorySiswa(sampleList)

        val viewModel = HomeViewModel(repository)

        val state = viewModel.statusUiSiswa
        assertTrue(state is StatusUiSiswa.Success)
        assertEquals(sampleList, (state as StatusUiSiswa.Success).siswa)
    }

    @Test
    fun loadSiswa_onIOException_setsErrorState() = runTest {
        val repository = FakeRepositorySiswa().apply {
            shouldThrowIOException = true
        }

        val viewModel = HomeViewModel(repository)

        assertTrue(viewModel.statusUiSiswa is StatusUiSiswa.Error)
    }

    @Test
    fun loadSiswa_retryAfterError_recoversToSuccessState() = runTest {
        val sample = listOf(Siswa(id = 10L, nama = "Ani", alamat = "Bantul", telpon = "0811111111"))
        val repository = FakeRepositorySiswa(sample).apply {
            shouldThrowException = true
        }

        val viewModel = HomeViewModel(repository)
        assertTrue(viewModel.statusUiSiswa is StatusUiSiswa.Error)

        repository.shouldThrowException = false
        viewModel.loadSiswa()

        val state = viewModel.statusUiSiswa
        assertTrue(state is StatusUiSiswa.Success)
        assertEquals(sample, (state as StatusUiSiswa.Success).siswa)
    }
}
