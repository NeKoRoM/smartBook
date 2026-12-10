package com.bykv.p040vk.openvk.YFl.YFl.p041Sg;

import android.content.Context;
import android.os.Build;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl.InterfaceC5498Sg;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes12.dex */
public class YFl {

    /* JADX INFO: renamed from: a */
    private static InterfaceC5498Sg f62224a = null;

    /* JADX INFO: renamed from: b */
    public static int f62225b = 10;

    /* JADX INFO: renamed from: c */
    public static int f62226c = 10;

    /* JADX INFO: renamed from: d */
    public static int f62227d = 10;

    /* JADX INFO: renamed from: e */
    public static int f62228e = 10;

    /* JADX INFO: renamed from: a */
    public static int m55566a() {
        return f62227d;
    }

    /* JADX INFO: renamed from: b */
    public static int m55567b() {
        return f62225b;
    }

    /* JADX INFO: renamed from: c */
    public static void m55568c() {
        InterfaceC5498Sg interfaceC5498Sg = f62224a;
        if (interfaceC5498Sg != null) {
            interfaceC5498Sg.AlY();
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m55569d(Context context) {
        com.bykv.p040vk.openvk.YFl.YFl.YFl.DSW.YFl.m55682a(context);
        if (Build.VERSION.SDK_INT < 23) {
            com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.p045vc.YFl.m55532c();
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m55570e(InterfaceC5498Sg interfaceC5498Sg) {
        f62224a = interfaceC5498Sg;
    }

    /* JADX INFO: renamed from: f */
    public static void m55571f(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            f62225b = jSONObject.optInt("splash", 10);
            f62226c = jSONObject.optInt("reward", 10);
            f62227d = jSONObject.optInt("brand", 10);
            int iOptInt = jSONObject.optInt("other", 10);
            f62228e = iOptInt;
            if (f62225b < 0) {
                f62225b = 10;
            }
            if (f62226c < 0) {
                f62226c = 10;
            }
            if (f62227d < 0) {
                f62227d = 10;
            }
            if (iOptInt < 0) {
                f62228e = 10;
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    /* JADX INFO: renamed from: g */
    public static int m55572g() {
        return f62226c;
    }

    /* JADX INFO: renamed from: h */
    public static int m55573h() {
        return f62228e;
    }
}
