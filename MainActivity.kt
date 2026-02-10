package com.vlasenko.myapplicationforlabs

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.text.InputType
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        var loginByEmail: Boolean = true
        var errorCather = 0
        super.onCreate(savedInstanceState)
        setContentView(R.layout.registration)
        val buttonRegistration = findViewById<Button>(R.id.Registration_button)
        val buttonEmail = findViewById<Button>(R.id.TypeofRegistrationEmail)
        val buttonPhone = findViewById<Button>(R.id.TypeofRegistrationPhone)
        val enterLogin = findViewById<EditText>(R.id.LoginField)
        val enterPassword = findViewById<EditText>(R.id.NewPasswordField)
        val enterPasswordCheck = findViewById<EditText>(R.id.PasswordAgain)


        buttonEmail.setOnClickListener() {
            buttonEmail.setTextColor(resources.getColor(android.R.color.system_accent2_700))
            enterLogin.inputType = InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS
            enterLogin.hint = "Введите почту..."
        }

        buttonPhone.setOnClickListener() {
            buttonPhone.setTextColor(resources.getColor(android.R.color.system_accent2_700))
            enterLogin.inputType = InputType.TYPE_CLASS_NUMBER
            enterLogin.hint = "Введите номер телефона..."
            loginByEmail = false
        }

        buttonRegistration.setOnClickListener() {
            val myLogin = enterLogin.text.toString()
            val myPassword = enterPassword.text.toString()
            val myPasswordCheck = enterPasswordCheck.text.toString()
            if (loginByEmail) {
                if(!(myLogin.contains("@"))) {
                    Toast.makeText(this,"Неверный адрес почты",Toast.LENGTH_LONG).show()
                    errorCather++
                }
            }
            else {
                if(!(myLogin.contains("+"))) {
                    Toast.makeText(this,"Неверный номер телефона",Toast.LENGTH_LONG).show()
                    errorCather++
                }
            }

            if (myPassword.length < 8) {
                Toast.makeText(this,"Слишком короткий пароль",Toast.LENGTH_LONG).show()
                errorCather++
            }

            if (myPassword != myPasswordCheck) {
                Toast.makeText(this,"Неверно повторён пароль",Toast.LENGTH_LONG).show()
                errorCather++
            }

            if ( errorCather == 0) {
                Toast.makeText(this,"Успешная регистрация!",Toast.LENGTH_LONG).show()
            }






    }
}