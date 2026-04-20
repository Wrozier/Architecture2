package com.tc.architecture2.employee

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.create

object EmployeeNetwork {


        val retrofit = Retrofit
            .Builder()
            .baseUrl("https://dummy.restapiexample.com/api/v1/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        val employeeApi = retrofit.create<EmployeeApi>()

}