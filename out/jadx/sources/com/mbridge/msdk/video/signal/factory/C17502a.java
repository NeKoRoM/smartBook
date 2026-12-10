package com.mbridge.msdk.video.signal.factory;

import com.mbridge.msdk.video.signal.InterfaceC17405b;
import com.mbridge.msdk.video.signal.InterfaceC17406c;
import com.mbridge.msdk.video.signal.InterfaceC17499d;
import com.mbridge.msdk.video.signal.InterfaceC17501f;
import com.mbridge.msdk.video.signal.InterfaceC17504g;
import com.mbridge.msdk.video.signal.InterfaceC17506i;
import com.mbridge.msdk.video.signal.InterfaceC17507j;
import com.mbridge.msdk.video.signal.p338a.C17388b;
import com.mbridge.msdk.video.signal.p338a.C17389c;
import com.mbridge.msdk.video.signal.p338a.C17390d;
import com.mbridge.msdk.video.signal.p338a.C17391e;
import com.mbridge.msdk.video.signal.p338a.C17392f;
import com.mbridge.msdk.video.signal.p338a.C17393g;
import com.mbridge.msdk.video.signal.p338a.C17394h;

/* JADX INFO: renamed from: com.mbridge.msdk.video.signal.factory.a */
/* JADX INFO: loaded from: classes9.dex */
public class C17502a implements IJSFactory {

    /* JADX INFO: renamed from: a */
    protected InterfaceC17405b f127030a;

    /* JADX INFO: renamed from: b */
    protected InterfaceC17499d f127031b;

    /* JADX INFO: renamed from: c */
    protected InterfaceC17507j f127032c;

    /* JADX INFO: renamed from: d */
    protected InterfaceC17504g f127033d;

    /* JADX INFO: renamed from: e */
    protected InterfaceC17501f f127034e;

    /* JADX INFO: renamed from: f */
    protected InterfaceC17506i f127035f;

    /* JADX INFO: renamed from: g */
    protected InterfaceC17406c f127036g;

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public InterfaceC17405b getActivityProxy() {
        if (this.f127030a == null) {
            this.f127030a = new C17388b();
        }
        return this.f127030a;
    }

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public InterfaceC17506i getIJSRewardVideoV1() {
        if (this.f127035f == null) {
            this.f127035f = new C17393g();
        }
        return this.f127035f;
    }

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public InterfaceC17406c getJSBTModule() {
        if (this.f127036g == null) {
            this.f127036g = new C17389c();
        }
        return this.f127036g;
    }

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public InterfaceC17499d getJSCommon() {
        if (this.f127031b == null) {
            this.f127031b = new C17390d();
        }
        return this.f127031b;
    }

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public InterfaceC17501f getJSContainerModule() {
        if (this.f127034e == null) {
            this.f127034e = new C17391e();
        }
        return this.f127034e;
    }

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public InterfaceC17504g getJSNotifyProxy() {
        if (this.f127033d == null) {
            this.f127033d = new C17392f();
        }
        return this.f127033d;
    }

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public InterfaceC17507j getJSVideoModule() {
        if (this.f127032c == null) {
            this.f127032c = new C17394h();
        }
        return this.f127032c;
    }
}
