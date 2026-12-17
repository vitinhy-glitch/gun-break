package com.fazol.ffxitcore;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends Activity {

    private EditText keyInput;
    private Button startBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        try {
            // Define o layout principal
            setContentView(R.layout.activity_main);
            
            // Inicializa os componentes da interface
            keyInput = findViewById(R.id.etKey);
            startBtn = findViewById(R.id.btnStart);

            if (startBtn != null) {
                startBtn.setOnClickListener(v -> {
                    String key = keyInput.getText().toString();
                    
                    // Substitua "SUA_CHAVE_AQUI" pela sua chave real
                    if (key.equals("SUA_CHAVE_AQUI")) {
                        Toast.makeText(MainActivity.this, "Chave Aceita!", Toast.LENGTH_SHORT).show();
                        
                        // Se quiser fechar a tela após aceitar:
                        // finish(); 
                    } else {
                        Toast.makeText(MainActivity.this, "Chave Inválida", Toast.LENGTH_SHORT).show();
                    }
                });
            }
            
        } catch (Exception e) {
            // Em caso de erro crítico, mostra na tela ao invés de fechar o app
            Toast.makeText(this, "Erro Crítico: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
}
