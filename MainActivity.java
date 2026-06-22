package com.example.healthsense;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class MainActivity extends AppCompatActivity
{
    // Atributos
    Button btnMedico, btnPaciente;
    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        // Linkando Layout
        btnMedico = (Button) findViewById(R.id.btnVoltar);
        btnPaciente = (Button) findViewById(R.id.btnLogin);

        btnMedico.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view)
            {
                Intent it = new Intent(MainActivity.this,
                    notworking.class);
                startActivity(it);
            }
        });
        btnPaciente.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view)
            {
                Intent it = new Intent(MainActivity.this,
                        bemVindo.class);
                startActivity(it);
            }
        });
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }
}