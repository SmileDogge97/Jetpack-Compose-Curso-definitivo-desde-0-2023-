package com.androidavanzado.jetpackcomposeinstagram.login.data

import com.androidavanzado.jetpackcomposeinstagram.login.data.Network.LoginService
import javax.inject.Inject

class LoginRepository @Inject constructor(private val api : LoginService){

    suspend fun doLogin(user:String, password:String): Boolean{
        return api.doLogin(user, password)
    }
}