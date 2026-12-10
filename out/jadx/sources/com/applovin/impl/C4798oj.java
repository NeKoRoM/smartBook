package com.applovin.impl;

import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.SessionTracker;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.applovin.impl.oj */
/* JADX INFO: loaded from: classes7.dex */
public class C4798oj implements SensorEventListener, AppLovinBroadcastManager.Receiver {

    /* JADX INFO: renamed from: a */
    private final int f57254a;

    /* JADX INFO: renamed from: b */
    private final float f57255b;

    /* JADX INFO: renamed from: c */
    private final SensorManager f57256c;

    /* JADX INFO: renamed from: d */
    private final Sensor f57257d;

    /* JADX INFO: renamed from: f */
    private final Sensor f57258f;

    /* JADX INFO: renamed from: g */
    private final C5018j f57259g;

    /* JADX INFO: renamed from: h */
    private float[] f57260h;

    /* JADX INFO: renamed from: i */
    private float f57261i;

    public C4798oj(C5018j c5018j) {
        this.f57259g = c5018j;
        SensorManager sensorManager = (SensorManager) C5018j.m51984m().getSystemService("sensor");
        this.f57256c = sensorManager;
        this.f57257d = sensorManager.getDefaultSensor(9);
        this.f57258f = sensorManager.getDefaultSensor(4);
        this.f57254a = ((Integer) c5018j.m52027a(C5097sj.f58963h4)).intValue();
        this.f57255b = ((Float) c5018j.m52027a(C5097sj.f58955g4)).floatValue();
    }

    /* JADX INFO: renamed from: a */
    private void m50574a(Sensor sensor) {
        try {
            this.f57256c.registerListener(this, sensor, (int) TimeUnit.MILLISECONDS.toMicros(this.f57254a));
        } catch (Throwable th) {
            this.f57259g.m52003I();
            if (C5030n.m52216a()) {
                this.f57259g.m52003I().m52228a("SensorDataManager", "Unable to register sensor listener", th);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public float m50575a() {
        float[] fArr = this.f57260h;
        if (fArr == null) {
            return 0.0f;
        }
        return (float) Math.toDegrees(Math.acos(fArr[2] / 9.81f));
    }

    /* JADX INFO: renamed from: b */
    public float m50576b() {
        return this.f57261i;
    }

    /* JADX INFO: renamed from: c */
    public void m50577c() {
        if (Boolean.parseBoolean(this.f57259g.m52058f0().getExtraParameters().get("disable_sensor_data_collection"))) {
            return;
        }
        this.f57256c.unregisterListener(this);
        if (((Boolean) this.f57259g.m52061g0().m52656a(C5097sj.f58932d4)).booleanValue()) {
            m50574a(this.f57257d);
        }
        if (((Boolean) this.f57259g.m52061g0().m52656a(C5097sj.f58939e4)).booleanValue()) {
            m50574a(this.f57258f);
        }
        AppLovinBroadcastManager.unregisterReceiver(this);
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_PAUSED));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_RESUMED));
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i3) {
    }

    @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
    public void onReceive(Intent intent, Map map) {
        String action = intent.getAction();
        if (SessionTracker.ACTION_APPLICATION_PAUSED.equals(action)) {
            this.f57256c.unregisterListener(this);
        } else if (SessionTracker.ACTION_APPLICATION_RESUMED.equals(action)) {
            m50577c();
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent.sensor.getType() == 9) {
            this.f57260h = sensorEvent.values;
        } else if (sensorEvent.sensor.getType() == 4) {
            float f3 = this.f57261i * this.f57255b;
            this.f57261i = f3;
            this.f57261i = f3 + Math.abs(sensorEvent.values[0]) + Math.abs(sensorEvent.values[1]) + Math.abs(sensorEvent.values[2]);
        }
    }
}
