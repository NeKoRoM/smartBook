package com.mbridge.msdk.p229c;

import com.mbridge.msdk.foundation.same.net.p265e.C16431d;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.c.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C16177d {

    /* JADX INFO: renamed from: f */
    private String f121876f;

    /* JADX INFO: renamed from: g */
    private String f121877g;

    /* JADX INFO: renamed from: h */
    private int f121878h;

    /* JADX INFO: renamed from: a */
    private int f121871a = 1;

    /* JADX INFO: renamed from: b */
    private int f121872b = 1;

    /* JADX INFO: renamed from: c */
    private int f121873c = 0;

    /* JADX INFO: renamed from: d */
    private int f121874d = 30;

    /* JADX INFO: renamed from: e */
    private int f121875e = 0;

    /* JADX INFO: renamed from: i */
    private int f121879i = 0;

    /* JADX INFO: renamed from: a */
    public static C16177d m111465a(String str) {
        Exception e3;
        C16177d c16177d;
        try {
            JSONObject jSONObject = new JSONObject(str);
            c16177d = new C16177d();
            try {
                c16177d.f121876f = jSONObject.optString("h_d", C16431d.m112589f().f123272e);
                c16177d.f121877g = jSONObject.optString("t_d", C16431d.m112589f().f123277j);
                c16177d.f121878h = jSONObject.optInt("t_p", C16431d.m112589f().f123281n);
                c16177d.f121879i = jSONObject.optInt("type", 1);
                c16177d.f121874d = jSONObject.optInt("d_t", 30);
                c16177d.f121873c = jSONObject.optInt("d_a", 0);
            } catch (Exception e4) {
                e3 = e4;
                e3.printStackTrace();
            }
        } catch (Exception e5) {
            e3 = e5;
            c16177d = null;
        }
        return c16177d;
    }

    /* JADX INFO: renamed from: a */
    public final int m111466a() {
        return this.f121873c;
    }

    /* JADX INFO: renamed from: b */
    public final int m111467b() {
        return this.f121874d;
    }

    /* JADX INFO: renamed from: c */
    public final String m111468c() {
        return this.f121876f;
    }

    /* JADX INFO: renamed from: d */
    public final String m111469d() {
        return this.f121877g;
    }

    /* JADX INFO: renamed from: e */
    public final int m111470e() {
        return this.f121878h;
    }
}
