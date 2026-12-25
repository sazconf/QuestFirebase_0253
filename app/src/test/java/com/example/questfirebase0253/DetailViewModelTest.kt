package com.example.questfirebase0253

import androidx.lifecycle.SavedStateHandle
import com.example.questfirebase0253.fake.FakeRepositorySiswa
import com.example.questfirebase0253.modeldata.Siswa
import com.example.questfirebase0253.rules.MainDispatcherRule
import com.example.questfirebase0253.view.route.DestinasiDetail
import com.example.questfirebase0253.viewmodel.DetailViewModel
import com.example.questfirebase0253.viewmodel.StatusUIDetail
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class DetailViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    @Test
    fun init_parsesStringIdFromSavedStateHandle_andLoadsSiswa() = runTest {
        val expected = Siswa(id = 123L, nama = "Sazzad", alamat = "Jogja", telpon = "01234546789")
        val repository = FakeRepositorySiswa(listOf(expected))
        val savedStateHandle = SavedStateHandle(mapOf(DestinasiDetail.itemIdArg to "123"))

        val viewModel = DetailViewModel(savedStateHandle, repository)

        val state = viewModel.statusUIDetail
        assertTrue(state is StatusUIDetail.Success)
        assertEquals(expected, (state as StatusUIDetail.Success).satusiswa)
    }

    @Test(expected = IllegalStateException::class)
    fun init_missingIdSiswaInSavedStateHandle_throwsError() {
        DetailViewModel(SavedStateHandle(), FakeRepositorySiswa())
    }

    @Test
    fun getSatuSiswa_onError_setsErrorState() = runTest {
        val repository = FakeRepositorySiswa().apply { shouldThrowIOException = true }
        val savedStateHandle = SavedStateHandle(mapOf(DestinasiDetail.itemIdArg to "5"))

        val viewModel = DetailViewModel(savedStateHandle, repository)

        assertTrue(viewModel.statusUIDetail is StatusUIDetail.Error)
    }

    @Test
    fun hapusSatuSiswa_removesRecordFromRepository() = runTest {
        val siswa = Siswa(id = 55L, nama = "Budi", alamat = "Sleman", telpon = "081234")
        val repository = FakeRepositorySiswa(listOf(siswa))
        val savedStateHandle = SavedStateHandle(mapOf(DestinasiDetail.itemIdArg to "55"))
        val viewModel = DetailViewModel(savedStateHandle, repository)

        viewModel.hapusSatuSiswa()

        assertNull(repository.getSatuSiswa(55L))
    }
}
