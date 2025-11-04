package com.example.testwatsapp.di

import android.app.Application
import com.example.testwatsapp.di.main.MainViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    viewModel { MainViewModel() }
}