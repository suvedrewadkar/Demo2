package com.example.demo2;

import android.content.res.Resources;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Resources resources;
    int oneValue;
    int[] rollNumber;
    String username,city;
    String[] studentNames,colors;
    int blueValue;

    TextView txtWelcome,txtBatch;
    EditText edtEnterName,edtCity;
    Button btnSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        resources = getResources();

        oneValue = resources.getInteger(R.integer.one);
        rollNumber = resources.getIntArray(R.array.roll_numbers);
        username = resources.getString(R.string.username);
        city = resources.getString(R.string.city);
        studentNames = resources.getStringArray(R.array.student_names);
        blueValue = resources.getColor(R.color.blue);
        colors = resources.getStringArray(R.array.colors);

        for (int i = 0; i < rollNumber.length-1; i++) {

            Log.e("Roll Number: ",""+rollNumber[i]);
        }

        //For each loop
        for (String name:studentNames) {
            Log.e("Student name:",name);
        }

        for (String color:colors) {
            Log.e("colors:",color);
        }

        Log.e("oneValue : "," "+oneValue);
        Log.e("username : "," "+username);
        Log.e("city : "," "+city);
        Log.e("blueValue : "," "+blueValue);


        setContentView(R.layout.activity_main);

        txtWelcome = findViewById(R.id.txtWelcome);
        txtBatch = findViewById(R.id.txtAndroidBatch);
        edtEnterName= findViewById(R.id.edtEnterName);
        edtCity = findViewById(R.id.edtCity);
        btnSubmit = findViewById(R.id.btnSubmit);

        btnSubmit.setOnClickListener(new btnClicked());

    }

    public class btnClicked implements View.OnClickListener{

        @Override
        public void onClick(View v) {
//            Log.e("city name : ", "" + edtCity.getText());
//            Log.e("onClick method : ","" + v);
            txtWelcome.setText("Welcome  " + edtEnterName.getText().toString());
        }
    }
}