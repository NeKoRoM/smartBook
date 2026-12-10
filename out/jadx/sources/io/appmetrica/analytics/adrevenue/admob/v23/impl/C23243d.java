package io.appmetrica.analytics.adrevenue.admob.v23.impl;

import androidx.annotation.NonNull;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.AdView;
import io.appmetrica.analytics.coreutils.internal.reflection.ReflectionUtils;
import io.appmetrica.analytics.modulesapi.internal.client.ClientContext;
import io.appmetrica.analytics.modulesapi.internal.client.adrevenue.ModuleAdType;

/* JADX INFO: renamed from: io.appmetrica.analytics.adrevenue.admob.v23.impl.d */
/* JADX INFO: loaded from: classes6.dex */
public final class C23243d extends AbstractC23244e {
    public C23243d(@NonNull C23241b c23241b, @NonNull ClientContext clientContext) {
        super(c23241b, clientContext);
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.client.adrevenue.ModuleAdRevenueProcessor
    public final boolean process(Object... objArr) {
        if (!ReflectionUtils.isArgumentsOfClasses(objArr, AdValue.class, AdView.class)) {
            return false;
        }
        AdValue adValue = (AdValue) objArr[0];
        AdView adView = (AdView) objArr[1];
        this.f162645a.getClass();
        m143900a(C23241b.m143899a(adValue, ModuleAdType.BANNER, adView.getResponseInfo(), adView.getAdUnitId()));
        return true;
    }
}
