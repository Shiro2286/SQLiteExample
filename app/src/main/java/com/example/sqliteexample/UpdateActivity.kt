package com.example.sqliteexample

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.IntentCompat
import com.example.sqliteexample.databinding.ActivityUpdateBinding

class UpdateActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_STUDENT = "extra_student"
    }

    private lateinit var binding: ActivityUpdateBinding
    private lateinit var studentDBHelper: StudentDBHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityUpdateBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        studentDBHelper = StudentDBHelper(this)

        val studentData = IntentCompat.getParcelableExtra(
            intent,
            EXTRA_STUDENT,
            StudentModel::class.java
        )
        if (studentData == null) {
            Toast.makeText(this, "Data mahasiswa tidak ditemukan!", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        binding.etNIM.isEnabled = false
        binding.etNIM.setText(studentData.nim)
        binding.etNama.setText(studentData.name)
        binding.etUmur.setText(studentData.age)

        binding.btnUpdate.setOnClickListener {
            val nim = binding.etNIM.text.toString().trim()
            val name = binding.etNama.text.toString().trim()
            val age = binding.etUmur.text.toString().trim()
            if (nim.isEmpty() || name.isEmpty() || age.isEmpty()) {
                Toast.makeText(
                    this,
                    "Silahkan masukan data nim, nama, dan umur!",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }
            val newUpdateStudent = StudentModel(nim = nim, name = name, age = age)
            val updateCount = studentDBHelper.updateStudent(newUpdateStudent)
            if (updateCount > 0) {
                Toast.makeText(
                    this,
                    "Mahasiswa yang terupdate : $updateCount",
                    Toast.LENGTH_SHORT
                ).show()
                finish()
            } else {
                Toast.makeText(
                    this,
                    "Tidak ada data mahasiswa yang diupdate silahkan coba lagi!",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        binding.btnHapus.setOnClickListener {
            // Use the Builder class for convenient dialog construction.
            val builder = AlertDialog.Builder(this)
            builder
                .setTitle("Konfirmasi Hapus Data")
                .setMessage("Apakah anda yakin?")
                .setPositiveButton("Ya") { _, _ ->
                    val nim = binding.etNIM.text.toString().trim()
                    val deleteCount = studentDBHelper.deleteStudent(nim)
                    if (deleteCount > 0) {
                        Toast.makeText(
                            this,
                            "Mahasiswa yang terhapus : $deleteCount",
                            Toast.LENGTH_SHORT
                        ).show()
                        finish()
                    } else {
                        Toast.makeText(
                            this,
                            "Tidak ada data mahasiswa yang dihapus silahkan coba lagi!",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }
                .setNegativeButton("Tidak") { _, _ ->
                    // User cancelled the dialog.
                }
            // Create the AlertDialog object and return it.
            val dialog: AlertDialog = builder.create()
            dialog.show()
        }
    }

    override fun onDestroy() {
        if (::studentDBHelper.isInitialized) {
            studentDBHelper.close()
        }
        super.onDestroy()
    }
}
