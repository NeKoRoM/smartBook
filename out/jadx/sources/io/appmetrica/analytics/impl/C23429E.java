package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.backport.Provider;
import io.appmetrica.analytics.coreapi.internal.identifiers.AdTrackingInfoResult;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.E */
/* JADX INFO: loaded from: classes12.dex */
public final class C23429E implements Provider {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f163141a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C23477G f163142b;

    public C23429E(C23477G c23477g, Context context) {
        this.f163142b = c23477g;
        this.f163141a = context;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.backport.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final AdTrackingInfoResult get() {
        return this.f163142b.f163252a.mo144054a(this.f163141a);
    }
}
