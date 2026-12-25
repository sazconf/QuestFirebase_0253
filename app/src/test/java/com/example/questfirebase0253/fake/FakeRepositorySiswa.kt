package com.example.questfirebase0253.fake

import com.example.questfirebase0253.modeldata.Siswa
import com.example.questfirebase0253.repositori.RepositorySiswa
import java.io.IOException

class FakeRepositorySiswa(
    initialData: List<Siswa> = emptyList()
) : RepositorySiswa {

    private val items = initialData.toMutableList()
    var shouldThrowIOException: Boolean = false
    var shouldThrowException: Boolean = false

    private fun checkErrors() {
        if (shouldThrowIOException) throw IOException("Simulated network error")
        if (shouldThrowException) throw RuntimeException("Simulated unexpected error")
    }

    override suspend fun getDataSiswa(): List<Siswa> {
        checkErrors()
        return items.toList()
    }

    override suspend fun postDataSiswa(siswa: Siswa) {
        checkErrors()
        val assignedId = if (siswa.id == 0L) (items.size + 1).toLong() else siswa.id
        items.add(siswa.copy(id = assignedId))
    }

    override suspend fun getSatuSiswa(id: Long): Siswa? {
        checkErrors()
        return items.firstOrNull { it.id == id }
    }

    override suspend fun editSatuSiswa(id: Long, siswa: Siswa) {
        checkErrors()
        val index = items.indexOfFirst { it.id == id }
        if (index != -1) {
            items[index] = siswa
        }
    }

    override suspend fun hapusSatuSiswa(id: Long) {
        checkErrors()
        items.removeAll { it.id == id }
    }
}
