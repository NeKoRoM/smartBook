package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.ReporterConfig;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.mh */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC24294mh implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ReporterConfig f165355a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24606yh f165356b;

    public RunnableC24294mh(C24606yh c24606yh, ReporterConfig reporterConfig) {
        this.f165356b = c24606yh;
        this.f165355a = reporterConfig;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C24606yh c24606yh = this.f165356b;
        ReporterConfig reporterConfig = this.f165355a;
        C24329o0 c24329o0 = c24606yh.f165998a;
        Context context = c24606yh.f166001d;
        c24329o0.getClass();
        C24303n0.m145517a(context, false).m145544k().mo145748a(reporterConfig);
    }
}
