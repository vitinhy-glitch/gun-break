package com.fazol.ffxitcore;

import android.app.Service;
import android.content.Intent;
import android.graphics.PixelFormat;
import android.os.Build;
import android.os.IBinder;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.Toast;

public class FloatPanelService extends Service {

    private WindowManager windowManager;
    private View floatView; // Variável corrigida
    
    // Declare explicitamente como LinearLayout para permitir addView sem erro de conversão
    private LinearLayout mainLayout; 

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override
    public void onCreate() {
        super.onCreate();
        
        windowManager = (WindowManager) getSystemService(WINDOW_SERVICE);
        
        // Layout principal
        mainLayout = new LinearLayout(this);
        mainLayout.setOrientation(LinearLayout.VERTICAL);
        mainLayout.setLayoutParams(new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT));

        // Exemplo de botão dentro do painel flutuante
        View btnClose = new View(this);
        btnClose.setBackgroundColor(0xFFFF0000); // Vermelho para teste
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(200, 50);
        params.gravity = Gravity.CENTER;
        btnClose.setLayoutParams(params);
        
        btnClose.setOnClickListener(v -> {
            Toast.makeText(FloatPanelService.this, "Painel Fechado", Toast.LENGTH_SHORT).show();
            stopSelf();
        });

        mainLayout.addView(btnClose);

        // Configurações do WindowManager
        final WindowManager.LayoutParams wParams = new WindowManager.LayoutParams(
                WindowManager.LayoutParams.WRAP_CONTENT,
                WindowManager.LayoutParams.WRAP_CONTENT,
                Build.VERSION.SDK_INT >= Build.VERSION_CODES.O ? 
                    WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY : 
                    WindowManager.LayoutParams.TYPE_PHONE,
                WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
                PixelFormat.TRANSLUCENT
        );

        wParams.gravity = Gravity.TOP | Gravity.LEFT;
        wParams.x = 0;
        wParams.y = 100;

        // Adiciona o layout ao WindowManager
        windowManager.addView(mainLayout, wParams);
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        // Correção: Usa mainLayout em vez de floatView para evitar NullPointerException
        if (windowManager != null && mainLayout != null) {
            try {
                windowManager.removeView(mainLayout);
            } catch (Exception e) {
                // Ignora erro se já foi removido
            }
        }
    }
}
