package com.fazol.ffxitcore;

import android.content.Context;
import android.content.Intent;
import android.provider.Settings;

public class SettingsUtils {
    public static boolean canDrawOverlays(Context context) {
        return Settings.canDrawOverlays(context);
    }

    public static void requestOverlayPermission(Context context) {
        Intent intent = new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION);
        intent.setData(android.net.Uri.parse("package:" + context.getPackageName()));
        context.startActivity(intent);
    }
}
