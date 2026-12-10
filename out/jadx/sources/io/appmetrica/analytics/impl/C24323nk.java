package io.appmetrica.analytics.impl;

import android.telephony.TelephonyManager;
import io.appmetrica.analytics.coreapi.internal.backport.FunctionWithThrowable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.nk */
/* JADX INFO: loaded from: classes10.dex */
public final class C24323nk implements FunctionWithThrowable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24349ok f165435a;

    public C24323nk(C24349ok c24349ok) {
        this.f165435a = c24349ok;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.backport.FunctionWithThrowable
    public final Object apply(Object obj) {
        TelephonyManager telephonyManager = (TelephonyManager) obj;
        C24349ok c24349ok = this.f165435a;
        if (c24349ok.f165490b.hasPermission(c24349ok.f165489a, "android.permission.READ_PHONE_STATE")) {
            return Boolean.valueOf(telephonyManager.isNetworkRoaming());
        }
        return null;
    }
}
