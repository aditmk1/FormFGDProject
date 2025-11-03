package com.example.formfgdapps

import android.content.Intent
import android.os.Bundle
import android.provider.Telephony
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.formfgdapps.databinding.ActivityMainBinding
import com.example.formfgdapps.model.Participant

class MainActivity : AppCompatActivity() {
    //Nama : Aditiya mk
    //NIM : 10119075
    //Kelas : AKBUL-1


    private lateinit var binding : ActivityMainBinding
    private val categories = listOf("Akademisi","Bisnis","Komunitas","Media","Organisasi","NGO")

    private val skillMap by lazy{
        listOf(
            Pair(binding.chkAlgo,"Algoritma"),
            Pair(binding.chkProblemsolving,"Problem Solving"),
            Pair(binding.chkCriticalthinking,"Critical Thinking"),
            Pair(binding.chkPrograming,"Programing"),
            Pair(binding.chkDesignthinking,"Design Thinking")
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)


        //Adapter Spinner
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item,categories)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spCategory.adapter = adapter



        binding.btnSubmit.setOnClickListener {
            val name = binding.editNama.text.toString()
            val phone = binding.editTelefon.text.toString()
            val email = binding.editEmail.text.toString()
            val gender = when{
                binding.radLakilaki.isChecked->"Laki-laki"
                binding.radPerempuan.isChecked->"Perempuan"
                else ->""
            }

            val skillset = skillMap.filter { it.first.isChecked }.map{it.second}
            if(skillset.isEmpty()){
                Toast.makeText(this,"Pilih Minimal Satu Skill",Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val category = binding.spCategory.selectedItem.toString()

            if(name.isEmpty() || phone.isEmpty() || email.isEmpty() || gender.isEmpty()){
                Toast.makeText(this,"Semua Field Harus Di-isi", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val participant = Participant(name,phone,email,gender,skillset,category)
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("participant",participant)
            startActivity(intent)
        }

    }
}