package com.example.studentmanagesystem

import android.content.Context
import android.app.Activity
import android.app.AlertDialog

class Notify {
    public  fun exit(context: Context) {
        val builder = AlertDialog.Builder(context)
        builder.setMessage("Bạn có muốn thoát?")
            .setTitle("Xác nhận thoát")
            .setPositiveButton("Đồng ý") { dialog, _ ->
                if (context is Activity) {
                    context.finishAffinity()
                }
            }
            .setNegativeButton("Không đồng ý") { dialog, _ ->
                dialog.dismiss()
            }
            .setCancelable(false)
            .setIcon(R.drawable.question)

        val dialog = builder.create()
        dialog.show()
    }
}
