package ca.maria.kiloconverter

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.EditText
import android.widget.TextView
import android.widget.Button
import kotlin.math.pow

/**
 * Maria Barba 1932567
 * Cathy Tham 1944919
 * Celine Tran 1938648
 * This app calculates the BMI by using the height in meters and weight in kilograms input by the user.
 * It outputs a recommendation based on the Singaporean BMI index according to the calculated BMI.
 */
class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        //Creates value to store user input for each field.(weight and height)
        // Then the result, recommendation and calculate button.
        val inputWeight= findViewById<EditText>(R.id.editTextWeight)
        val inputHeight= findViewById<EditText>(R.id.editTextHeight)
        val result= findViewById<TextView>(R.id.textViewResult)
        val outputRecommendation= findViewById<TextView>(R.id.textViewRecommendation)
        val calculateButton= findViewById<Button>(R.id.calculateButton)

        /*
        * Creates a click listener for the button that calculates the BMI.
        */
        calculateButton.setOnClickListener(){
            //Checks if the weight and the height are not empty.
            if(inputWeight.text.toString().isNotEmpty() && inputHeight.text.toString().isNotEmpty()){
                //then stores the weight and height input by the user.
                val inputWeightDouble=inputWeight.text.toString().toDouble()
                val inputHeightDouble=inputHeight.text.toString().toDouble()
                //Makes sure that the system will not accept weight that is more than 300kg or less than 10 kg
                //and make sure that the heights is not more than 2.2 meters or less than 0.2 meters.
                if((inputWeightDouble>300.0 || inputWeightDouble<10.0) || (inputHeightDouble>2.2 || inputHeightDouble<0.2)){
                    //Store null message when there is no input.
                    result.text = getString(R.string.null_values)
                    //Stores message for wrong values.
                    outputRecommendation.text = getString(R.string.recommendation_wrongValues)
                } else {
                    //If everything is correct then calculate the BMI.
                    val BMIResult = String.format("%.2f", inputWeightDouble / (inputHeightDouble.pow(2)))
                    //ouputs the correct result and recommendation according to the BMI.
                    result.text = BMIResult
                    outputRecommendation.text = getString(R.string.header_recommendation) + displayRecommendation(BMIResult.toDouble())
                }
            }
            //Catches errors if values are null.
            else {
                result.text = getString(R.string.null_values)
                outputRecommendation.text = getString(R.string.recommendation_nullValues)
            }
        }
    }

    //This function takes as input a double BMI and returns a string recommendation.
    fun displayRecommendation(BMIResult : Double):String{
    var bmiRec=""
    if(BMIResult<18.5) {
        bmiRec=getString(R.string.recommendation_low)
    }else if(BMIResult>18.5 && BMIResult<22.9){
        bmiRec=getString(R.string.recommendation_normal)
    }else if(BMIResult>23 && BMIResult<27.4){
        bmiRec=getString(R.string.recommendation_moderate)
    }else{
        bmiRec=getString(R.string.recommendation_high)
    }
    return bmiRec
    }
}