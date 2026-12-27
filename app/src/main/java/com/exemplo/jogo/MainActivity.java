package com.exemplo.jogo;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.ImageView;

public class MainActivity extends AppCompatActivity {

    ImageView soldado;
    ImageView lobo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        soldado = findViewById(R.id.soldado);
        lobo = findViewById(R.id.lobo);

        // Tela parada
        soldado.setImageResource(R.drawable.soldado_parado);
        lobo.setImageResource(R.drawable.lobo_parado);
    }
}
