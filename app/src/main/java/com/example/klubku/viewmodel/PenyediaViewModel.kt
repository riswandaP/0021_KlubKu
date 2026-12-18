package com.example.klubku.viewmodel

import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.klubku.KlubKuApp

private fun CreationExtras.wadah() = (this[APPLICATION_KEY] as KlubKuApp).container

object PenyediaViewModel {
    val Factory = viewModelFactory {
        initializer { AuthViewModel(wadah().authRepositori) }
        initializer { ProfilViewModel(wadah().authRepositori) }
        initializer { AnggotaViewModel(wadah().anggotaRepositori) }
        initializer { PresensiViewModel(wadah().presensiRepositori) }
        initializer { InventarisViewModel(wadah().inventarisRepositori) }
        initializer { PemakaianViewModel(wadah().pemakaianRepositori) }
        initializer { RekapViewModel(wadah().rekapRepositori, wadah().presensiRepositori) }
        initializer { SesiViewModel(wadah().sesiRepositori) }
    }
}
