package com.yakin.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(28, 48, 28, 24)
            setBackgroundColor(Color.rgb(247, 249, 252))
        }
        val title = TextView(this).apply {
            text = "YAKIN"
            textSize = 34f
            setTextColor(Color.rgb(35, 83, 170))
            gravity = Gravity.CENTER
        }
        val subtitle = TextView(this).apply {
            text = "Ýakynlaryň bilen habarlaş"
            textSize = 18f
            gravity = Gravity.CENTER
            setPadding(0, 12, 0, 28)
        }
        val phone = EditText(this).apply { hint = "Telefon belgisi ýa-da e-mail" }
        val pass = EditText(this).apply { hint = "Parol"; inputType = 129 }
        val login = Button(this).apply { text = "Dowam et" }
        val note = TextView(this).apply {
            text = "Ilkinji synag görnüşi. Hakyky habarlaşma, hasaba alyş we jaň hyzmatlary entek birikdirilmedi."
            textSize = 13f
            setPadding(0, 24, 0, 0)
        }
        root.addView(title)
        root.addView(subtitle)
        root.addView(phone)
        root.addView(pass)
        root.addView(login)
        root.addView(note)
        login.setOnClickListener {
            Toast.makeText(this, "YAKIN synag görnüşi açyk", Toast.LENGTH_SHORT).show()
        }
        setContentView(root)
    }
}
