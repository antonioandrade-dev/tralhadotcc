package com.example.healthsense;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class notworking extends AppCompatActivity {
    Button btnVoltar:
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        btnVoltar = (Button) findViewById(R.id.btnVoltar);

        btnVoltar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent it = new Intent(notworking.this,
                                MainActivity.class);
            }
        });
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notworking);
    }
}