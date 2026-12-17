package com.fazol.ffxitcore;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText keyInput;
    private Button startBtn;

    // Sua chave definida aqui
    private static final String CORRECT_KEY = "fazoLfidaputa7";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        try {
            setContentView(R.layout.activity_main);
            
            keyInput = findViewById(R.id.etKey);
            startBtn = findViewById(R.id.btnStart);

            if (startBtn != null) {
                startBtn.setOnClickListener(v -> {
                    String inputKey = keyInput.getText().toString();
                    
                    if (inputKey.equals(CORRECT_KEY)) {
                        Toast.makeText(MainActivity.this, "Chave Aceita! Iniciando...", Toast.LENGTH_SHORT).show();
                        
                        // Tenta iniciar o serviço
                        try {
                            Intent intent = new Intent(MainActivity.this, FloatPanelService.class);
                            // Usa startForegroundService para Android 8+ ou startService para versões antigas
                            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                                startForegroundService(intent);
                            } else {
                                startService(intent);
                            }
                            
                            // Fecha a tela principal após iniciar
                            finish();
                        } catch (Exception e) {
                            Toast.makeText(MainActivity.this, "Erro ao iniciar serviço: " + e.getMessage(), Toast.LENGTH_LONG).show();
                        }

                    } else {
                        Toast.makeText(MainActivity.this, "Chave Inválida", Toast.LENGTH_SHORT).show();
                    }
                });
            }
            
        } catch (Exception e) {
            Toast.makeText(this, "Erro Crítico: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
}
