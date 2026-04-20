package com.tc.architecture2.employee

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.compose.collectAsStateWithLifecycle



class EmployeeActivity() : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent{
            val employeeViewModel by viewModels<EmployeeViewModel>(
                factoryProducer = {
                    object : ViewModelProvider.Factory {
                        override fun <T : ViewModel> create(modelClass: Class<T>): T {
                            return EmployeeViewModel(EmployeeRepository(EmployeeNetwork.employeeApi)) as T
                        }
                    }
                }
            )

            val employees by employeeViewModel.employees.collectAsStateWithLifecycle()

            LaunchedEffect(Unit) {
                employeeViewModel.loadEmployee()
            }

            EmployeeScreen(modifier = Modifier.fillMaxWidth(),
                employees = employees) {
                employeeViewModel.loadEmployee()
            }
        }
    }
}
