package com.example.formfgdapps

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.formfgdapps.databinding.ActivityDetailBinding.inflate
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

class InfoDeveloper : BottomSheetDialogFragment(){
    //Nama : Aditiya mk
    //NIM : 10119075
    //Kelas : AKBUL-1

    override fun onCreateView(
        inflate: LayoutInflater,container: ViewGroup?, savedInstanceState: Bundle?
    ): View? {
        return inflate.inflate(R.layout.info_developer,container,false)
    }
}