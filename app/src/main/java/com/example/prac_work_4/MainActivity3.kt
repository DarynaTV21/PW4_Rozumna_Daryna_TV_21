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

class MainActivity3 : ComponentActivity(), View.OnClickListener {

    lateinit var btnRes : Button
    lateinit var btnBack : Button
    lateinit var uvnVal : EditText // Вхідні дані
    lateinit var ukVal : EditText
    lateinit var snoVal : EditText
    lateinit var rshVal : EditText
    lateinit var xcnVal : EditText
    lateinit var rshMinVal : EditText
    lateinit var xcMinVal : EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main3)
        btnRes = findViewById(R.id.btn_res)
        btnBack = findViewById(R.id.btn_back)
        uvnVal = findViewById(R.id.et_uvnVal)
        ukVal = findViewById(R.id.et_ukVal)
        snoVal = findViewById(R.id.et_snoVal)
        rshVal = findViewById(R.id.et_rshVal)
        xcnVal = findViewById(R.id.et_xcnVal)
        rshMinVal = findViewById(R.id.et_rshMinVal)
        xcMinVal = findViewById(R.id.et_xcMinVal)
        btnRes.setOnClickListener(this)
        btnBack.setOnClickListener(this)
    }

    @SuppressLint("SetTextI18n")
    override fun onClick(v: View?) {
        val uvnVal = uvnVal.text.toString().toDouble()
        val ukVal = ukVal.text.toString().toDouble()
        val snoVal = snoVal.text.toString().toDouble()
        val rshVal = rshVal.text.toString().toDouble()
        val xcnVal = xcnVal.text.toString().toDouble()
        val rshMinVal = rshMinVal.text.toString().toDouble()
        val xcMinVal = xcMinVal.text.toString().toDouble()

        when(v?.id){
            R.id.btn_res -> {
                // Розрахунок
                val xtVal = (ukVal * uvnVal.pow(2.0)) / (100 * snoVal)
                val xshVal = xcnVal + xtVal
                val zshVal = sqrt(rshVal.pow(2.0) + xshVal.pow(2.0))
                val xshMinVal = xcMinVal + xtVal
                val zshMinVal = sqrt(rshMinVal.pow(2.0) + xshMinVal.pow(2.0))
                val sqrt3 = sqrt(3.0)
                val ish3Val = (uvnVal * 1000) / (sqrt3 * zshVal)
                val ish2Val = ish3Val * (sqrt3 / 2)
                val ish3MinVal = (uvnVal * 1000) / (sqrt3 * zshMinVal)
                val ish2MinVal = ish3MinVal * (sqrt3 / 2)

                fun Double.round(decimals: Int): Double {
                    return "%.${decimals}f".format(this).toDouble()
                }

                val resultText = """
                    
                    Реактивний опір силового трансформатора = ${xtVal.round(2)} 
                    Опори в нормальному режимі: Z = ${zshVal.round(2)} X = ${xshVal.round(2)}
                    Опори в мінімальному режимі: Z = ${zshMinVal.round(2)} X = ${xshMinVal.round(2)}
                    Струми в нормальному режимі: I(3) = ${ish3Val.round(2)} I(2) = ${ish2Val.round(2)}
                    Струми в мінімальному режимі: I(3) = ${ish3MinVal.round(2)} I(2) = ${ish2MinVal.round(2)}
       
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
