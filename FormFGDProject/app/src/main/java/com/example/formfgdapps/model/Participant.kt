package com.example.formfgdapps.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

//Nama : Aditiya mk
//NIM  : 10119075
//Kelas: AKBUL-1
@Parcelize
data class Participant(
    val nama: String,
    val telepon: String,
    val email: String,
    val gender : String,
    val skillset : List<String>,
    val category : String
): Parcelable
