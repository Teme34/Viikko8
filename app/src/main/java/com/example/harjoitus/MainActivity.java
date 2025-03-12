package com.example.harjoitus;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.view.View.OnClickListener;
import android.widget.Button;

public class MainActivity extends AppCompatActivity {

    private EditText textInput;
    private TextView textOutput;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        textInput = findViewById(R.id.EuroInput);
        textOutput = findViewById(R.id.ResultText);

        Button usdButton = (Button) findViewById(R.id.USDButton);
        // Creates a listener object Source: developer.android.com
        usdButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                convert(1.05, "$");
            }
        });

        Button gdpButton = (Button) findViewById(R.id.GDPButton);
        gdpButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                convert(0.83, "£");
            }
        });

    }

    public void convert(double rate, String symbol) {
        String inputText = textInput.getText().toString();
        double euro = Double.parseDouble(inputText);
        double newRate = euro * rate;
        String printFormat = String.format("%s%.2f", symbol, newRate);
        textOutput.setText(printFormat);
        }


}