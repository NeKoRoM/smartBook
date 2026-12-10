package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Ul */
/* JADX INFO: loaded from: classes6.dex */
public class C20364Ul {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final InterfaceC20216Om f146454a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final InterfaceC20393W0 f146455b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C19865Al f146456c;

    /* JADX INFO: renamed from: d */
    private final boolean f146457d;

    /* JADX INFO: renamed from: e */
    private boolean f146458e;

    /* JADX INFO: renamed from: f */
    private long f146459f;

    public C20364Ul(boolean z2) {
        this(z2, new C20191Nm(), C20211Oh.m130885a(), new C19865Al());
    }

    @VisibleForTesting
    C20364Ul(boolean z2, @NonNull InterfaceC20216Om interfaceC20216Om, @NonNull InterfaceC20393W0 interfaceC20393W0, @NonNull C19865Al c19865Al) {
        this.f146458e = false;
        this.f146457d = z2;
        this.f146454a = interfaceC20216Om;
        this.f146455b = interfaceC20393W0;
        this.f146456c = c19865Al;
    }

    /* JADX INFO: renamed from: a */
    public void m131461a() {
        long jMo130849a = this.f146454a.mo130849a();
        InterfaceC20393W0 interfaceC20393W0 = this.f146455b;
        C19865Al c19865Al = this.f146456c;
        long j3 = jMo130849a - this.f146459f;
        boolean z2 = this.f146457d;
        boolean z3 = this.f146458e;
        c19865Al.getClass();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("time_millis", j3).put("force", z2).put("rescanned", z3);
        } catch (Throwable unused) {
        }
        interfaceC20393W0.reportEvent("ui_parsing_bridge_time", jSONObject.toString());
    }

    /* JADX INFO: renamed from: a */
    public void m131462a(boolean z2) {
        this.f146458e = z2;
    }

    /* JADX INFO: renamed from: b */
    public void m131463b() {
        this.f146459f = this.f146454a.mo130849a();
    }
}
