package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.ReporterConfig;
import io.appmetrica.analytics.coreapi.internal.backport.Provider;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.jh */
/* JADX INFO: loaded from: classes.dex */
public final class C24216jh implements Provider {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24329o0 f165106a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f165107b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ReporterConfig f165108c;

    public C24216jh(C24329o0 c24329o0, Context context, ReporterConfig reporterConfig) {
        this.f165106a = c24329o0;
        this.f165107b = context;
        this.f165108c = reporterConfig;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.backport.Provider
    public final Object get() {
        return C24606yh.m145974a(this.f165106a, this.f165107b, this.f165108c);
    }
}
