package com.tc.architecture2.employee

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EmployeeScreen(modifier: Modifier = Modifier,
               employees: List<Employee>,
               loadData : () -> Unit
) {

    Scaffold(
        modifier = modifier,
        topBar =  {
            TopAppBar(
                title = {
                    Text("Employees")
                }
            )
        },

        floatingActionButton = {
            FloatingActionButton(onClick = {
                loadData()
            }) {  Icon(Icons.Filled.Refresh, "Refresh") }
        }

    ) { innerPadding ->
        LazyColumn(
            Modifier.padding(innerPadding).padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(employees){ employee ->
                EmployeeCard(employee = employee)
            }
        }
    }
}

@Composable
fun EmployeeCard (modifier: Modifier = Modifier, employee: Employee){
    Card(modifier.fillMaxWidth()
    ) {
        Column(Modifier.padding(12.dp)
            .fillMaxWidth(),
            verticalArrangement = Arrangement
                .spacedBy(6.dp)
        ) {
            Text("ID : ${employee.id}" )
            Text("Name: ${employee.employeeName}")
            Text("Salary: ${employee.employeeSalary} ")
            Text("Age: ${employee.employeeAge}")
        }
    }
}