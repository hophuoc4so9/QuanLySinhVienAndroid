package com.example.studentmanagesystem.ui.student

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.TextView
import com.example.studentmanagesystem.R
import com.example.studentmanagesystem.data.entity.Student

class StudentAdapter(context: Context, resource: Int, objects: List<Student>) :
    ArrayAdapter<Student>(context, resource, objects) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.dssinhvien_item, parent, false)

        val student = getItem(position)

        val ivAvatar = view.findViewById<ImageView>(R.id.ivAvatar)
        val tvTenLop = view.findViewById<TextView>(R.id.tvTenLop)
        val tvMaSV = view.findViewById<TextView>(R.id.tvMaSV)
        val tvTenSV = view.findViewById<TextView>(R.id.tvTenSV)
        val tvNgaySinh = view.findViewById<TextView>(R.id.tvNgaySinh)
        val tvGioiTinh = view.findViewById<TextView>(R.id.tvGioiTinh)
        val tvThongTinThem = view.findViewById<TextView>(R.id.tvThongTinThem)

        if (student != null) {
            tvTenLop.text = student.name_class
            tvMaSV.text = student.code_student
            tvTenSV.text = student.name_student
            tvNgaySinh.text = student.birthday_student
            tvGioiTinh.text = student.gender_student
            tvThongTinThem.text = student.address_student

            ivAvatar.setImageResource(R.drawable.ic_student)

        }

        return view
    }
}