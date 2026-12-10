package com.yandex.mobile.ads.impl;

import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.mbridge.msdk.MBridgeConstans;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.d8 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC21456d8 {

    /* JADX INFO: renamed from: a */
    private eg2 f151322a;

    /* JADX INFO: renamed from: b */
    private C21767i3 f151323b;

    /* JADX INFO: renamed from: c */
    private lr0 f151324c;

    /* JADX INFO: renamed from: d */
    private int f151325d;

    /* JADX INFO: renamed from: e */
    private long f151326e;

    public AbstractC21456d8() {
        m135269g();
        this.f151322a = new eg2(null);
    }

    /* JADX INFO: renamed from: a */
    public void mo135250a() {
    }

    /* JADX INFO: renamed from: a */
    public final void m135251a(float f3) {
        rg2.m140325a(this.f151322a.get(), f3);
    }

    /* JADX INFO: renamed from: a */
    final void m135252a(WebView webView) {
        this.f151322a = new eg2(webView);
    }

    /* JADX INFO: renamed from: a */
    public final void m135253a(C21767i3 c21767i3) {
        this.f151323b = c21767i3;
    }

    /* JADX INFO: renamed from: a */
    public final void m135254a(lr0 lr0Var) {
        this.f151324c = lr0Var;
    }

    /* JADX INFO: renamed from: a */
    public void mo135255a(qf2 qf2Var, C21252a8 c21252a8) {
        m135256a(qf2Var, c21252a8, null);
    }

    /* JADX INFO: renamed from: a */
    protected final void m135256a(qf2 qf2Var, C21252a8 c21252a8, JSONObject jSONObject) {
        String strM140057i = qf2Var.m140057i();
        JSONObject jSONObject2 = new JSONObject();
        dg2.m135463a(jSONObject2, "environment", MBridgeConstans.DYNAMIC_VIEW_WX_APP);
        dg2.m135463a(jSONObject2, "adSessionType", c21252a8.m133855a());
        dg2.m135463a(jSONObject2, "deviceInfo", tf2.m141074a());
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("clid");
        jSONArray.put("vlid");
        dg2.m135463a(jSONObject2, "supports", jSONArray);
        JSONObject jSONObject3 = new JSONObject();
        dg2.m135463a(jSONObject3, HandleInvocationsFromAdViewer.KEY_OM_PARTNER, c21252a8.m133860f().m136935b());
        dg2.m135463a(jSONObject3, HandleInvocationsFromAdViewer.KEY_OM_PARTNER_VERSION, c21252a8.m133860f().m136936c());
        dg2.m135463a(jSONObject2, "omidNativeInfo", jSONObject3);
        JSONObject jSONObject4 = new JSONObject();
        dg2.m135463a(jSONObject4, "libraryVersion", "1.3.26-Yandex");
        dg2.m135463a(jSONObject4, "appId", mg2.m138888a().m138890b().getApplicationContext().getPackageName());
        dg2.m135463a(jSONObject2, MBridgeConstans.DYNAMIC_VIEW_WX_APP, jSONObject4);
        if (c21252a8.m133856b() != null) {
            dg2.m135463a(jSONObject2, "contentUrl", c21252a8.m133856b());
        }
        if (c21252a8.m133857c() != null) {
            dg2.m135463a(jSONObject2, "customReferenceData", c21252a8.m133857c());
        }
        JSONObject jSONObject5 = new JSONObject();
        for (n32 n32Var : c21252a8.m133861g()) {
            dg2.m135463a(jSONObject5, n32Var.m139021b(), n32Var.m139022c());
        }
        rg2.m140328a(this.f151322a.get(), strM140057i, jSONObject2, jSONObject5, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public final void m135257a(C22877z7 c22877z7) {
        rg2.m140330a(this.f151322a.get(), c22877z7.m143518d());
    }

    /* JADX INFO: renamed from: a */
    public final void m135258a(String str) {
        rg2.m140327a(this.f151322a.get(), str, (JSONObject) null);
    }

    /* JADX INFO: renamed from: a */
    public final void m135259a(String str, long j3) {
        if (j3 >= this.f151326e) {
            this.f151325d = 2;
            rg2.m140326a(this.f151322a.get(), str);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m135260a(String str, JSONObject jSONObject) {
        rg2.m140327a(this.f151322a.get(), str, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public final void m135261a(@NonNull JSONObject jSONObject) {
        rg2.m140333b(this.f151322a.get(), jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public final void m135262a(boolean z2) {
        if (this.f151322a.get() != null) {
            rg2.m140332b(this.f151322a.get(), z2 ? "foregrounded" : "backgrounded");
        }
    }

    /* JADX INFO: renamed from: b */
    public void mo135263b() {
        this.f151322a.clear();
    }

    /* JADX INFO: renamed from: b */
    public final void m135264b(String str, long j3) {
        if (j3 < this.f151326e || this.f151325d == 3) {
            return;
        }
        this.f151325d = 3;
        rg2.m140326a(this.f151322a.get(), str);
    }

    /* JADX INFO: renamed from: c */
    public final C21767i3 m135265c() {
        return this.f151323b;
    }

    /* JADX INFO: renamed from: d */
    public final lr0 m135266d() {
        return this.f151324c;
    }

    /* JADX INFO: renamed from: e */
    public final void m135267e() {
        rg2.m140324a(this.f151322a.get());
    }

    /* JADX INFO: renamed from: f */
    public final void m135268f() {
        rg2.m140331b(this.f151322a.get());
    }

    /* JADX INFO: renamed from: g */
    public final void m135269g() {
        this.f151326e = System.nanoTime();
        this.f151325d = 1;
    }
}
