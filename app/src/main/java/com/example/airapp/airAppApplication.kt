package com.example.airapp

import android.R.attr.version
import android.app.Application
import androidx.room3.Database
import androidx.room3.RoomDatabase
import com.example.airapp.data.local.dao.UserDao
import com.example.airapp.data.local.entity.CustomerEntity
import com.example.airapp.data.local.entity.UserEntity
import com.example.airapp.data.local.seed.DatabaseSeeder
import com.example.airapp.di.AppContainer
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch







class airAppApplication: Application() {
    val appContainer: AppContainer by lazy {
        AppContainer(this)
    }

    private val applicationScope =
        CoroutineScope(
            SupervisorJob() + Dispatchers.IO
        )

    override fun onCreate() {
        super.onCreate()

        applicationScope.launch {
            DatabaseSeeder.seedInitialUser(
                appContainer.userRepository
            )
        }
    }
}