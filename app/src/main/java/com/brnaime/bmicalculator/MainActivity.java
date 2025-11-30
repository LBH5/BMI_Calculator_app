package com.brnaime.bmicalculator;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    private Button calculateBtn;
    private RadioButton maleBtn;
    private RadioButton femaleBtn;
    private EditText ageEditText;
    private EditText feetEditText;
    private EditText inchesEditText;
    private EditText weightEditText;
    private TextView resultText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        findViews();
        setupButtonClickListener();
    }


    private void findViews(){
        maleBtn = findViewById(R.id.radio_btn_male);
        femaleBtn = findViewById(R.id.radio_btn_female);
        ageEditText = findViewById(R.id.edit_text_age);
        feetEditText = findViewById(R.id.edit_text_feet);
        inchesEditText = findViewById(R.id.edit_text_inches);
        weightEditText = findViewById(R.id.edit_text_weight);
        calculateBtn  = findViewById(R.id.btn_calculate);
        resultText = findViewById(R.id.text_view_result);
    }
    private void setupButtonClickListener() {
        calculateBtn.setOnClickListener(v -> calculateBMI());
    }


    private void calculateBMI() {
        var age = Integer.parseInt(ageEditText.getText().toString());
        var feet = Double.parseDouble(feetEditText.getText().toString());
        var inches = Double.parseDouble(inchesEditText.getText().toString());
        var weight = Double.parseDouble(weightEditText.getText().toString());
        var fullTextResult = getFullTextResult(feet, inches, weight,age);
        resultText.setText(fullTextResult);
    }

    @NonNull
    private String getFullTextResult(double feet, double inches, double weight,int age) {
        var totalInches = (feet * 12) + inches;
        var heightInMeters =  totalInches * 0.0254;
        var bmi = weight /(heightInMeters*heightInMeters);
        var decimalFormatter = new DecimalFormat("0.00");
        var bmiStr = decimalFormatter.format(bmi);
        String fullTextResult;
        if(age >= 18){
            if (bmi < 18.5)
                fullTextResult = bmiStr + " - You are underweight!";
            else if(bmi > 25)
                fullTextResult = bmiStr + " - You are overweight!";
            else fullTextResult = bmiStr + " - You are healthy weight!";
        }else{
            if(maleBtn.isChecked())
                fullTextResult = bmiStr + " - As you are under 18, please consult " +
                        "with your doctor for the healthy range for boys";
            else if (femaleBtn.isChecked())
                fullTextResult = bmiStr + " - As you are under 18, please consult " +
                        "with your doctor for the healthy range for girls";
            else fullTextResult = bmiStr + " - As you are under 18, please consult " +
                        "with your doctor for the healthy range";
        }
        return fullTextResult;
    }
}
