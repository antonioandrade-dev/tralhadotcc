package com.example.healthsense;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class bemVindo extends AppCompatActivity
{
    //Atributos
    Button btnCadastrar, btnLogin;
    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        //Linkando layout
        btnCadastrar = (Button) findViewById(R.id.btnVoltar);
        btnLogin = (Button) findViewById(R.id.btnLogin);

        btnCadastrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view)
            {
                Intent it = new Intent(bemVindo.this,
                                Cadastro.class);
                startActivity(it);
            }
        });
        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view)
            {
                Intent it = new Intent(bemVindo.this,
                        login.class);
                startActivity(it);
            }
        });
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bem_vindo);
    }
}