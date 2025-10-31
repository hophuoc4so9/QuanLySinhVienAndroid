package com.example.studentmanagesystem.ui.classroom

import android.app.Activity
import android.app.AlertDialog
import android.content.Context
import android.os.Bundle
import android.view.ContextMenu
import android.view.MenuItem
import android.view.View
import android.widget.AdapterView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.studentmanagesystem.Notify
import com.example.studentmanagesystem.databinding.DslophocBinding

import com.example.studentmanagesystem.databinding.LoginBinding
import com.example.studentmanagesystem.databinding.MainBinding
import com.example.studentmanagesystem.ui.login.LoginViewModel
import com.example.studentmanagesystem.R
import com.example.studentmanagesystem.data.entity.Classroom
import com.example.studentmanagesystem.databinding.DslophocUpdateBinding

class UpdateClassActivity : AppCompatActivity() {

    private lateinit var binding: DslophocUpdateBinding
    private lateinit var viewModel: UpdateClassViewModel

    private var classId: Int = -1
    private var currentClassroom: Classroom? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = DslophocUpdateBinding.inflate(layoutInflater)

        setContentView(binding.root)
        viewModel = ViewModelProvider(this).get(UpdateClassViewModel::class.java)
        classId = intent.getIntExtra( "ClassId",-1)
        if (classId != -1) {
            setupUpdateMode()
        } else {
            setupAddMode()
        }

        binding.btnThem.setOnClickListener {
            saveClassroom()
        }
        binding.btnDong.setOnClickListener {
            finish()
        }
        binding.btnXoaTrang.setOnClickListener {
            binding.etMaLop.text.clear()
            binding.etTenLop.text.clear()
            binding.etSiSo.text.clear()
        }

    }
    private fun setupAddMode() {
        binding.title.setText("Thêm lớp học")
        binding.btnThem.text = "Thêm"
    }

    private fun setupUpdateMode() {
        binding.title.setText("Sửa lớp học")

        binding.btnThem.text = "Cập nhật"

        viewModel.getClassById(classId).observe(this) { classroom ->
            if (classroom != null) {
                binding.etMaLop.setText(classroom.code_class)
                binding.etTenLop.setText(classroom.name_class)
                binding.etSiSo.setText(classroom.class_number.toString())
                currentClassroom = classroom
            }
        }
    }

    private fun saveClassroom() {
        val maLop = binding.etMaLop.text.toString().trim()
        val tenLop = binding.etTenLop.text.toString().trim()
        val siSoStr = binding.etSiSo.text.toString().trim()

        if (maLop.isEmpty() || tenLop.isEmpty() || siSoStr.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập đủ thông tin", Toast.LENGTH_SHORT).show()
            return
        }
        val siSo = siSoStr.toInt()

        if (classId != -1 && currentClassroom != null) {
            val updatedClassroom = currentClassroom!!.copy(
                code_class = maLop,
                name_class = tenLop,
                class_number = siSo
            )
            viewModel.update(updatedClassroom)
            Toast.makeText(this, "Đã cập nhật lớp học", Toast.LENGTH_SHORT).show()

        } else {
            val newClassroom = Classroom(code_class = maLop, name_class = tenLop, class_number = siSo)
            viewModel.insert(newClassroom)
            Toast.makeText(this, "Đã thêm lớp học", Toast.LENGTH_SHORT).show()
        }

        finish()
    }


}