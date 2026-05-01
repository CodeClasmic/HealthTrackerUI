package com.codingjunction.healthtracker.model

data class CycleData(
    val month: String,
    val totalDays: Int,
    val periodStart: Float,
    val periodLength: Float,
    val ovulationStart: Float,
    val ovulationLength: Float
)

val data = listOf(
    CycleData("Jan", 28, 0f, 5f, 12f, 3f),
    CycleData("Feb", 30, 1f, 6f, 14f, 4f),
    CycleData("Mar", 28, 0f, 5f, 13f, 3f),
    CycleData("Apr", 32, 2f, 6f, 16f, 4f),
    CycleData("May", 28, 1f, 5f, 12f, 3f),
    CycleData("Jun", 28, 0f, 5f, 13f, 3f),
)