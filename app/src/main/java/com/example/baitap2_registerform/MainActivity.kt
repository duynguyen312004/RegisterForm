package com.example.baitap2_registerform

import android.app.DatePickerDialog
import android.graphics.drawable.Drawable
import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.example.baitap2_registerform.databinding.ActivityMainBinding
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private var defaultEditTextBg: Drawable? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        defaultEditTextBg = binding.etFirstName.background

        setupDatePicker()
        setupRegisterButton()
    }

    // 🗓️ Dùng DatePickerDialog thay vì CalendarView
    private fun setupDatePicker() {
        binding.btnSelectDate.setOnClickListener {
            val calendar = Calendar.getInstance()
            val year = calendar.get(Calendar.YEAR)
            val month = calendar.get(Calendar.MONTH)
            val day = calendar.get(Calendar.DAY_OF_MONTH)

            val datePicker = DatePickerDialog(
                this,
                { _, y, m, d ->
                    val selectedDate = "%02d/%02d/%d".format(d, m + 1, y)
                    binding.etBirthday.setText(selectedDate)
                    resetErrorView(binding.etBirthday)
                },
                year, month, day
            )
            datePicker.show()
        }
    }

    // 🧾 Nút Register
    private fun setupRegisterButton() {
        binding.btnRegister.setOnClickListener {
            if (validateForm()) {
                Toast.makeText(this, "Register Successful!", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Please fill in all required fields.", Toast.LENGTH_LONG).show()
            }
        }
    }

    // ✅ Kiểm tra form
    private fun validateForm(): Boolean {
        var isValid = true

        resetErrorView(binding.etFirstName)
        resetErrorView(binding.etLastName)
        resetErrorView(binding.rgGender)
        resetErrorView(binding.etBirthday)
        resetErrorView(binding.etAddress)
        resetErrorView(binding.etEmail)
        binding.cbTerms.error = null

        if (binding.etFirstName.text.isNullOrEmpty()) {
            setErrorView(binding.etFirstName)
            isValid = false
        }

        if (binding.etLastName.text.isNullOrEmpty()) {
            setErrorView(binding.etLastName)
            isValid = false
        }

        if (binding.rgGender.checkedRadioButtonId == -1) {
            setErrorView(binding.rgGender)
            isValid = false
        }

        if (binding.etBirthday.text.isNullOrEmpty()) {
            setErrorView(binding.etBirthday)
            isValid = false
        }

        if (binding.etAddress.text.isNullOrEmpty()) {
            setErrorView(binding.etAddress)
            isValid = false
        }

        if (binding.etEmail.text.isNullOrEmpty()) {
            setErrorView(binding.etEmail)
            isValid = false
        } else if (!android.util.Patterns.EMAIL_ADDRESS.matcher(binding.etEmail.text.toString()).matches()) {
            setErrorView(binding.etEmail, "Invalid Email Format")
            isValid = false
        }

        if (!binding.cbTerms.isChecked) {
            binding.cbTerms.error = "You must agree to the terms"
            isValid = false
        }

        return isValid
    }

    private fun setErrorView(view: View, message: String? = null) {
        val errorBackground = ContextCompat.getDrawable(this, R.drawable.edittext_background_error)
        when (view) {
            is EditText -> {
                view.background = errorBackground
                view.error = message
            }
            is RadioGroup -> {
                val errorColor = ContextCompat.getColor(this, R.color.error_border)
                binding.rbMale.setTextColor(errorColor)
                binding.rbFemale.setTextColor(errorColor)
            }
        }
    }

    private fun resetErrorView(view: View) {
        when (view) {
            is EditText -> {
                view.background = defaultEditTextBg
                view.error = null
            }
            is RadioGroup -> {
                val defaultColor = ContextCompat.getColor(this, R.color.text_color_primary)
                binding.rbMale.setTextColor(defaultColor)
                binding.rbFemale.setTextColor(defaultColor)
            }
        }
    }
}
