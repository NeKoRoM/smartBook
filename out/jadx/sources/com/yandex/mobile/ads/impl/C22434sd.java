package com.yandex.mobile.ads.impl;

import android.content.Context;
import io.appmetrica.analytics.AppMetrica;
import io.appmetrica.analytics.IReporter;
import io.appmetrica.analytics.ReporterConfig;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.sd */
/* JADX INFO: loaded from: classes2.dex */
final class C22434sd extends Lambda implements Function0<IReporter> {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ InterfaceC22122nc f158302b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ Context f158303c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ C22494td f158304d;

    /* JADX INFO: renamed from: e */
    final /* synthetic */ String f158305e;

    /* JADX INFO: renamed from: f */
    final /* synthetic */ jj1 f158306f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C22434sd(InterfaceC22122nc interfaceC22122nc, Context context, C22494td c22494td, String str, jj1 jj1Var) {
        super(0);
        this.f158302b = interfaceC22122nc;
        this.f158303c = context;
        this.f158304d = c22494td;
        this.f158305e = str;
        this.f158306f = jj1Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f158302b.mo138173a(this.f158303c);
        C22494td c22494td = this.f158304d;
        Context context = this.f158303c;
        String str = this.f158305e;
        jj1 jj1Var = this.f158306f;
        c22494td.getClass();
        try {
            ReporterConfig reporterConfigBuild = ReporterConfig.newConfigBuilder(str).withDataSendingEnabled(jj1Var.m137790a(context)).build();
            Intrinsics.m151743i(reporterConfigBuild, "build(...)");
            AppMetrica.activateReporter(context, reporterConfigBuild);
        } catch (Throwable unused) {
            dl0.m135498c(new Object[0]);
        }
        return AppMetrica.getReporter(this.f158303c, this.f158305e);
    }
}
