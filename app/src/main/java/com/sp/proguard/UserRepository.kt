package com.sp.proguard

import com.sp.proguard.dataModel.UserResponse

class UserRepository {
    suspend fun getUsers(page: Int): UserResponse {
        return RetrofitClient.api.getUsers(page)
    }
}
