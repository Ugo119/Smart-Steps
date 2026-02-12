package com.ugo.profile.presentation.di

import com.ugo.profile.presentation.ProfileViewModel
import org.koin.androidx.viewmodel.dsl.viewModelOf
import org.koin.core.module.Module
import org.koin.dsl.module

val profileModule = module {
    viewModelOf(::ProfileViewModel)
}