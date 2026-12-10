package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: classes9.dex */
public final class kv1 implements oq0 {

    /* JADX INFO: renamed from: b */
    private final InterfaceC22899zm f154801b;

    /* JADX INFO: renamed from: c */
    private boolean f154802c;

    /* JADX INFO: renamed from: d */
    private long f154803d;

    /* JADX INFO: renamed from: e */
    private long f154804e;

    /* JADX INFO: renamed from: f */
    private ac1 f154805f = ac1.f149883e;

    public kv1(vw1 vw1Var) {
        this.f154801b = vw1Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m138323a() {
        if (this.f154802c) {
            return;
        }
        this.f154804e = this.f154801b.mo142258b();
        this.f154802c = true;
    }

    /* JADX INFO: renamed from: a */
    public final void m138324a(long j3) {
        this.f154803d = j3;
        if (this.f154802c) {
            this.f154804e = this.f154801b.mo142258b();
        }
    }

    @Override // com.yandex.mobile.ads.impl.oq0
    /* JADX INFO: renamed from: a */
    public final void mo138325a(ac1 ac1Var) {
        if (this.f154802c) {
            m138324a(mo138327o());
        }
        this.f154805f = ac1Var;
    }

    /* JADX INFO: renamed from: b */
    public final void m138326b() {
        if (this.f154802c) {
            m138324a(mo138327o());
            this.f154802c = false;
        }
    }

    @Override // com.yandex.mobile.ads.impl.oq0
    public final ac1 getPlaybackParameters() {
        return this.f154805f;
    }

    @Override // com.yandex.mobile.ads.impl.oq0
    /* JADX INFO: renamed from: o */
    public final long mo138327o() {
        long j3 = this.f154803d;
        if (!this.f154802c) {
            return j3;
        }
        long jMo142258b = this.f154801b.mo142258b() - this.f154804e;
        ac1 ac1Var = this.f154805f;
        return j3 + (ac1Var.f149884b == 1.0f ? u12.m141286a(jMo142258b) : ac1Var.m133905a(jMo142258b));
    }
}
