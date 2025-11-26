package com.example.prac_work_4

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import androidx.activity.ComponentActivity
import kotlin.math.pow
import kotlin.math.sqrt

class MainActivity2 : ComponentActivity(), View.OnClickListener {

    lateinit var btnRes : Button
    lateinit var btnBack : Button
    lateinit var kzPower : EditText // Вхідні дані Hg

    val unsVal = 10.5
    val ukPercVal = 10.5
    val snVal = 6.3

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main2)
        btnRes = findViewById(R.id.btn_res)
        btnBack = findViewById(R.id.btn_back)
        kzPower = findViewById(R.id.et_kzPower)
        btnRes.setOnClickListener(this)
        btnBack.setOnClickListener(this)
    }

    @SuppressLint("SetTextI18n")
    override fun onClick(v: View?) {
        val kzPower = kzPower.text.toString().toDouble()

        when(v?.id){
            R.id.btn_res -> {
                // Розрахунок
                val sumXVal = (unsVal.pow(2.0)) / kzPower + (ukPercVal / 100) * ((unsVal.pow(2.0)) / snVal)
                val ipVal = unsVal / (sqrt(3.0) * sumXVal)

                fun Double.round(decimals: Int): Double {
                    return "%.${decimals}f".format(this).toDouble()
                }

                val resultText = """
                    
                    Сумарний опір для точки К1 = ${sumXVal.round(2)} 
                    Початкове діюче значення струму трифазного КЗ = ${ipVal.round(2)} 
              
                """.trimIndent()
                val intent = Intent(this, ResultActivity::class.java)
                intent.putExtra("RESULT_TEXT", resultText)
                startActivity(intent)
            }
            R.id.btn_back -> {
                val intent = Intent(this, HomePage::class.java)
                startActivity(intent)
                finish()
            }
        }
    }
}
