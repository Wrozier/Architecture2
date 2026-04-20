package com.tc.architecture2.employee

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class EmployeeViewModel(employeeRepository: EmployeeRepository) : ViewModel() {
    private val employeeRepository = EmployeeRepository(EmployeeNetwork.employeeApi)
    private val _employees =
        MutableStateFlow<List<Employee>>(emptyList())

    val employees = _employees.asStateFlow()


    fun loadEmployee() {
        viewModelScope.launch {
            val response = employeeRepository.getEmployees()
            _employees.update {

                employeeRepository.getEmployees()

            }


        }

    }



}