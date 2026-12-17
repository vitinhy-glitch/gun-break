package com.fazol.ffxitcore;

import android.app.Service;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.PixelFormat;
import android.graphics.drawable.GradientDrawable;
import android.os.IBinder;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class FloatPanelService extends Service {
    private WindowManager windowManager;
    private View floatView;
    private LinearLayout mainLayout;
    private ImageView circleView;
    private TextView statusText;

    private int startX, startY;
    private int currentX, currentY;

    @Override
    public void onCreate() {
        super.onCreate();
        windowManager = (WindowManager) getSystemService(WINDOW_SERVICE);
        createFloatingUI();
    }

    private void createFloatingUI() {
        final WindowManager.LayoutParams params = new WindowManager.LayoutParams(
                WindowManager.LayoutParams.WRAP_CONTENT,
                WindowManager.LayoutParams.WRAP_CONTENT,
                WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
                WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
                PixelFormat.TRANSLUCENT
        );
        params.gravity = Gravity.TOP | Gravity.LEFT;
        params.x = 0;
        params.y = 100;

        floatView = new View(this); // Container base
        
        // Layout principal
        mainLayout = new LinearLayout(this);
        mainLayout.setOrientation(LinearLayout.VERTICAL);
        mainLayout.setPadding(10, 10, 10, 10);

        // Círculo Central
        circleView = new ImageView(this);
        GradientDrawable drawable = new GradientDrawable();
        drawable.setShape(GradientDrawable.OVAL);
        drawable.setColor(Color.argb(200, 0, 255, 0)); // Verde semi-transparente
        circleView.setBackground(drawable);
        circleView.setLayoutParams(new LinearLayout.LayoutParams(100, 100));
        circleView.setOnTouchListener(onTouchCircle);
        circleView.setOnClickListener(v -> toggleAimbot());

        // Texto de Status
        statusText = new TextView(this);
        statusText.setText("AIMBOT: OFF");
        statusText.setTextColor(Color.WHITE);
        statusText.setTextSize(12);

        // Botão No Recoil
        LinearLayout btnLayout = new LinearLayout(this);
        btnLayout.setOrientation(LinearLayout.HORIZONTAL);
        
        TextView noRecoilBtn = new TextView(this);
        noRecoilBtn.setText("NO RECOIL: OFF");
        noRecoilBtn.setTextColor(Color.YELLOW);
        noRecoilBtn.setOnClickListener(v -> toggleNoRecoil());

        btnLayout.addView(noRecoilBtn);

        mainLayout.addView(circleView);
        mainLayout.addView(statusText);
        mainLayout.addView(btnLayout);

        floatView.setOnTouchListener(onTouchContainer);
        floatView.addView(mainLayout);

        windowManager.addView(floatView, params);
    }

    // Lógica de toque para arrastar o menu
    private View.OnTouchListener onTouchContainer = (v, event) -> {
        final int action = event.getAction();
        switch (action) {
            case MotionEvent.ACTION_DOWN:
                startX = (int) event.getRawX();
                startY = (int) event.getRawY();
                break;
            case MotionEvent.ACTION_MOVE:
                int xDiff = (int) event.getRawX() - startX;
                int yDiff = (int) event.getRawY() - startY;
                floatView.animate().xBy(xDiff).yBy(yDiff).start();
                startX = (int) event.getRawX();
                startY = (int) event.getRawY();
                break;
        }
        return true;
    };

    private View.OnTouchListener onTouchCircle = (v, event) -> {
        // Impede que clicar no círculo arraste o menu inteiro
        return false;
    };

    private void toggleAimbot() {
        NativeLibrary.setAimbotState(!NativeLibrary.isAimbotActive());
        updateStatus();
    }

    private void toggleNoRecoil() {
        NativeLibrary.setNoRecoilState(!NativeLibrary.isNoRecoilActive());
        updateStatus();
    }

    private void updateStatus() {
        boolean aim = NativeLibrary.isAimbotActive();
        boolean recoil = NativeLibrary.isNoRecoilActive();
        statusText.setText(String.format("AIM: %s\nRECOIL: %s", 
                aim ? "ON" : "OFF", recoil ? "ON" : "OFF"));
        
        // Muda cor se ativo
        GradientDrawable d = (GradientDrawable) circleView.getBackground();
        d.setColor(Color.argb(200, aim ? 255 : 0, 255, aim ? 0 : 0));
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }
          }
