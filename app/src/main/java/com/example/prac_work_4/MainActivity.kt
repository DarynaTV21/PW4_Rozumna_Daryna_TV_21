package com.example.prac_work_4

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import androidx.activity.ComponentActivity
import kotlin.math.sqrt

class MainActivity : ComponentActivity(), View.OnClickListener {

    lateinit var btnRes : Button
    lateinit var btnBack : Button
    lateinit var ikVal : EditText // Вхідні дані Струм КЗ
    lateinit var smVal : EditText // Розрахункове навантаження
    lateinit var tPhiVal : EditText // Фіктивний час вимикання струму КЗ

    val nominalTension = 10
    val currentDensity = 1.4
    val ctVal = 92


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        btnRes = findViewById(R.id.btn_res)
        btnBack = findViewById(R.id.btn_back)
        ikVal = findViewById(R.id.et_IkVal)
        smVal = findViewById(R.id.et_SmVal)
        tPhiVal = findViewById(R.id.et_tPhiVal)
        btnRes.setOnClickListener(this)
        btnBack.setOnClickListener(this)
    }

    @SuppressLint("SetTextI18n")
    override fun onClick(v: View?) {
        val ikVal = ikVal.text.toString().toDouble()
        val smVal = smVal.text.toString().toDouble()
        val tPhiVal = tPhiVal.text.toString().toDouble()

        when(v?.id){
            R.id.btn_res -> {
                // Розрахунок формул
                val imVal = (smVal / 2) / (sqrt(3.0) * nominalTension)
                val imPaVal = 2 * imVal
                val sekVal = imVal / currentDensity
                val sMinVal = (ikVal * (sqrt(tPhiVal))) / ctVal

                fun Double.round(decimals: Int): Double {
                    return "%.${decimals}f".format(this).toDouble()
                }

                val resultText = """
                    Розрахунковий струм для нормального режиму = ${imVal.round(3)}
                    Розрахунковий струм для післяаварійного режиму = ${imPaVal.round(3)}
                    Економічний переріз = ${sekVal.round(3)}
                    Кабель: ААБ 10 3×25
                    Термічна стійкість кабелю до дії струмів КЗ = ${sMinVal.round(3)}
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
