package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.AppMetricaConfig;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Tb */
/* JADX INFO: loaded from: classes11.dex */
public final class C23800Tb extends AbstractC23787Sm {

    /* JADX INFO: renamed from: b */
    public final AppMetricaConfig f163875b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23800Tb(@NonNull InterfaceC23728Qa interfaceC23728Qa, @NonNull AppMetricaConfig appMetricaConfig) {
        super(interfaceC23728Qa);
        String str = appMetricaConfig.apiKey;
        this.f163875b = appMetricaConfig;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public final InterfaceC23751Ra m144623a() {
        return this.f163848a.mo143988a().mo143993b(this.f163875b);
    }
}
