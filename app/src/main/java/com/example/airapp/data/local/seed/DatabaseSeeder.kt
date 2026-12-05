package com.example.airapp.data.local.seed

import com.example.airapp.data.local.entity.UserEntity
import com.example.airapp.data.local.entity.UserRole
import com.example.airapp.data.repository.CustomerRepository
import com.example.airapp.data.repository.UserRepository
import com.example.airapp.security.PasswordHasher

object DatabaseSeeder {

    suspend fun seedInitialData(
        userRepository: UserRepository,
        customerRepository: CustomerRepository
    )


    seedUser(
    userRepository = userRepository,
    name = "Administrador",
    email = "admin@air.com",
    phone = "8888-0000",
    password = "Admin2026*",
    role = UserRole.ADMIN
    )

    seedUser(
    userRepository = userRepository,
    name = "Jhon Doe",
    email = "tech@air.com",
    phone = "8888-8888",
    password = "Tec2026*",
    role = UserRole.TECNICO
    )

    seedUser(
    userRepository = userRepository,
    name = "Richard Stallman",
    email = "tech2@air.com",
    phone = "8888-7777",
    password = "Tec2026*",
    role = UserRole.TECNICO
    )
}