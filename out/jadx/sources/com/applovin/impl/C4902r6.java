package com.applovin.impl;

import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.SessionTracker;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.applovin.impl.r6 */
/* JADX INFO: loaded from: classes2.dex */
public class C4902r6 implements SensorEventListener, AppLovinBroadcastManager.Receiver {

    /* JADX INFO: renamed from: a */
    private final C5018j f57755a;

    /* JADX INFO: renamed from: b */
    private final SensorManager f57756b;

    /* JADX INFO: renamed from: c */
    private final Sensor f57757c;

    /* JADX INFO: renamed from: d */
    private final a f57758d;

    /* JADX INFO: renamed from: f */
    private float f57759f;

    /* JADX INFO: renamed from: com.applovin.impl.r6$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo51185a();

        /* JADX INFO: renamed from: b */
        void mo51186b();
    }

    public C4902r6(C5018j c5018j, a aVar) {
        this.f57755a = c5018j;
        SensorManager sensorManager = (SensorManager) C5018j.m51984m().getSystemService("sensor");
        this.f57756b = sensorManager;
        this.f57757c = sensorManager.getDefaultSensor(1);
        this.f57758d = aVar;
    }

    /* JADX INFO: renamed from: a */
    public void m51183a() {
        if (Boolean.parseBoolean(this.f57755a.m52058f0().getExtraParameters().get("disable_sensor_data_collection"))) {
            return;
        }
        this.f57756b.unregisterListener(this);
        this.f57756b.registerListener(this, this.f57757c, (int) TimeUnit.MILLISECONDS.toMicros(50L));
        AppLovinBroadcastManager.unregisterReceiver(this);
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_PAUSED));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_RESUMED));
    }

    /* JADX INFO: renamed from: b */
    public void m51184b() {
        AppLovinBroadcastManager.unregisterReceiver(this);
        this.f57756b.unregisterListener(this);
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i3) {
    }

    @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
    public void onReceive(Intent intent, Map map) {
        String action = intent.getAction();
        if (SessionTracker.ACTION_APPLICATION_PAUSED.equals(action)) {
            this.f57756b.unregisterListener(this);
        } else if (SessionTracker.ACTION_APPLICATION_RESUMED.equals(action)) {
            m51183a();
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent.sensor.getType() == 1) {
            float fMax = Math.max(Math.min(sensorEvent.values[2] / 9.81f, 1.0f), -1.0f);
            float f3 = this.f57759f;
            float f4 = (f3 * 0.5f) + (fMax * 0.5f);
            this.f57759f = f4;
            if (f3 < 0.8f && f4 > 0.8f) {
                this.f57758d.mo51185a();
            } else {
                if (f3 <= -0.8f || f4 >= -0.8f) {
                    return;
                }
                this.f57758d.mo51186b();
            }
        }
    }
}
