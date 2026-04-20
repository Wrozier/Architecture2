package com.tc.architecture2.employee

import retrofit2.http.GET

interface EmployeeApi {

    @GET("employees")
    suspend fun getEmployees() : EmployeeStatus
}