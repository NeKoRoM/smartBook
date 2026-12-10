package com.bytedance.sdk.openadsdk.p185qO;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.util.Base64;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.qO.wN */
/* JADX INFO: loaded from: classes8.dex */
public class C6922wN {
    protected static int AlY = 30;
    public static int DSW = 1;
    public static int NjR = 4;

    /* JADX INFO: renamed from: Sg */
    protected static String f67362Sg = null;
    protected static String YFl = "images";
    public static int YoT = 32;

    /* JADX INFO: renamed from: eT */
    public static int f67363eT = 16;

    /* JADX INFO: renamed from: nc */
    public static int f67364nc = 8;
    public static int qsH = 2;

    /* JADX INFO: renamed from: tN */
    protected static int f67365tN = 1;

    /* JADX INFO: renamed from: vc */
    public static int f67366vc = 0;

    /* JADX INFO: renamed from: wN */
    protected static long f67367wN = 15360;

    /* JADX INFO: renamed from: Sg */
    public static float m59985Sg(Context context) {
        if (context == null) {
            return 0.0f;
        }
        return context.getResources().getDisplayMetrics().density;
    }

    /* JADX INFO: renamed from: Sg */
    public static boolean m59986Sg(Context context, String str) {
        return context.checkSelfPermission(str) == 0;
    }

    protected static Bitmap YFl(String str) {
        byte[] bArrDecode = Base64.decode(str, 2);
        return BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
    }

    public static boolean YFl(Context context) {
        boolean z2;
        boolean z3;
        if (Build.VERSION.SDK_INT < 33) {
            z2 = context.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") == 0;
            if (context.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                z3 = false;
            }
            return !z3 && z2;
        }
        z2 = context.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0;
        z3 = true;
        if (z3) {
        }
    }

    public static boolean YFl(Context context, int i3) {
        boolean zYFl;
        boolean zYFl2;
        if (f67366vc == 0) {
            if (Build.VERSION.SDK_INT >= 33) {
                zYFl = YFl(context, "android.permission.READ_MEDIA_IMAGES");
                zYFl2 = true;
            } else {
                zYFl = YFl(context, "android.permission.READ_EXTERNAL_STORAGE");
                zYFl2 = YFl(context, "android.permission.WRITE_EXTERNAL_STORAGE");
            }
            boolean zYFl3 = YFl(context, "android.permission.CAMERA");
            boolean zYFl4 = YFl(context, "android.permission.RECORD_AUDIO");
            PackageManager packageManager = context.getPackageManager();
            if (zYFl && zYFl2) {
                f67366vc |= DSW;
            }
            if (zYFl3 && packageManager.hasSystemFeature("android.hardware.camera")) {
                f67366vc |= qsH;
            }
            if (packageManager.hasSystemFeature("android.hardware.sensor.gyroscope")) {
                f67366vc |= NjR;
            }
            if (packageManager.hasSystemFeature("android.hardware.sensor.accelerometer")) {
                f67366vc |= f67364nc;
            }
            if (packageManager.hasSystemFeature("android.hardware.sensor.compass")) {
                f67366vc |= f67363eT;
            }
            if (zYFl4 && packageManager.hasSystemFeature("android.hardware.microphone")) {
                f67366vc |= YoT;
            }
        }
        return (f67366vc & i3) != 0;
    }

    protected static boolean YFl(Context context, String str) {
        return false;
    }
}
