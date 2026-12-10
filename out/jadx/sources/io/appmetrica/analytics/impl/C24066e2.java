package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.e2 */
/* JADX INFO: loaded from: classes11.dex */
public final class C24066e2 {

    /* JADX INFO: renamed from: a */
    public final C23848Vb f164630a;

    /* JADX INFO: renamed from: b */
    public final ICommonExecutor f164631b;

    /* JADX INFO: renamed from: c */
    public final long f164632c;

    /* JADX INFO: renamed from: d */
    public boolean f164633d = true;

    /* JADX INFO: renamed from: e */
    public final Runnable f164634e = new Runnable() { // from class: io.appmetrica.analytics.impl.to
        @Override // java.lang.Runnable
        public final void run() {
            C24066e2.m145053a(this.f165795b);
        }
    };

    public C24066e2(C23848Vb c23848Vb, IHandlerExecutor iHandlerExecutor, long j3) {
        this.f164630a = c23848Vb;
        this.f164631b = iHandlerExecutor;
        this.f164632c = j3;
    }

    /* JADX INFO: renamed from: a */
    public static final void m145053a(C24066e2 c24066e2) {
        C23872Wb c23872Wb = c24066e2.f164630a.f163953a;
        C23663Nh c23663Nh = c23872Wb.f163747h;
        c23663Nh.f163621c.m144446a(c23872Wb.f163741b.f164186a);
    }
}
