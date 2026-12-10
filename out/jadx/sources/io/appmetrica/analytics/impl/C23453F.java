package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.backport.Provider;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.F */
/* JADX INFO: loaded from: classes13.dex */
public final class C23453F implements Provider {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f163209a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC23878Wh f163210b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C23477G f163211c;

    public C23453F(C23477G c23477g, Context context, InterfaceC23878Wh interfaceC23878Wh) {
        this.f163211c = c23477g;
        this.f163209a = context;
        this.f163210b = interfaceC23878Wh;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.backport.Provider
    public final Object get() {
        return this.f163211c.f163252a.mo144055a(this.f163209a, this.f163210b);
    }
}
