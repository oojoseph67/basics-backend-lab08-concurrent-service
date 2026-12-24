package com.example.concurrent

import kotlinx.coroutines.runBlocking
import kotlin.system.measureTimeMillis

fun main() = runBlocking {
    val service = DashboardService()

    println("Sequential baseline for user 1 (waiting for each call)...")
    val sequentialTime = measureTimeMillis {
        ExternalServices.fetchUserProfile(1)
        ExternalServices.fetchOrders(1)
        ExternalServices.fetchRecommendations(1)
    }
    println("Time taken (sequential): ${sequentialTime}ms")

    println()
    println("Fetching dashboard for user 1 concurrently...")
    val time = measureTimeMillis {
        val dashboard = service.getUserDashboard(1)
        println("Profile: ${dashboard.profile.name}")
        println("Orders: ${dashboard.orders.size}")
        println("Recommendations: ${dashboard.recommendations.size}")
        println("Total spent: ${dashboard.totalSpent}")
    }
    println("Time taken (concurrent): ${time}ms")

    println()
    println("Fetching dashboards for users 1-5 concurrently...")
    val batchTime = measureTimeMillis {
        val dashboards = service.getMultipleDashboards((1..5).toList())
        println("Fetched ${dashboards.size} dashboards")
    }
    println("Time taken (5 users concurrently): ${batchTime}ms")
}
