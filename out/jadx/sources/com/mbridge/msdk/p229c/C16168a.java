package com.mbridge.msdk.p229c;

import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.same.net.p265e.C16431d;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.c.a */
/* JADX INFO: loaded from: classes11.dex */
public final class C16168a {

    /* JADX INFO: renamed from: e */
    private String f121692e;

    /* JADX INFO: renamed from: f */
    private String f121693f;

    /* JADX INFO: renamed from: g */
    private int f121694g;

    /* JADX INFO: renamed from: a */
    private int f121688a = 1;

    /* JADX INFO: renamed from: b */
    private int f121689b = 0;

    /* JADX INFO: renamed from: c */
    private int f121690c = 0;

    /* JADX INFO: renamed from: d */
    private int f121691d = 0;

    /* JADX INFO: renamed from: h */
    private int f121695h = 0;

    /* JADX INFO: renamed from: a */
    public static C16168a m111248a(String str) {
        Exception e3;
        C16168a c16168a;
        try {
            JSONObject jSONObject = new JSONObject(str);
            c16168a = new C16168a();
            try {
                c16168a.f121692e = jSONObject.optString("http_domain", C16431d.m112589f().f123274g);
                c16168a.f121693f = jSONObject.optString("tcp_domain", C16431d.m112589f().f123278k);
                c16168a.f121694g = jSONObject.optInt("tcp_port", C16431d.m112589f().f123282o);
                c16168a.f121695h = jSONObject.optInt("type", 0);
                int i3 = 1;
                int iOptInt = jSONObject.optInt("batch_size", 1);
                if (iOptInt >= 1) {
                    i3 = iOptInt;
                }
                c16168a.f121688a = i3;
                c16168a.f121690c = jSONObject.optInt(IronSourceConstants.EVENTS_DURATION, 0);
                c16168a.f121689b = jSONObject.optInt("disable", 0);
                c16168a.f121691d = jSONObject.optInt("e_t_l", 0);
            } catch (Exception e4) {
                e3 = e4;
                e3.printStackTrace();
            }
        } catch (Exception e5) {
            e3 = e5;
            c16168a = null;
        }
        return c16168a;
    }

    /* JADX INFO: renamed from: a */
    public final int m111249a() {
        return this.f121688a;
    }

    /* JADX INFO: renamed from: b */
    public final int m111250b() {
        return this.f121689b;
    }

    /* JADX INFO: renamed from: c */
    public final int m111251c() {
        return this.f121690c;
    }

    /* JADX INFO: renamed from: d */
    public final int m111252d() {
        return this.f121691d;
    }

    /* JADX INFO: renamed from: e */
    public final String m111253e() {
        return this.f121692e;
    }

    /* JADX INFO: renamed from: f */
    public final String m111254f() {
        return this.f121693f;
    }

    /* JADX INFO: renamed from: g */
    public final int m111255g() {
        return this.f121694g;
    }

    /* JADX INFO: renamed from: h */
    public final int m111256h() {
        return this.f121695h;
    }
}
