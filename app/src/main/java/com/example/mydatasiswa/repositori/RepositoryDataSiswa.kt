package com.example.mydatasiswa.repositori

import com.example.mydatasiswa.apiservice.ServiceApiSiswa
import com.example.mydatasiswa.modeldata.DataSiswa
import retrofit2.Response

interface RepositoryDataSiswa {
    suspend fun getDataSiswa(): List<DataSiswa>
    suspend fun getSiswaById(id: Int): DataSiswa
    suspend fun postDataSiswa(dataSiswa: DataSiswa): Response<Void>
    suspend fun updateDataSiswa(id: Int, dataSiswa: DataSiswa): Response<Void>
    suspend fun deleteDataSiswa(id: Int): Response<Void>
}

class JaringanRepositoryDataSiswa(
    private val serviceApiSiswa: ServiceApiSiswa
) : RepositoryDataSiswa {

    override suspend fun getDataSiswa(): List<DataSiswa> =
        serviceApiSiswa.getSiswa()

    override suspend fun getSiswaById(id: Int): DataSiswa =
        serviceApiSiswa.getSiswaById(id)

    override suspend fun postDataSiswa(dataSiswa: DataSiswa): Response<Void> =
        serviceApiSiswa.postSiswa(dataSiswa)

    override suspend fun updateDataSiswa(id: Int, dataSiswa: DataSiswa): Response<Void> =
        serviceApiSiswa.updateSiswa(id, dataSiswa)

    override suspend fun deleteDataSiswa(id: Int): Response<Void> =
        serviceApiSiswa.deleteSiswa(id)
}
