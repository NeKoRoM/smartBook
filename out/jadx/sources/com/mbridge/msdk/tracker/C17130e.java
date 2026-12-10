package com.mbridge.msdk.tracker;

import java.io.Serializable;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.tracker.e */
/* JADX INFO: loaded from: classes4.dex */
public final class C17130e implements Serializable {

    /* JADX INFO: renamed from: a */
    private String f125479a;

    /* JADX INFO: renamed from: d */
    private JSONObject f125482d;

    /* JADX INFO: renamed from: i */
    private InterfaceC17133h f125487i;

    /* JADX INFO: renamed from: b */
    private int f125480b = 0;

    /* JADX INFO: renamed from: c */
    private int f125481c = 0;

    /* JADX INFO: renamed from: g */
    private long f125485g = 0;

    /* JADX INFO: renamed from: h */
    private long f125486h = 604800000;

    /* JADX INFO: renamed from: j */
    private boolean f125488j = false;

    /* JADX INFO: renamed from: k */
    private boolean f125489k = false;

    /* JADX INFO: renamed from: f */
    private long f125484f = System.currentTimeMillis();

    /* JADX INFO: renamed from: e */
    private String f125483e = UUID.randomUUID().toString();

    public C17130e(String str) {
        this.f125479a = str;
    }

    /* JADX INFO: renamed from: a */
    public final String m114567a() {
        return this.f125479a;
    }

    /* JADX INFO: renamed from: a */
    public final void m114568a(int i3) {
        this.f125480b = i3;
    }

    /* JADX INFO: renamed from: a */
    public final void m114569a(long j3) {
        this.f125484f = j3;
    }

    /* JADX INFO: renamed from: a */
    public final void m114570a(InterfaceC17133h interfaceC17133h) {
        this.f125487i = interfaceC17133h;
    }

    /* JADX INFO: renamed from: a */
    final void m114571a(String str) {
        this.f125483e = str;
    }

    /* JADX INFO: renamed from: a */
    public final void m114572a(JSONObject jSONObject) {
        this.f125482d = jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public final void m114573a(boolean z2) {
        this.f125489k = z2;
    }

    /* JADX INFO: renamed from: b */
    public final int m114574b() {
        return this.f125480b;
    }

    /* JADX INFO: renamed from: b */
    public final void m114575b(int i3) {
        this.f125481c = i3;
    }

    /* JADX INFO: renamed from: b */
    public final void m114576b(long j3) {
        this.f125485g = j3;
    }

    /* JADX INFO: renamed from: c */
    public final int m114577c() {
        return this.f125481c;
    }

    /* JADX INFO: renamed from: c */
    final void m114578c(long j3) {
        this.f125486h = j3;
    }

    /* JADX INFO: renamed from: d */
    public final JSONObject m114579d() {
        JSONObject jSONObject = this.f125482d;
        if (jSONObject != null) {
            return jSONObject;
        }
        JSONObject jSONObject2 = new JSONObject();
        this.f125482d = jSONObject2;
        return jSONObject2;
    }

    /* JADX INFO: renamed from: e */
    public final String m114580e() {
        return this.f125483e;
    }

    /* JADX INFO: renamed from: f */
    public final long m114581f() {
        return this.f125484f;
    }

    /* JADX INFO: renamed from: g */
    public final long m114582g() {
        return this.f125485g;
    }

    /* JADX INFO: renamed from: h */
    public final long m114583h() {
        return this.f125486h;
    }

    /* JADX INFO: renamed from: i */
    public final InterfaceC17133h m114584i() {
        return this.f125487i;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m114585j() {
        return this.f125488j;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m114586k() {
        return this.f125489k;
    }
}
