package com.applovin.impl;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.opengl.Matrix;
import android.view.Display;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;

/* JADX INFO: renamed from: com.applovin.impl.wg */
/* JADX INFO: loaded from: classes14.dex */
final class C5242wg implements SensorEventListener {

    /* JADX INFO: renamed from: a */
    private final float[] f60082a = new float[16];

    /* JADX INFO: renamed from: b */
    private final float[] f60083b = new float[16];

    /* JADX INFO: renamed from: c */
    private final float[] f60084c = new float[16];

    /* JADX INFO: renamed from: d */
    private final float[] f60085d = new float[3];

    /* JADX INFO: renamed from: f */
    private final Display f60086f;

    /* JADX INFO: renamed from: g */
    private final a[] f60087g;

    /* JADX INFO: renamed from: h */
    private boolean f60088h;

    /* JADX INFO: renamed from: com.applovin.impl.wg$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo49102a(float[] fArr, float f3);
    }

    public C5242wg(Display display, a... aVarArr) {
        this.f60086f = display;
        this.f60087g = aVarArr;
    }

    /* JADX INFO: renamed from: a */
    private float m53496a(float[] fArr) {
        SensorManager.remapCoordinateSystem(fArr, 1, 131, this.f60083b);
        SensorManager.getOrientation(this.f60083b, this.f60085d);
        return this.f60085d[2];
    }

    /* JADX INFO: renamed from: a */
    private void m53497a(float[] fArr, float f3) {
        for (a aVar : this.f60087g) {
            aVar.mo49102a(fArr, f3);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m53498a(float[] fArr, int i3) {
        if (i3 != 0) {
            int i4 = TsExtractor.TS_STREAM_TYPE_AC3;
            int i5 = 1;
            if (i3 == 1) {
                i4 = 2;
                i5 = TsExtractor.TS_STREAM_TYPE_AC3;
            } else if (i3 == 2) {
                i5 = TsExtractor.TS_STREAM_TYPE_HDMV_DTS;
            } else {
                if (i3 != 3) {
                    throw new IllegalStateException();
                }
                i4 = TsExtractor.TS_STREAM_TYPE_HDMV_DTS;
            }
            float[] fArr2 = this.f60083b;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            SensorManager.remapCoordinateSystem(this.f60083b, i4, i5, fArr);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m53499b(float[] fArr) {
        if (!this.f60088h) {
            C4502j9.m48957a(this.f60084c, fArr);
            this.f60088h = true;
        }
        float[] fArr2 = this.f60083b;
        System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
        Matrix.multiplyMM(fArr, 0, this.f60083b, 0, this.f60084c, 0);
    }

    /* JADX INFO: renamed from: c */
    private static void m53500c(float[] fArr) {
        Matrix.rotateM(fArr, 0, 90.0f, 1.0f, 0.0f, 0.0f);
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i3) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        SensorManager.getRotationMatrixFromVector(this.f60082a, sensorEvent.values);
        m53498a(this.f60082a, this.f60086f.getRotation());
        float fM53496a = m53496a(this.f60082a);
        m53500c(this.f60082a);
        m53499b(this.f60082a);
        m53497a(this.f60082a, fM53496a);
    }
}
