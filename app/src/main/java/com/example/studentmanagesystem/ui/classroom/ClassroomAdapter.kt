package com.example.studentmanagesystem.ui.classroom

import android.content.Context
import com.example.studentmanagesystem.data.entity.Classroom
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.TextView
import com.example.studentmanagesystem.R

class ClassroomAdapter (context: Context, resource: Int, objects: List<Classroom>) :
    ArrayAdapter<Classroom>(context, resource, objects) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.dslophoc_item, parent, false)

        val lopHoc = getItem(position)

        val tvMaLop = view.findViewById<TextView>(R.id.tvMaLop)
        val tvTenLop = view.findViewById<TextView>(R.id.tvTenLop)
        val tvSiSo = view.findViewById<TextView>(R.id.tvSiSo)

        if (lopHoc != null) {
            tvMaLop.text = lopHoc.code_class
            tvTenLop.text = lopHoc.name_class
            tvSiSo.text = lopHoc.class_number.toString()
        }

        return view
    }
}