package com.pgl.ssdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.hardware.camera2.CameraManager;

/* JADX INFO: renamed from: com.pgl.ssdk.t */
/* JADX INFO: loaded from: classes.dex */
public class C18338t {

    /* JADX INFO: renamed from: a */
    public static int f130541a = -1;

    /* JADX INFO: renamed from: b */
    public static int f130542b = -1;

    /* JADX INFO: renamed from: com.pgl.ssdk.t$a */
    /* JADX INFO: loaded from: classes11.dex */
    static class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Context contextM119335b = C18340v.m119335b();
            int i3 = C18338t.f130542b;
            if (i3 == -1) {
                CameraManager cameraManager = (CameraManager) contextM119335b.getSystemService("camera");
                if (cameraManager != null) {
                    try {
                        C18338t.f130542b = cameraManager.getCameraIdList().length;
                    } catch (Throwable unused) {
                        C18338t.f130542b = -1;
                    }
                } else {
                    C18338t.f130542b = -2;
                }
                i3 = C18338t.f130542b;
            }
            C18338t.f130542b = i3;
            SharedPreferences sharedPreferencesM119229a = C18301L.m119229a(C18340v.m119335b());
            if (sharedPreferencesM119229a != null) {
                sharedPreferencesM119229a.edit().putInt("camera_count", C18338t.f130542b).apply();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m119321a() {
        int i3;
        int i4 = f130542b;
        if (i4 != -1) {
            return i4;
        }
        SharedPreferences sharedPreferencesM119229a = C18301L.m119229a(C18340v.m119335b());
        if (sharedPreferencesM119229a == null || (i3 = sharedPreferencesM119229a.getInt("camera_count", -1)) == -1) {
            AbstractC18315c.m119253a(new a());
            return -1;
        }
        f130542b = i3;
        return i3;
    }
}
