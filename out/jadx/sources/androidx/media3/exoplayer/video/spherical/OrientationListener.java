package androidx.media3.exoplayer.video.spherical;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.opengl.Matrix;
import android.view.Display;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;

/* JADX INFO: loaded from: classes6.dex */
final class OrientationListener implements SensorEventListener {

    /* JADX INFO: renamed from: b */
    private final float[] f43833b;

    /* JADX INFO: renamed from: c */
    private final float[] f43834c;

    /* JADX INFO: renamed from: d */
    private final float[] f43835d;

    /* JADX INFO: renamed from: f */
    private final float[] f43836f;

    /* JADX INFO: renamed from: g */
    private final Display f43837g;

    /* JADX INFO: renamed from: h */
    private final Listener[] f43838h;

    /* JADX INFO: renamed from: i */
    private boolean f43839i;

    public interface Listener {
        /* JADX INFO: renamed from: a */
        void mo37119a(float[] fArr, float f3);
    }

    /* JADX INFO: renamed from: a */
    private float m37114a(float[] fArr) {
        SensorManager.remapCoordinateSystem(fArr, 1, 131, this.f43834c);
        SensorManager.getOrientation(this.f43834c, this.f43836f);
        return this.f43836f[2];
    }

    /* JADX INFO: renamed from: b */
    private void m37115b(float[] fArr, float f3) {
        for (Listener listener : this.f43838h) {
            listener.mo37119a(fArr, f3);
        }
    }

    /* JADX INFO: renamed from: c */
    private void m37116c(float[] fArr) {
        if (!this.f43839i) {
            FrameRotationQueue.m37109a(this.f43835d, fArr);
            this.f43839i = true;
        }
        float[] fArr2 = this.f43834c;
        System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
        Matrix.multiplyMM(fArr, 0, this.f43834c, 0, this.f43835d, 0);
    }

    /* JADX INFO: renamed from: d */
    private void m37117d(float[] fArr, int i3) {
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
            float[] fArr2 = this.f43834c;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            SensorManager.remapCoordinateSystem(this.f43834c, i4, i5, fArr);
        }
    }

    /* JADX INFO: renamed from: e */
    private static void m37118e(float[] fArr) {
        Matrix.rotateM(fArr, 0, 90.0f, 1.0f, 0.0f, 0.0f);
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i3) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        SensorManager.getRotationMatrixFromVector(this.f43833b, sensorEvent.values);
        m37117d(this.f43833b, this.f43837g.getRotation());
        float fM37114a = m37114a(this.f43833b);
        m37118e(this.f43833b);
        m37116c(this.f43833b);
        m37115b(this.f43833b, fM37114a);
    }
}
