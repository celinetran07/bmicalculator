package ca.maria.kiloconverter

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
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
            val inputWeightDouble=inputWeight.text.toString().toDouble()
            val inputHeightDouble=inputHeight.text.toString().toDouble()

            //The system should not accept weights more than 300kg or less than 10 kg
            //The system should not accept heights more than 2.2 meters or less than 0.2 meters.
            if(inputWeight.text.toString().isNotEmpty() && inputHeight.text.toString().isNotEmpty()){
                if(inputWeightDouble>300 && inputWeightDouble<10){
                    inputWeight.error = ("Weigth is incorrect.")
                }
                if(inputHeightDouble>2.2 && inputHeightDouble<0.2){
                    inputWeight.error = ("Heigth is incorrect.")

                }
                else {
                    val BMIResult = String.format("%.2f", inputWeightDouble / (inputHeightDouble.pow(2)))
                    result.text = BMIResult
                    outputRecommendation.text = "According to the Singaporean health risk analysis : ${displayRecommendation(BMIResult.toDouble())}"
                    //resultView.visibility= VISISBLE
                }
            }
            else {
                inputWeight.error = ("Weigth can't be 0kg.")
                inputWeight.error = ("Heigth can't be 0m.")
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