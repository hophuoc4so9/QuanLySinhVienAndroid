package com.example.studentmanagesystem.ui.classroom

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
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.studentmanagesystem.Notify
import com.example.studentmanagesystem.databinding.DslophocBinding

import com.example.studentmanagesystem.databinding.LoginBinding
import com.example.studentmanagesystem.databinding.MainBinding
import com.example.studentmanagesystem.ui.login.LoginViewModel
import com.example.studentmanagesystem.R
class ClassManagementActivity : AppCompatActivity() {

    private lateinit var binding: DslophocBinding
    private lateinit var viewModel: ClassManagementViewModel
    private lateinit var adapter: ClassroomAdapter


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = DslophocBinding.inflate(layoutInflater)

        setContentView(binding.root)

        viewModel = ViewModelProvider(this).get(ClassManagementViewModel::class.java)

        adapter = ClassroomAdapter(this, R.layout.dslophoc_item, ArrayList())
        binding.listViewLopHoc.adapter = adapter

        viewModel.allLopHoc.observe(this)
        {
            ds->
            adapter.clear()
            adapter.addAll(ds)
            adapter.notifyDataSetChanged()
        }
        registerForContextMenu(binding.listViewLopHoc)

        binding.btnAddClass.setOnClickListener {
            val intent = Intent(this, UpdateClassActivity::class.java)
            intent.putExtra("ClassId", -1)
            startActivity(intent)
        }

    }
    override fun onCreateContextMenu(
        menu: ContextMenu,
        v: View,
        menuInfo: ContextMenu.ContextMenuInfo?
    ) {
        super.onCreateContextMenu(menu, v, menuInfo)

        menuInflater.inflate(R.menu.menuclass, menu)


    }
    override fun onContextItemSelected(item: MenuItem): Boolean {

        val info = item.menuInfo as AdapterView.AdapterContextMenuInfo
        val position = info.position
        val selectedClass = adapter.getItem(position)

        return when (item.itemId) {
            R.id.action_edit_class -> {
                    val intent = Intent(this, UpdateClassActivity::class.java)
                    intent.putExtra("ClassId", selectedClass?.id ?: -1)
                    startActivity(intent)
                true
            }
            R.id.action_add_class -> {



                true
            }
            R.id.action_delete_class -> {
                if (selectedClass != null) {
                    AlertDialog.Builder(this)
                        .setTitle("Xác nhận xóa")
                        .setMessage("Bạn có chắc muốn xóa lớp '${selectedClass.name_class}' không?")
                        .setPositiveButton("Xóa") { _, _ ->
                            viewModel.delete(selectedClass)
                            Toast.makeText(this, "Đã xóa lớp: ${selectedClass.name_class}", Toast.LENGTH_SHORT).show()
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