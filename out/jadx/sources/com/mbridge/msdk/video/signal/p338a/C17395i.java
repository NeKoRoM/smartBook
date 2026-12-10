package com.mbridge.msdk.video.signal.p338a;

import android.content.res.Configuration;
import android.util.Base64;
import android.webkit.WebView;
import com.json.C14170v8;
import com.mbridge.msdk.mbsignalcommon.windvane.C16633g;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.video.signal.a.i */
/* JADX INFO: loaded from: classes5.dex */
public final class C17395i extends C17388b {

    /* JADX INFO: renamed from: a */
    private WebView f126705a;

    /* JADX INFO: renamed from: b */
    private int f126706b = 0;

    public C17395i(WebView webView) {
        this.f126705a = webView;
    }

    @Override // com.mbridge.msdk.video.signal.p338a.C17388b, com.mbridge.msdk.video.signal.InterfaceC17405b
    /* JADX INFO: renamed from: a */
    public final void mo115549a() {
        super.mo115549a();
        this.f126706b = 1;
        C16633g.m113557a().m113559a(this.f126705a, "onSystemPause", "");
    }

    @Override // com.mbridge.msdk.video.signal.p338a.C17388b, com.mbridge.msdk.video.signal.InterfaceC17405b
    /* JADX INFO: renamed from: a */
    public final void mo115550a(int i3) {
        super.mo115550a(i3);
        this.f126706b = i3;
    }

    @Override // com.mbridge.msdk.video.signal.p338a.C17388b, com.mbridge.msdk.video.signal.InterfaceC17405b
    /* JADX INFO: renamed from: a */
    public final void mo115551a(Configuration configuration) {
        super.mo115551a(configuration);
        try {
            JSONObject jSONObject = new JSONObject();
            if (configuration.orientation == 2) {
                jSONObject.put("orientation", C14170v8.h.f104129C);
            } else {
                jSONObject.put("orientation", C14170v8.h.f104131D);
            }
            C16633g.m113557a().m113559a(this.f126705a, "orientation", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    @Override // com.mbridge.msdk.video.signal.p338a.C17388b, com.mbridge.msdk.video.signal.InterfaceC17405b
    /* JADX INFO: renamed from: b */
    public final void mo115552b() {
        super.mo115552b();
        this.f126706b = 0;
        C16633g.m113557a().m113559a(this.f126705a, "onSystemResume", "");
    }

    @Override // com.mbridge.msdk.video.signal.p338a.C17388b, com.mbridge.msdk.video.signal.InterfaceC17405b
    /* JADX INFO: renamed from: c */
    public final void mo115553c() {
        super.mo115553c();
        C16633g.m113557a().m113559a(this.f126705a, "onSystemDestory", "");
    }

    @Override // com.mbridge.msdk.video.signal.p338a.C17388b, com.mbridge.msdk.video.signal.InterfaceC17405b
    /* JADX INFO: renamed from: g */
    public final void mo115557g() {
        super.mo115557g();
        C16633g.m113557a().m113559a(this.f126705a, "onSystemBackPressed", "");
    }

    @Override // com.mbridge.msdk.video.signal.p338a.C17388b, com.mbridge.msdk.video.signal.InterfaceC17405b
    /* JADX INFO: renamed from: h */
    public final int mo115558h() {
        return this.f126706b;
    }
}
