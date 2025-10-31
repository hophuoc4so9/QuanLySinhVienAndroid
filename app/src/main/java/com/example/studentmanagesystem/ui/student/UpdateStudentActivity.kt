package com.example.studentmanagesystem.ui.student

import android.app.Activity
import android.app.AlertDialog
import android.app.DatePickerDialog
import android.content.Context
import android.os.Bundle
import android.view.ContextMenu
import android.view.MenuItem
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.RadioButton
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
import com.example.studentmanagesystem.data.entity.Student
import com.example.studentmanagesystem.databinding.DslophocUpdateBinding
import com.example.studentmanagesystem.databinding.DssinhvienUpdateBinding
import com.example.studentmanagesystem.ui.classroom.UpdateClassViewModel
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class UpdateStudentActivity : AppCompatActivity() {

    private lateinit var binding: DssinhvienUpdateBinding
    private lateinit var viewModel: UpdateStudentViewModel
    private lateinit var classroomAdapter: ArrayAdapter<String>

    private val calendar = Calendar.getInstance()

    private var classroomList: List<Classroom> = listOf()
    private var studentId: Int = -1
    private var currentStudent: Student? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = DssinhvienUpdateBinding.inflate(layoutInflater)

        setContentView(binding.root)
        viewModel = ViewModelProvider(this).get(UpdateStudentViewModel::class.java)
        setupSpinner()
        setupDatePicker()
        studentId = intent.getIntExtra( "id_Student",-1)
        if (studentId != -1) {
            setupUpdateMode()
        } else {
            setupAddMode()
        }

        binding.btnThem.setOnClickListener {
            saveStudent()
        }
        binding.btnDong.setOnClickListener {
            finish()
        }
        binding.btnXoaTrang.setOnClickListener {
            binding.spinnerClass.setSelection(0)
            binding.etMaSV.text.clear()
            binding.etTenSV.text.clear()
            binding.etDiaChi.text.clear()
            binding.rgGioiTinh.check(R.id.rbNam)
        }

    }
    private fun setupSpinner() {
        classroomAdapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, mutableListOf<String>())

        classroomAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)

        binding.spinnerClass.adapter = classroomAdapter


        viewModel.allClassrooms.observe(this) { classrooms ->
            classroomList = classrooms
            val classNames = classrooms.map { it.name_class }
            classroomAdapter.clear()
            classroomAdapter.addAll(classNames)
            classroomAdapter.notifyDataSetChanged()

            if (studentId != -1 && currentStudent != null) {
                setSelectedSpinnerItem()
            }
        }
    }
    private fun setSelectedSpinnerItem() {
        if (classroomList.isNotEmpty() && currentStudent != null) {
            val position = classroomList.indexOfFirst { it.id.toString() == currentStudent!!.id_class.toString() }
            if (position >= 0) {
                binding.spinnerClass.setSelection(position)
            }
        }
    }
    private fun setupDatePicker() {
        val dateSetListener = DatePickerDialog.OnDateSetListener { _, year, monthOfYear, dayOfMonth ->
            calendar.set(Calendar.YEAR, year)
            calendar.set(Calendar.MONTH, monthOfYear)
            calendar.set(Calendar.DAY_OF_MONTH, dayOfMonth)
            updateDateInView()
        }

        binding.tvNgaySinhPicker.setOnClickListener {
            DatePickerDialog(
                this,
                dateSetListener,
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
            ).show()
        }
    }
    private fun updateDateInView() {
        val myFormat = "dd/MM/yyyy"
        val sdf = SimpleDateFormat(myFormat, Locale.getDefault())
        binding.tvNgaySinhPicker.text = sdf.format(calendar.time)
    }

    private fun setupAddMode() {
        binding.title.text = "Thêm sinh viên"
        binding.btnThem.text = "Thêm"
    }

    private fun setupUpdateMode() {
        binding.title.text = "Sửa sinh viên"
        binding.btnThem.text = "Cập nhật"
        viewModel.getStudentById(studentId).observe(this) { student ->
            if (student != null) {
                binding.etMaSV.setText(student.code_student)
                binding.etTenSV.setText(student.name_student)

                binding.tvNgaySinhPicker.text = student.birthday_student
                try {
                    val sdf = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
                    val date = sdf.parse(student.birthday_student)
                    if (date != null) {
                        calendar.time = date
                    }
                } catch (e: Exception) {
                    e.printStackTrace()
                }

                binding.etDiaChi.setText(student.address_student)

                if (student.birthday_student.equals("Nữ", ignoreCase = true)) {
                    binding.rgGioiTinh.check(R.id.rbNu)
                } else {
                    binding.rgGioiTinh.check(R.id.rbNam)
                }

                currentStudent = student
            }
        }

    }

    private fun saveStudent() {
        val selectedClassPosition = binding.spinnerClass.selectedItemPosition
        if (selectedClassPosition < 0 || selectedClassPosition >= classroomList.size) {
            Toast.makeText(this, "Vui lòng chọn lớp học", Toast.LENGTH_SHORT).show()
            return
        }
        val selectedClassroom = classroomList[selectedClassPosition]

        val maSV = binding.etMaSV.text.toString().trim()
        val tenSV = binding.etTenSV.text.toString().trim()

        val ngaySinh = binding.tvNgaySinhPicker.text.toString().trim()
        if (ngaySinh.isEmpty() || ngaySinh == "Chọn ngày sinh") {
            Toast.makeText(this, "Vui lòng chọn ngày sinh", Toast.LENGTH_SHORT).show()
            return
        }
        val diaChi = binding.etDiaChi.text.toString().trim()
        val selectedGenderId = binding.rgGioiTinh.checkedRadioButtonId
        val selectedRadioButton = findViewById<RadioButton>(selectedGenderId)
        val gioiTinh = selectedRadioButton.text.toString()

        if (maSV.isEmpty() || tenSV.isEmpty() || ngaySinh.isEmpty() || diaChi.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập đủ thông tin sinh viên", Toast.LENGTH_SHORT).show()
            return
        }

        if (studentId != -1 && currentStudent != null) {
            val updatedStudent = currentStudent!!.copy(
                code_student = maSV,
                name_student = tenSV,
                birthday_student = ngaySinh,
                gender_student = gioiTinh,
                address_student = diaChi,
                id_class = selectedClassroom.id.toString(),
                name_class = selectedClassroom.name_class.toString()


            )
            viewModel.update(updatedStudent)
            Toast.makeText(this, "Đã cập nhật sinh viên", Toast.LENGTH_SHORT).show()

        } else {
            val newStudent = Student(
                code_student = maSV,
                name_student = tenSV, // Đổi name_class -> name_student
                birthday_student = ngaySinh,
                gender_student = gioiTinh,
                address_student = diaChi,
                id_class = selectedClassroom.id.toString(),
                name_class = selectedClassroom.name_class.toString()
            )
            viewModel.insert(newStudent)
            Toast.makeText(this, "Đã thêm sinh viên", Toast.LENGTH_SHORT).show()
        }

        finish()
    }


}