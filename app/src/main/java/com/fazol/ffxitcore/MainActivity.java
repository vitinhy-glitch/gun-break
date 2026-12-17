package com.fazol.ffxitcore;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText keyInput;
    private Button startBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // 1. Tenta carregar o layout principal
        try {
            setContentView(R.layout.activity_main);
            
            // 2. Inicializa os botões
            keyInput = findViewById(R.id.etKey);
            startBtn = findViewById(R.id.btnStart);

            if (startBtn != null) {
                startBtn.setOnClickListener(v -> {
                    String key = keyInput.getText().toString();
                    
                    if (key.equals("SUA_CHAVE_AQUI")) {
                        Toast.makeText(MainActivity.this, "Chave Aceita!", Toast.LENGTH_SHORT).show();
                        // finish(); 
                    } else {
                        Toast.makeText(MainActivity.this, "Chave Inválida", Toast.LENGTH_SHORT).show();
                    }
                });
            }
            
        } catch (Exception e) {
            // Se der erro aqui, mostra na tela ao invés de fechar
            Toast.makeText(this, "Erro Crítico: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
}
