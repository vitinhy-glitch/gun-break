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

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // Verifica se já tem permissão de sobreposição
        if (!SettingsUtils.canDrawOverlays(this)) {
            SettingsUtils.requestOverlayPermission(this);
        }

        setContentView(R.layout.activity_main);

        keyInput = findViewById(R.id.etKey);
        startBtn = findViewById(R.id.btnStart);

        startBtn.setOnClickListener(v -> {
            String key = keyInput.getText().toString();
            if ("fazoLfidaputa7".equals(key)) {
                Toast.makeText(this, "Chave Aceita! Iniciando...", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(this, FloatPanelService.class);
                startForegroundService(intent);
                finish();
            } else {
                Toast.makeText(this, "Chave Inválida", Toast.LENGTH_SHORT).show();
            }
        });
    }
  }
