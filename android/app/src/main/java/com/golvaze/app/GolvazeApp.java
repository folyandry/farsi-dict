package com.golvaze.app;

import android.app.Application;
import android.os.Build;
import android.webkit.WebView;

/**
 * Прогревает процесс WebView при старте приложения,
 * чтобы MainActivity быстрее показала страницу.
 */
public class GolvazeApp extends Application {
    @Override
    public void onCreate() {
        super.onCreate();
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
                // На части устройств WebView в отдельном процессе — это нормально
                String process = getProcessName();
                if (process != null && process.equals(getPackageName())) {
                    WebView.setDataDirectorySuffix("main");
                }
            }
            // Лёгкий прогрев: создаём и сразу отпускаем WebView
            WebView warm = new WebView(this);
            warm.destroy();
        } catch (Throwable ignored) {
        }
    }
}
