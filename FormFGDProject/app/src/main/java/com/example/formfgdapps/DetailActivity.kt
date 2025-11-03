package com.example.formfgdapps

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.formfgdapps.databinding.ActivityDetailBinding
import com.example.formfgdapps.model.Participant

class DetailActivity : AppCompatActivity() {
    //Nama : Aditiya mk
    //NIM : 10119075
    //Kelas : AKBUL-1

    private lateinit var binding : ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val participant = intent.getParcelableExtra<Participant>("participant")

        participant?.let{
            binding.txtNamaResult.text = it.nama
            binding.txtTelefonResult.text = it.telepon
            binding.txtEmailResult.text = it.email
            binding.txtGenderResult.text = it.gender
            binding.txtSkillsetResult.text = it.skillset.joinToString(",")
            binding.txtKategoriResult.text = it.category
        }

        binding.btnInfoDeveloper.setOnClickListener {
            val bottomSheet = InfoDeveloper()
            bottomSheet.show(supportFragmentManager,"infoDeveloper")
        }
    }
}