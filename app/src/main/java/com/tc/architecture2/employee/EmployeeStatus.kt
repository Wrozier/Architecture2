package com.tc.architecture2.employee

import com.google.gson.annotations.SerializedName
import kotlinx.serialization.Serializable

@Serializable
data class EmployeeStatus(
    @SerializedName("status")
    val status: String,
    @SerializedName("data")
    val data: List<Employee>,
    @SerializedName("message")
    val message: String
)
