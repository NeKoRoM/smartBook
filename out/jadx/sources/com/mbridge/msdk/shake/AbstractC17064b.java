package com.mbridge.msdk.shake;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;

/* JADX INFO: renamed from: com.mbridge.msdk.shake.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC17064b implements SensorEventListener {

    /* JADX INFO: renamed from: a */
    private int f125464a;

    /* JADX INFO: renamed from: b */
    private int f125465b;

    /* JADX INFO: renamed from: d */
    public long f125466d = 0;

    /* JADX INFO: renamed from: e */
    public float f125467e = 0.0f;

    /* JADX INFO: renamed from: f */
    public float f125468f = 0.0f;

    /* JADX INFO: renamed from: g */
    public float f125469g = 0.0f;

    public AbstractC17064b(int i3, int i4) {
        this.f125464a = i3;
        this.f125465b = i4;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo111803a();

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i3) {
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0048  */
    /* JADX WARN: Code duplicated, block: B:16:0x0057  */
    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        long jCurrentTimeMillis;
        float[] fArr = sensorEvent.values;
        float f3 = -fArr[0];
        float f4 = -fArr[1];
        float f5 = -fArr[2];
        float f6 = this.f125467e;
        if (f6 == 0.0f || Math.abs(f3 - f6) <= this.f125464a) {
            float f7 = this.f125468f;
            if (f7 == 0.0f || Math.abs(f4 - f7) <= this.f125464a) {
                float f8 = this.f125469g;
                if (f8 != 0.0f && Math.abs(f5 - f8) > this.f125464a) {
                    jCurrentTimeMillis = System.currentTimeMillis();
                    if (jCurrentTimeMillis - this.f125466d > this.f125465b) {
                        this.f125466d = jCurrentTimeMillis;
                        mo111803a();
                    }
                }
            } else {
                jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - this.f125466d > this.f125465b) {
                    this.f125466d = jCurrentTimeMillis;
                    mo111803a();
                }
            }
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.f125466d > this.f125465b) {
                this.f125466d = jCurrentTimeMillis;
                mo111803a();
            }
        }
        this.f125467e = f3;
        this.f125468f = f4;
        this.f125469g = f5;
    }
}
