package com.fazol.fixitcore;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity; // Importação necessária

public class MainActivity extends AppCompatActivity { // Herança CORRETA

    private EditText keyInput;
    private Button startBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState); // Método necessário
        
        // Agora o R.layout.activity_main será reconhecido
        setContentView(R.layout.activity_main); 
        
        keyInput = findViewById(R.id.etKey);
        startBtn = findViewById(R.id.btnStart);

        startBtn.setOnClickListener(v -> {
            String key = keyInput.getText().toString();
            
            if (key.equals("SUA_CHAVE_AQUI")) { // Verifique sua lógica de chave
                Toast.makeText(MainActivity.this, "Chave Aceita! Iniciando...", Toast.LENGTH_SHORT).show();
                
                Intent intent = new Intent(MainActivity.this, FloatPanelService.class);
                startForegroundService(intent);
                finish();
            } else {
                Toast.makeText(MainActivity.this, "Chave Inválida", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
