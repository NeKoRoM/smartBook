package com.google.android.exoplayer2.video.spherical;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.opengl.Matrix;
import android.view.Display;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
final class OrientationListener implements SensorEventListener {

    /* JADX INFO: renamed from: b */
    private final float[] f80902b = new float[16];

    /* JADX INFO: renamed from: c */
    private final float[] f80903c = new float[16];

    /* JADX INFO: renamed from: d */
    private final float[] f80904d = new float[16];

    /* JADX INFO: renamed from: f */
    private final float[] f80905f = new float[3];

    /* JADX INFO: renamed from: g */
    private final Display f80906g;

    /* JADX INFO: renamed from: h */
    private final Listener[] f80907h;

    /* JADX INFO: renamed from: i */
    private boolean f80908i;

    /* JADX INFO: loaded from: classes8.dex */
    public interface Listener {
        /* JADX INFO: renamed from: a */
        void mo74330a(float[] fArr, float f3);
    }

    public OrientationListener(Display display, Listener... listenerArr) {
        this.f80906g = display;
        this.f80907h = listenerArr;
    }

    /* JADX INFO: renamed from: a */
    private float m74325a(float[] fArr) {
        SensorManager.remapCoordinateSystem(fArr, 1, 131, this.f80903c);
        SensorManager.getOrientation(this.f80903c, this.f80905f);
        return this.f80905f[2];
    }

    /* JADX INFO: renamed from: b */
    private void m74326b(float[] fArr, float f3) {
        for (Listener listener : this.f80907h) {
            listener.mo74330a(fArr, f3);
        }
    }

    /* JADX INFO: renamed from: c */
    private void m74327c(float[] fArr) {
        if (!this.f80908i) {
            FrameRotationQueue.m74320a(this.f80904d, fArr);
            this.f80908i = true;
        }
        float[] fArr2 = this.f80903c;
        System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
        Matrix.multiplyMM(fArr, 0, this.f80903c, 0, this.f80904d, 0);
    }

    /* JADX INFO: renamed from: d */
    private void m74328d(float[] fArr, int i3) {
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
            float[] fArr2 = this.f80903c;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            SensorManager.remapCoordinateSystem(this.f80903c, i4, i5, fArr);
        }
    }

    /* JADX INFO: renamed from: e */
    private static void m74329e(float[] fArr) {
        Matrix.rotateM(fArr, 0, 90.0f, 1.0f, 0.0f, 0.0f);
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i3) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        SensorManager.getRotationMatrixFromVector(this.f80902b, sensorEvent.values);
        m74328d(this.f80902b, this.f80906g.getRotation());
        float fM74325a = m74325a(this.f80902b);
        m74329e(this.f80902b);
        m74327c(this.f80902b);
        m74326b(this.f80902b, fM74325a);
    }
}
