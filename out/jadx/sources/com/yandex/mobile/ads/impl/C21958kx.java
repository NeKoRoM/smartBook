package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.kx */
/* JADX INFO: loaded from: classes9.dex */
final class C21958kx implements oq0 {

    /* JADX INFO: renamed from: b */
    private final kv1 f154812b;

    /* JADX INFO: renamed from: c */
    private final a f154813c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private ni1 f154814d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private oq0 f154815e;

    /* JADX INFO: renamed from: f */
    private boolean f154816f = true;

    /* JADX INFO: renamed from: g */
    private boolean f154817g;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.kx$a */
    /* JADX INFO: loaded from: classes12.dex */
    public interface a {
    }

    public C21958kx(a aVar, vw1 vw1Var) {
        this.f154813c = aVar;
        this.f154812b = new kv1(vw1Var);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005b  */
    /* JADX INFO: renamed from: a */
    public final long m138328a(boolean z2) {
        ac1 playbackParameters;
        ni1 ni1Var = this.f154814d;
        if (ni1Var == null || ni1Var.mo116255a() || (!this.f154814d.mo116256d() && (z2 || this.f154814d.mo139147e()))) {
            this.f154816f = true;
            if (this.f154817g) {
                this.f154812b.m138323a();
            }
        } else {
            oq0 oq0Var = this.f154815e;
            oq0Var.getClass();
            long jMo138327o = oq0Var.mo138327o();
            if (!this.f154816f) {
                this.f154812b.m138324a(jMo138327o);
                playbackParameters = oq0Var.getPlaybackParameters();
                if (!playbackParameters.equals(this.f154812b.getPlaybackParameters())) {
                    this.f154812b.mo138325a(playbackParameters);
                    ((a30) this.f154813c).m133765a(playbackParameters);
                }
            } else if (jMo138327o < this.f154812b.mo138327o()) {
                this.f154812b.m138326b();
            } else {
                this.f154816f = false;
                if (this.f154817g) {
                    this.f154812b.m138323a();
                }
                this.f154812b.m138324a(jMo138327o);
                playbackParameters = oq0Var.getPlaybackParameters();
                if (!playbackParameters.equals(this.f154812b.getPlaybackParameters())) {
                    this.f154812b.mo138325a(playbackParameters);
                    ((a30) this.f154813c).m133765a(playbackParameters);
                }
            }
        }
        return mo138327o();
    }

    /* JADX INFO: renamed from: a */
    public final void m138329a() {
        this.f154817g = true;
        this.f154812b.m138323a();
    }

    /* JADX INFO: renamed from: a */
    public final void m138330a(long j3) {
        this.f154812b.m138324a(j3);
    }

    @Override // com.yandex.mobile.ads.impl.oq0
    /* JADX INFO: renamed from: a */
    public final void mo138325a(ac1 ac1Var) {
        oq0 oq0Var = this.f154815e;
        if (oq0Var != null) {
            oq0Var.mo138325a(ac1Var);
            ac1Var = this.f154815e.getPlaybackParameters();
        }
        this.f154812b.mo138325a(ac1Var);
    }

    /* JADX INFO: renamed from: a */
    public final void m138331a(ni1 ni1Var) {
        if (ni1Var == this.f154814d) {
            this.f154815e = null;
            this.f154814d = null;
            this.f154816f = true;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m138332b() {
        this.f154817g = false;
        this.f154812b.m138326b();
    }

    /* JADX INFO: renamed from: b */
    public final void m138333b(ni1 ni1Var) throws t20 {
        oq0 oq0Var;
        oq0 oq0VarMo139153l = ni1Var.mo139153l();
        if (oq0VarMo139153l == null || oq0VarMo139153l == (oq0Var = this.f154815e)) {
            return;
        }
        if (oq0Var != null) {
            throw t20.m140935a(new IllegalStateException("Multiple renderer media clocks enabled."));
        }
        this.f154815e = oq0VarMo139153l;
        this.f154814d = ni1Var;
        ((qq0) oq0VarMo139153l).mo138325a(this.f154812b.getPlaybackParameters());
    }

    @Override // com.yandex.mobile.ads.impl.oq0
    public final ac1 getPlaybackParameters() {
        oq0 oq0Var = this.f154815e;
        return oq0Var != null ? oq0Var.getPlaybackParameters() : this.f154812b.getPlaybackParameters();
    }

    @Override // com.yandex.mobile.ads.impl.oq0
    /* JADX INFO: renamed from: o */
    public final long mo138327o() {
        if (this.f154816f) {
            return this.f154812b.mo138327o();
        }
        oq0 oq0Var = this.f154815e;
        oq0Var.getClass();
        return oq0Var.mo138327o();
    }
}
