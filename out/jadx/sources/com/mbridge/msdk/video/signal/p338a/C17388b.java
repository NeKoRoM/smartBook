package com.mbridge.msdk.video.signal.p338a;

import android.content.res.Configuration;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.video.signal.InterfaceC17405b;

/* JADX INFO: renamed from: com.mbridge.msdk.video.signal.a.b */
/* JADX INFO: loaded from: classes13.dex */
public class C17388b implements InterfaceC17405b {
    @Override // com.mbridge.msdk.video.signal.InterfaceC17405b
    /* JADX INFO: renamed from: a */
    public void mo115549a() {
        C16489af.m112964a("DefaultJSActivity", "DefaultJSActivity-onPause");
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17405b
    /* JADX INFO: renamed from: a */
    public void mo115550a(int i3) {
        C16489af.m112964a("DefaultJSActivity", "setSystemResume,isResume:" + i3);
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17405b
    /* JADX INFO: renamed from: a */
    public void mo115551a(Configuration configuration) {
        C16489af.m112964a("DefaultJSActivity", "DefaultJSActivity-onConfigurationChanged:" + configuration.orientation);
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17405b
    /* JADX INFO: renamed from: b */
    public void mo115552b() {
        C16489af.m112964a("DefaultJSActivity", "DefaultJSActivity-onResume");
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17405b
    /* JADX INFO: renamed from: c */
    public void mo115553c() {
        C16489af.m112964a("DefaultJSActivity", "DefaultJSActivity-onDestory");
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17405b
    /* JADX INFO: renamed from: d */
    public final void mo115554d() {
        C16489af.m112964a("DefaultJSActivity", "DefaultJSActivity-onStop");
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17405b
    /* JADX INFO: renamed from: e */
    public final void mo115555e() {
        C16489af.m112964a("DefaultJSActivity", "DefaultJSActivity-onStart");
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17405b
    /* JADX INFO: renamed from: f */
    public final void mo115556f() {
        C16489af.m112964a("DefaultJSActivity", "DefaultJSActivity-onRestart");
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17405b
    /* JADX INFO: renamed from: g */
    public void mo115557g() {
        C16489af.m112964a("DefaultJSActivity", "DefaultJSActivity-onBackPressed");
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17405b
    /* JADX INFO: renamed from: h */
    public int mo115558h() {
        C16489af.m112964a("DefaultJSActivity", "isSystemResume");
        return 0;
    }
}
