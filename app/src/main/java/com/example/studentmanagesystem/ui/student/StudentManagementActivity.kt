package com.example.studentmanagesystem.ui.student

import android.app.Activity
import android.app.AlertDialog
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.ContextMenu
import android.view.MenuItem
import android.view.View
import android.widget.AdapterView
import android.widget.Toast
// 1. Phải import AppCompatActivity
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.studentmanagesystem.Notify
import com.example.studentmanagesystem.databinding.DssinhvienBinding
// Xóa import ComponentActivity
// import androidx.activity.ComponentActivity
import com.example.studentmanagesystem.databinding.LoginBinding
import com.example.studentmanagesystem.databinding.MainBinding
import com.example.studentmanagesystem.ui.login.LoginViewModel
import  com.example.studentmanagesystem.R
import com.example.studentmanagesystem.ui.classroom.UpdateClassActivity

class StudentManagementActivity : AppCompatActivity() {

    private lateinit var binding: DssinhvienBinding
    private lateinit var viewModel: StudentManagementViewModel
    private lateinit var adapter: StudentAdapter



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = DssinhvienBinding.inflate(layoutInflater)

        setContentView(binding.root)
        viewModel = ViewModelProvider(this).get(StudentManagementViewModel::class.java)
        adapter = StudentAdapter(this, R.layout.dslophoc_item, ArrayList())
        binding.listViewSinhVien.adapter = adapter
        viewModel.allsv.observe(this)
        {
                ds->
            adapter.clear()
            adapter.addAll(ds)
            adapter.notifyDataSetChanged()
        }
        registerForContextMenu(binding.listViewSinhVien)
        binding.btnAddSinhVien.setOnClickListener {
            val intent = Intent(this, UpdateStudentActivity::class.java)
            intent.putExtra("id_Student", -1)
            startActivity(intent)
        }

    }
    override fun onCreateContextMenu(
        menu: ContextMenu,
        v: View,
        menuInfo: ContextMenu.ContextMenuInfo?
    ) {
        super.onCreateContextMenu(menu, v, menuInfo)

        menuInflater.inflate(R.menu.menusv, menu)


    }
    override fun onContextItemSelected(item: MenuItem): Boolean {

        val info = item.menuInfo as AdapterView.AdapterContextMenuInfo
        val position = info.position
        val selectedClass = adapter.getItem(position)

        return when (item.itemId) {
            R.id.action_edit_student -> {
                val intent = Intent(this, UpdateStudentActivity::class.java)
                intent.putExtra("id_Student", selectedClass?.id_student ?: -1)
                startActivity(intent)
                true
            }
            R.id.action_exit_student -> {
                true
            }
            R.id.action_delete_student -> {
                if (selectedClass != null) {
                    AlertDialog.Builder(this)
                        .setTitle("Xác nhận xóa")
                        .setMessage("Bạn có chắc muốn xóa sinh viên '${selectedClass.name_student}' không?")
                        .setPositiveButton("Xóa") { _, _ ->
                            viewModel.delete(selectedClass)
                            Toast.makeText(this, "Đã xóa sinh viên: ${selectedClass.name_student}", Toast.LENGTH_SHORT).show()
                        }
                        .setNegativeButton("Hủy", null)
                        .show()
                }
                true
            }
            else -> super.onContextItemSelected(item)
        }
    }

}