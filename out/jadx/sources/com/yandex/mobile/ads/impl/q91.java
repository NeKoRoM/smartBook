package com.yandex.mobile.ads.impl;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.opengl.Matrix;
import android.view.Display;
import androidx.annotation.BinderThread;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;

/* JADX INFO: loaded from: classes6.dex */
final class q91 implements SensorEventListener {

    /* JADX INFO: renamed from: a */
    private final float[] f157216a = new float[16];

    /* JADX INFO: renamed from: b */
    private final float[] f157217b = new float[16];

    /* JADX INFO: renamed from: c */
    private final float[] f157218c = new float[16];

    /* JADX INFO: renamed from: d */
    private final float[] f157219d = new float[3];

    /* JADX INFO: renamed from: e */
    private final Display f157220e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC22305a[] f157221f;

    /* JADX INFO: renamed from: g */
    private boolean f157222g;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.q91$a */
    /* JADX INFO: loaded from: classes7.dex */
    public interface InterfaceC22305a {
        /* JADX INFO: renamed from: a */
        void mo139003a(float[] fArr, float f3);
    }

    public q91(Display display, InterfaceC22305a... interfaceC22305aArr) {
        this.f157220e = display;
        this.f157221f = interfaceC22305aArr;
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i3) {
    }

    @Override // android.hardware.SensorEventListener
    @BinderThread
    public final void onSensorChanged(SensorEvent sensorEvent) {
        int i3;
        SensorManager.getRotationMatrixFromVector(this.f157216a, sensorEvent.values);
        float[] fArr = this.f157216a;
        int rotation = this.f157220e.getRotation();
        if (rotation != 0) {
            int i4 = TsExtractor.TS_STREAM_TYPE_AC3;
            if (rotation != 1) {
                i3 = TsExtractor.TS_STREAM_TYPE_HDMV_DTS;
                if (rotation != 2) {
                    if (rotation != 3) {
                        throw new IllegalStateException();
                    }
                    i4 = TsExtractor.TS_STREAM_TYPE_HDMV_DTS;
                    i3 = 1;
                }
            } else {
                i4 = 2;
                i3 = TsExtractor.TS_STREAM_TYPE_AC3;
            }
            float[] fArr2 = this.f157217b;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            SensorManager.remapCoordinateSystem(this.f157217b, i4, i3, fArr);
        }
        SensorManager.remapCoordinateSystem(this.f157216a, 1, 131, this.f157217b);
        SensorManager.getOrientation(this.f157217b, this.f157219d);
        float f3 = this.f157219d[2];
        Matrix.rotateM(this.f157216a, 0, 90.0f, 1.0f, 0.0f, 0.0f);
        float[] fArr3 = this.f157216a;
        if (!this.f157222g) {
            r80.m140268a(this.f157218c, fArr3);
            this.f157222g = true;
        }
        float[] fArr4 = this.f157217b;
        System.arraycopy(fArr3, 0, fArr4, 0, fArr4.length);
        Matrix.multiplyMM(fArr3, 0, this.f157217b, 0, this.f157218c, 0);
        float[] fArr5 = this.f157216a;
        for (InterfaceC22305a interfaceC22305a : this.f157221f) {
            interfaceC22305a.mo139003a(fArr5, f3);
        }
    }
}
