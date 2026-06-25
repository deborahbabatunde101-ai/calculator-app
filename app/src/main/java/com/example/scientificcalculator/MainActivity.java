package com.example.scientificcalculator;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText num1, num2;
    TextView result;

    Button add, sub, mul, div, sin, cos, tan, sqrt;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        Toast.makeText(this,"onCreate()",Toast.LENGTH_SHORT).show();

        num1 = findViewById(R.id.num1);
        num2 = findViewById(R.id.num2);

        result = findViewById(R.id.result);

        add = findViewById(R.id.add);
        sub = findViewById(R.id.sub);
        mul = findViewById(R.id.mul);
        div = findViewById(R.id.div);

        sin = findViewById(R.id.sin);
        cos = findViewById(R.id.cos);
        tan = findViewById(R.id.tan);
        sqrt = findViewById(R.id.sqrt);

        add.setOnClickListener(v -> {

            double a = Double.parseDouble(num1.getText().toString());
            double b = Double.parseDouble(num2.getText().toString());

            result.setText("Answer = " + (a+b));

        });

        sub.setOnClickListener(v -> {

            double a = Double.parseDouble(num1.getText().toString());
            double b = Double.parseDouble(num2.getText().toString());

            result.setText("Answer = " + (a-b));

        });

        mul.setOnClickListener(v -> {

            double a = Double.parseDouble(num1.getText().toString());
            double b = Double.parseDouble(num2.getText().toString());

            result.setText("Answer = " + (a*b));

        });

        div.setOnClickListener(v -> {

            double a = Double.parseDouble(num1.getText().toString());
            double b = Double.parseDouble(num2.getText().toString());

            if(b==0){
                result.setText("Cannot divide by zero");
            }else{
                result.setText("Answer = "+(a/b));
            }

        });

        sin.setOnClickListener(v -> {

            double a = Double.parseDouble(num1.getText().toString());

            result.setText("Sin = "+Math.sin(Math.toRadians(a)));

        });

        cos.setOnClickListener(v -> {

            double a = Double.parseDouble(num1.getText().toString());

            result.setText("Cos = "+Math.cos(Math.toRadians(a)));

        });

        tan.setOnClickListener(v -> {

            double a = Double.parseDouble(num1.getText().toString());

            result.setText("Tan = "+Math.tan(Math.toRadians(a)));

        });

        sqrt.setOnClickListener(v -> {

            double a = Double.parseDouble(num1.getText().toString());

            result.setText("√ = "+Math.sqrt(a));

        });

    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.d("LifeCycle","onStart");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d("LifeCycle","onResume");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d("LifeCycle","onPause");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d("LifeCycle","onStop");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d("LifeCycle","onDestroy");
    }
}