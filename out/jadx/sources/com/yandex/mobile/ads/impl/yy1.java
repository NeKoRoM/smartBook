package com.yandex.mobile.ads.impl;

import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public abstract class yy1 {

    /* JADX INFO: renamed from: a */
    @Nullable
    private InterfaceC22865a f161710a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private InterfaceC22835yg f161711b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.yy1$a */
    /* JADX INFO: loaded from: classes4.dex */
    public interface InterfaceC22865a {
        /* JADX INFO: renamed from: a */
        void mo133763a();
    }

    /* JADX INFO: renamed from: a */
    protected final InterfaceC22835yg m143454a() {
        InterfaceC22835yg interfaceC22835yg = this.f161711b;
        if (interfaceC22835yg != null) {
            return interfaceC22835yg;
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: renamed from: a */
    public abstract zy1 mo138924a(oi1[] oi1VarArr, sy1 sy1Var, ds0.C21498b c21498b, cy1 cy1Var) throws t20;

    /* JADX INFO: renamed from: a */
    public void mo143383a(C22443sf c22443sf) {
    }

    @CallSuper
    /* JADX INFO: renamed from: a */
    public final void m143455a(InterfaceC22865a interfaceC22865a, InterfaceC22835yg interfaceC22835yg) {
        this.f161710a = interfaceC22865a;
        this.f161711b = interfaceC22835yg;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo138925a(@Nullable Object obj);

    /* JADX INFO: renamed from: b */
    protected final void m143456b() {
        InterfaceC22865a interfaceC22865a = this.f161710a;
        if (interfaceC22865a != null) {
            interfaceC22865a.mo133763a();
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean m143457c() {
        return this instanceof C22863yx;
    }

    @CallSuper
    /* JADX INFO: renamed from: d */
    public void mo143384d() {
        this.f161710a = null;
        this.f161711b = null;
    }
}
