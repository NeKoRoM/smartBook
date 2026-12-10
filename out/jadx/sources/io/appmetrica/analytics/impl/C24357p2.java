package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.billinginterface.internal.config.BillingConfig;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.p2 */
/* JADX INFO: loaded from: classes8.dex */
public final class C24357p2 implements ProtobufConverter {
    @NonNull
    /* JADX INFO: renamed from: a */
    public final BillingConfig m145652a(@NonNull C24376pl c24376pl) {
        return new BillingConfig(c24376pl.f165537a, c24376pl.f165538b);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24376pl fromModel(@NonNull BillingConfig billingConfig) {
        C24376pl c24376pl = new C24376pl();
        c24376pl.f165537a = billingConfig.sendFrequencySeconds;
        c24376pl.f165538b = billingConfig.firstCollectingInappMaxAgeSeconds;
        return c24376pl;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    public final Object toModel(@NonNull Object obj) {
        C24376pl c24376pl = (C24376pl) obj;
        return new BillingConfig(c24376pl.f165537a, c24376pl.f165538b);
    }
}
