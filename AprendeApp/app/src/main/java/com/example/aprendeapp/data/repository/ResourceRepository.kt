package com.example.aprendeapp.data.repository

import com.example.aprendeapp.data.model.Resource
import com.example.aprendeapp.data.network.RetrofitClient
import retrofit2.Response

class ResourceRepository {
    private val api = RetrofitClient.apiService

    suspend fun getAll(): Response<List<Resource>> = api.getResources()
    suspend fun getById(id: String): Response<Resource> = api.getResource(id)
    suspend fun create(resource: Resource): Response<Resource> = api.createResource(resource)
    suspend fun update(id: String, resource: Resource): Response<Resource> = api.updateResource(id, resource)
    suspend fun delete(id: String): Response<Unit> = api.deleteResource(id)
}
