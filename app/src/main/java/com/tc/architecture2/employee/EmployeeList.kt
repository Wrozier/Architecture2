package com.tc.architecture2.employee


import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ConstraintLayout
import coil3.compose.AsyncImage


@Composable
fun EmployeeList(modifier: Modifier = Modifier,
                 employees: List<Employee>){

    LazyColumn(Modifier.fillMaxSize()) {

        items(employees){ emp ->
            EmployeeItem(employee = emp )
        }


    }
}

@Composable
fun EmployeeItem(modifier: Modifier = Modifier, employee: Employee){
    Card(modifier.fillMaxWidth()){
        ConstraintLayout(Modifier.fillMaxWidth()) {
            //provide constraints by providing refrence to each property
            val(imgRef, nameRef, salRef, ageRef, idRef ) = createRefs()

            //Profile image creation using AsyncImage
            AsyncImage(model = employee.profileImage,
                "",
                modifier = Modifier
                    .size(88.dp)
                    .constrainAs(imgRef){
                        start.linkTo(parent.start, margin = 16.dp)
                        top.linkTo(parent.top, margin = 16.dp)
                    }
            )

            Text(employee.employeeName,
                modifier = Modifier.constrainAs(nameRef) {
                start.linkTo(imgRef.end, margin = 8.dp)
                    top.linkTo(parent.top, margin = 16.dp)
                }
            )
            Text ("USD ${employee.employeeSalary}",
                modifier = Modifier.constrainAs(salRef) {
                    start.linkTo(imgRef.end, margin = 8.dp)
                    top.linkTo(nameRef.bottom, margin = 16.dp)
                }

            ) // Salary

            Text("${employee.employeeAge}",
                modifier = Modifier.constrainAs(ageRef) {
                    start.linkTo(nameRef.end, margin = 8.dp)
                    top.linkTo(parent.top, margin = 16.dp)
                }
            ) // Age

            Text("EMP - ${employee.id}",
                modifier = Modifier.constrainAs(idRef) {
                    start.linkTo(ageRef.end, margin = 8.dp)
                    top.linkTo(parent.top, margin = 16.dp)
                    end.linkTo(parent.end, margin = 16.dp)
                }
            ) //EMP id


        }
    }
}
