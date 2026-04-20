package com.tc.architecture2.employee

class EmployeeRepository(private val employeeApi: EmployeeApi ) {

    suspend fun getEmployees() : List<Employee>{
        return employeeApi.getEmployees().data
    }
}
