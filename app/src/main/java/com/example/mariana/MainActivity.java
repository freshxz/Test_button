package com.example.mariana;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private int contador = 0;
    private TextView textContador;
    private Button buttonMais;
    private Button buttonMenos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        textContador = findViewById((R.id.textContador));
        buttonMais = findViewById(R.id.buttonMais);
        buttonMenos = findViewById(R.id.buttonMenos);
        textContador.setText(String.valueOf(this.getContador()));
    }

    public Integer getContador() {
        return this.contador;

    }

    public void adicionar(View view) {
        this.contador++;
        textContador.setText(String.valueOf(this.getContador()));
    }

    public void subtrair(View view) {
        this.contador--;
        textContador.setText(String.valueOf(this.getContador()));
    }

}