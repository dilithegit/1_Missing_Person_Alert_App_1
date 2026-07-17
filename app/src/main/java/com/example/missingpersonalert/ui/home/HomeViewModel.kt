package com.example.missingpersonalert.ui.home

import androidx.lifecycle.ViewModel
import com.example.missingpersonalert.data.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    val userRepository: UserRepository
) : ViewModel()
