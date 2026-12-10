package com.bytedance.sdk.openadsdk.p185qO;

import android.content.Context;
import android.hardware.SensorEventListener;
import android.os.Vibrator;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.qO.nc */
/* JADX INFO: loaded from: classes2.dex */
public class C6908nc {
    public static WeakReference<YFl> YFl;

    /* JADX INFO: renamed from: Sg */
    protected static final float[] f67284Sg = new float[3];

    /* JADX INFO: renamed from: tN */
    protected static final float[] f67285tN = new float[3];
    protected static final float[] AlY = new float[9];

    /* JADX INFO: renamed from: wN */
    protected static final float[] f67286wN = new float[3];

    public static void AlY(Context context, SensorEventListener sensorEventListener, int i3) {
        if (sensorEventListener == null || context == null) {
            return;
        }
        try {
            WeakReference<YFl> weakReference = YFl;
            if (weakReference != null) {
                weakReference.get();
            }
        } catch (Throwable th) {
            DSW.YFl("SensorHub", "startListenRotationVector err", th);
        }
    }

    /* JADX INFO: renamed from: Sg */
    public static void m59921Sg(Context context, SensorEventListener sensorEventListener, int i3) {
        if (sensorEventListener == null || context == null) {
            return;
        }
        try {
            WeakReference<YFl> weakReference = YFl;
            if (weakReference != null) {
                weakReference.get();
            }
        } catch (Throwable th) {
            DSW.YFl("SensorHub", "startListenGyroscope error", th);
        }
    }

    public static void YFl(Context context, long j3) {
        if (context == null) {
            return;
        }
        ((Vibrator) context.getSystemService("vibrator")).vibrate(j3);
    }

    public static void YFl(Context context, SensorEventListener sensorEventListener) {
    }

    public static void YFl(Context context, SensorEventListener sensorEventListener, int i3) {
        if (sensorEventListener == null || context == null) {
            return;
        }
        try {
            WeakReference<YFl> weakReference = YFl;
            if (weakReference != null) {
                weakReference.get();
            }
        } catch (Throwable th) {
            DSW.YFl("SensorHub", "startListenAccelerometer error", th);
        }
    }

    public static void YFl(YFl yFl) {
        YFl = new WeakReference<>(yFl);
    }

    /* JADX INFO: renamed from: tN */
    public static void m59922tN(Context context, SensorEventListener sensorEventListener, int i3) {
        if (sensorEventListener == null || context == null) {
            return;
        }
        try {
            WeakReference<YFl> weakReference = YFl;
            if (weakReference != null) {
                weakReference.get();
            }
        } catch (Throwable th) {
            DSW.YFl("SensorHub", "startListenLinearAcceleration error", th);
        }
    }
}
