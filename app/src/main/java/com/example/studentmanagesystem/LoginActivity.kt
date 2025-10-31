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
import com.example.studentmanagesystem.ui.login.LoginViewModel

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: LoginBinding
    private lateinit var viewModel: LoginViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = LoginBinding.inflate(layoutInflater)

        setContentView(binding.root)
        viewModel = ViewModelProvider(this).get(LoginViewModel::class.java)

        viewModel.loginResult.observe(this) { isSuccess ->
            if (isSuccess) {
                handleLoginSuccess()
            } else {
                handleLoginFailure()
            }
        }
        binding.btnLogin.setOnClickListener {
            val username = binding.edtUsername.text.toString()
            val password = binding.edtPassword.text.toString()
            if (username.isNotEmpty() && password.isNotEmpty()) {
                viewModel.onLoginClicked(username, password)
            } else {
                Toast.makeText(this, "Vui lòng nhập đủ thông tin", Toast.LENGTH_LONG).show()
            }

        }

        binding.btnClose.setOnClickListener {
            val notifier = Notify()
            notifier.exit(this)

        }
    }

    private fun handleLoginSuccess() {
        Toast.makeText(this, "Đăng nhập thành công!", Toast.LENGTH_SHORT).show()
        var intent = Intent(this, MainActivity::class.java)
        startActivity(intent)

    }

    private fun handleLoginFailure() {
        Toast.makeText(this, "Sai tài khoản hoặc mật khẩu", Toast.LENGTH_SHORT).show()
    }
}