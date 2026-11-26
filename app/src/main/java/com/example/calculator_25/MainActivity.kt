package com.example.calculator_25

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    //ประกาศตัวแปร
    private lateinit var display: TextView //แสดงผลตัวเลข/แสดงผลลัพธ์
    private var current = "" //ค่าปัจจุบันที่กำลังพิมพ์
    private var operator = "" //เครื่องหมายที่เราเลือก (+,-,*,/)
    private var fistNumber = 0.0 //ตัวเลขแรก
    private var secondNumber = 0.0 //ตัวเลขที่ 2
    private var result = 0.0
    private var isNewOperation = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        //เชื่อม display เข้ากับ layout
        display = findViewById(R.id.txtDisplay)

        //ตัวแปรเก็บตัวเลข
        val numberButton = listOf(
            R.id.btnZero,
            R.id.btnOne,
            R.id.btnTwo,
            R.id.btnThree,
            R.id.btnFour,
            R.id.btnFive,
            R.id.btnSix,
            R.id.btnSeven,
            R.id.btnEight,
            R.id.btnNine,
        )
        //กำหนด Event ให้กับตัวเลขของปุ่ม
        for (id in numberButton){
            findViewById<Button>(id).setOnClickListener {
                numberClicked((it as Button).text.toString())
            }
        }

        //ปุ่มเครื่องหมายพื้นฐาน
        findViewById<Button>(R.id.btnPlus).setOnClickListener { operatorClicked("+") }
        findViewById<Button>(R.id.btnMinus).setOnClickListener { operatorClicked("-") }
        findViewById<Button>(R.id.btnMultiply).setOnClickListener { operatorClicked("*") }
        findViewById<Button>(R.id.btnDiv).setOnClickListener { operatorClicked("/") }
        findViewById<Button>(R.id.btnMod).setOnClickListener { operatorClicked("%") }

        //ปุ่มเครื่องหมายพิเศษ
        findViewById<Button>(R.id.btnEqual).setOnClickListener { calculateResult() }
        findViewById<Button>(R.id.btnClear).setOnClickListener { clearAll() }
        findViewById<Button>(R.id.btnPoint).setOnClickListener { addPoint() }
        findViewById<Button>(R.id.btnPM).setOnClickListener { togglePM() }
        findViewById<Button>(R.id.btnDelete).setOnClickListener { backSpace() }
    }
    //เมื่อกดปุ่มตัวเลข
    private fun numberClicked(value: String){
        if (isNewOperation){ //ถ้าเป็นการเริ่มใหม่ ให้ทำการล้างหน้าจอก่อน
            display.text = ""
            isNewOperation = false
        }
        current += value //เพิ่มค่าตัวเลขที่ต่อท้าย
        display.text = current //ให้แสดงค่าบนหน้าจอ
    }
    //เมื่อกดเครื่องหมาย
    private fun operatorClicked(op: String){
        if (current.isNotEmpty()){ //ต้องมีตัวเลขก่อน ถึงจะเลือกเครื่องหมายได้
            fistNumber = current.toDouble()
            operator = op
            current = "" //เคลียร์หน้าจอเพื่อรอรับตัวเลขถัดไป
        }
    }
    //เมื่อกดปุ่ม เท่ากับ (คำนวณ)
    private fun calculateResult(){
        if (current.isNotEmpty()){
            secondNumber = current.toDouble()
            result = when (operator){
                "+" -> fistNumber + secondNumber
                "-" -> fistNumber - secondNumber
                "*" -> fistNumber * secondNumber
                "/" -> if (secondNumber != 0.0) fistNumber / secondNumber else Double.NaN
                "%" -> if (secondNumber != 0.0) fistNumber % secondNumber else Double.NaN
                else -> 0.0
            }
            //ถ้าหารด้วย 0 แสดงข้อความว่า Error "Can not divine by zero"
            display.text = if (result.isNaN()) "can not divide by zero" else result.toString()
            current = result.toString()
            isNewOperation = true
        }
    }
    //เมื่อต้องการเคลียร์ข้อมูล
    private fun clearAll(){
        current = ""
        operator = ""
        fistNumber = 0.0
        secondNumber = 0.0
        result = 0.0
        display.text = "0"
        isNewOperation = true
    }
    //เพิ่มจุดทศนิยมในชุดตัวเลข
    private fun addPoint(){
        if (!current.contains(".")){
            if (current.isEmpty()) current = "0"
            current += "."
            display.text = current
        }
    }
    //ปุ่มเปลี่ยนเครื่องหมาย (+) -> (-), (-) -> (+)
    private fun togglePM(){
        if (current.isNotEmpty() && current != "0"){
            current = if (current.startsWith("-")){
                current.substring(1)
            } else {
                "-$current"
            }
            display.text = current
        }
    }
    //ปุ่มลบทีละตัว
    private fun backSpace(){
        if (isNewOperation) return //ถ้าจอกำลังแสดงผลลัพธ์ จะไม่ให้ทำการลบทีละตัว

        if (current.isNotEmpty()){
            current = current.dropLast(1) //ตัดตัวสุดท้ายออก ทีละ 1 ตัว

            if (current == "-" || current.isEmpty()){
                current = ""
                display.text = "0"
            } else {
                display.text = current
            }
        }
    }
}