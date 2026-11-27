package com.example.praktikum11.repositori

import com.example.praktikum11.apiservice.ServiceApiSiswa
import com.example.praktikum11.modeldata.DataSiswa

interface RepositoryDataSiswa {
    suspend fun getDataSiswa(): List<DataSiswa>
    suspend fun postDataSiswa(dataSiswa: DataSiswa): retrofit2.Response<Void>
}