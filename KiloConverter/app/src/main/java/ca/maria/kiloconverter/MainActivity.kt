package ca.maria.kiloconverter

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.EditText
import android.widget.TextView
import android.widget.Button
import kotlin.math.pow
import android.view.View.VISIBLE
import android.widget.LinearLayout
import androidx.constraintlayout.widget.ConstraintSet


class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)



        val inputWeight= findViewById<EditText>(R.id.editTextWeight)
        val inputHeight= findViewById<EditText>(R.id.editTextHeight)
        val result= findViewById<TextView>(R.id.textViewResult)
        //val resultView:=findViewById<ConstraintSet>(R.id.textViewResult)
        val outputRecommendation= findViewById<TextView>(R.id.textViewRecommendation)

        val calculateButton= findViewById<Button>(R.id.calculateButton)

        calculateButton.setOnClickListener(){
            //val inputWeightDouble=inputWeight.text.toString().toDouble()
            //val inputHeightDouble=inputHeight.text.toString().toDouble()

            //The system should not accept weights more than 300kg or less than 10 kg
            //The system should not accept heights more than 2.2 meters or less than 0.2 meters.

            var weightTotal=0.0
            var heightTotal=0.0



            if(inputWeight.text.toString().isNotEmpty() && inputHeight.text.toString().isNotEmpty()){
                val inputWeightDouble=inputWeight.text.toString().toDouble()
                val inputHeightDouble=inputHeight.text.toString().toDouble()
                println("weight is $inputWeightDouble")
                println("height is $inputHeightDouble")

                if((inputWeightDouble>300.0 || inputWeightDouble<10.0) || (inputHeightDouble>2.2 || inputHeightDouble<0.2)){
                    result.text = "NULL"
                    outputRecommendation.text = "Incorrect weight or height."
                } else {
                    val BMIResult = String.format("%.2f", inputWeightDouble / (inputHeightDouble.pow(2)))
                    result.text = BMIResult
                    outputRecommendation.text = "According to the Singaporean health risk analysis : ${displayRecommendation(BMIResult.toDouble())}"

                }
            }
            else {
                result.text = "NULL"
                outputRecommendation.text = "Values cannot be zero."
            }


        }

    }


    fun displayRecommendation(BMIResult : Double):String{
    var bmiRec=""
    if(BMIResult<18.5) {
        bmiRec="Possible nutritional deficiency and osteoporosis."
    }else if(BMIResult>18.5 && BMIResult<22.9){
        bmiRec="Low risk (healthy range)."
    }else if(BMIResult>23 && BMIResult<27.4){
        bmiRec="Moderate risk of developing heart disease, high blood pressure, stroke, diabetes mellitus."
    }else{
        bmiRec="High risk of developing heart disease, high blood pressure, stroke, diabetes mellitus. Metabolic Syndrome."
    }
    return bmiRec
    }

}