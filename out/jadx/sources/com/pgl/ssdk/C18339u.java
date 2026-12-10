package com.pgl.ssdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.hardware.input.InputManager;
import android.os.Build;
import android.view.InputDevice;
import android.view.MotionEvent;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.pgl.ssdk.u */
/* JADX INFO: loaded from: classes8.dex */
public class C18339u {

    /* JADX INFO: renamed from: a */
    private static int f130543a;

    /* JADX INFO: renamed from: b */
    private static int f130544b;

    /* JADX INFO: renamed from: c */
    private static int f130545c;

    /* JADX INFO: renamed from: d */
    private static int f130546d;

    /* JADX INFO: renamed from: e */
    private static int f130547e;

    /* JADX INFO: renamed from: f */
    private static int f130548f;

    /* JADX INFO: renamed from: g */
    private static boolean f130549g;

    /* JADX INFO: renamed from: h */
    private static InputManager f130550h;

    /* JADX INFO: renamed from: com.pgl.ssdk.u$a */
    /* JADX INFO: loaded from: classes5.dex */
    static class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f130551a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f130552b;

        a(Context context, int i3) {
            this.f130551a = context;
            this.f130552b = i3;
        }

        @Override // java.lang.Runnable
        public void run() {
            InputManager inputManagerM119323a = C18339u.m119323a(this.f130551a);
            if (inputManagerM119323a == null) {
                return;
            }
            InputDevice inputDevice = inputManagerM119323a.getInputDevice(this.f130552b);
            C18339u.m119332g();
            if (inputDevice == null) {
                C18339u.m119322a();
                C18339u.m119327b();
                C18339u.m119325a("nihc");
            } else if (inputDevice.isVirtual()) {
                C18339u.m119328c();
                C18339u.m119329d();
                C18339u.m119325a("vihc");
            } else {
                if (Build.VERSION.SDK_INT < 29 || !inputDevice.isExternal()) {
                    return;
                }
                C18339u.m119330e();
                C18339u.m119331f();
                C18339u.m119325a("eihc");
            }
        }
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ int m119322a() {
        int i3 = f130545c;
        f130545c = i3 + 1;
        return i3;
    }

    /* JADX INFO: renamed from: a */
    static InputManager m119323a(Context context) {
        if (f130550h == null) {
            f130550h = (InputManager) context.getSystemService("input");
        }
        return f130550h;
    }

    /* JADX INFO: renamed from: a */
    public static void m119324a(MotionEvent motionEvent, Context context) {
        if (motionEvent == null || context == null) {
            return;
        }
        if (motionEvent.getRawX() > 0.0f || motionEvent.getRawY() > 0.0f) {
            AbstractC18315c.m119253a(new a(context, motionEvent.getDeviceId()));
        }
    }

    /* JADX INFO: renamed from: a */
    static void m119325a(String str) {
        try {
            SharedPreferences sharedPreferencesM119229a = C18301L.m119229a(C18340v.m119335b());
            if (sharedPreferencesM119229a != null) {
                sharedPreferencesM119229a.edit().putInt(str, sharedPreferencesM119229a.getInt(str, 0) + 1).apply();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m119326a(JSONObject jSONObject) {
        try {
            jSONObject.put("vihc", f130546d);
            jSONObject.put("eihc", f130547e);
            jSONObject.put("nihc", f130548f);
            jSONObject.put("vic", f130543a);
            jSONObject.put("nic", f130545c);
            jSONObject.put("eic", f130544b);
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    static /* synthetic */ int m119327b() {
        int i3 = f130548f;
        f130548f = i3 + 1;
        return i3;
    }

    /* JADX INFO: renamed from: c */
    static /* synthetic */ int m119328c() {
        int i3 = f130543a;
        f130543a = i3 + 1;
        return i3;
    }

    /* JADX INFO: renamed from: d */
    static /* synthetic */ int m119329d() {
        int i3 = f130546d;
        f130546d = i3 + 1;
        return i3;
    }

    /* JADX INFO: renamed from: e */
    static /* synthetic */ int m119330e() {
        int i3 = f130544b;
        f130544b = i3 + 1;
        return i3;
    }

    /* JADX INFO: renamed from: f */
    static /* synthetic */ int m119331f() {
        int i3 = f130547e;
        f130547e = i3 + 1;
        return i3;
    }

    /* JADX INFO: renamed from: g */
    public static void m119332g() {
        if (f130549g) {
            return;
        }
        try {
            SharedPreferences sharedPreferencesM119229a = C18301L.m119229a(C18340v.m119335b());
            if (sharedPreferencesM119229a != null) {
                f130548f = sharedPreferencesM119229a.getInt("nihc", 0);
                f130547e = sharedPreferencesM119229a.getInt("eihc", 0);
                f130546d = sharedPreferencesM119229a.getInt("vihc", 0);
                f130549g = true;
            }
        } catch (Throwable unused) {
        }
    }
}
