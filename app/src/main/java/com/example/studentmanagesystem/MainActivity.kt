package com.example.studentmanagesystem

import android.app.Activity
import android.app.AlertDialog
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
// 1. Phải import AppCompatActivity
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
// Xóa import ComponentActivity
// import androidx.activity.ComponentActivity
import com.example.studentmanagesystem.databinding.LoginBinding
import com.example.studentmanagesystem.databinding.MainBinding
import com.example.studentmanagesystem.ui.classroom.ClassManagementActivity
import com.example.studentmanagesystem.ui.login.LoginViewModel
import com.example.studentmanagesystem.ui.student.StudentManagementActivity

class MainActivity : AppCompatActivity() {

    private lateinit var binding: MainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = MainBinding.inflate(layoutInflater)

        setContentView(binding.root)
        binding.btnThoat.setOnClickListener {
            val notifier = Notify()
            notifier.exit(this)

        }
        binding.btnQuanLyLop.setOnClickListener {
            val intent = Intent(this, ClassManagementActivity::class.java)
            startActivity(intent)
        }
        binding.btnQuanLySinhVien.setOnClickListener {
            val intent = Intent(this, StudentManagementActivity::class.java)
            startActivity(intent)
        }
    }

}