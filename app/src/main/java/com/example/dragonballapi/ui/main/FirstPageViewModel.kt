package com.example.dragonballapi.ui.main

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class FirstPageViewModel @Inject constructor() : ViewModel() {
    // Por ahora no necesitamos estado complejo, solo navegación
}
