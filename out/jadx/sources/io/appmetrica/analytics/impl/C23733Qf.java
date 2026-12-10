package io.appmetrica.analytics.impl;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.identifiers.AdTrackingInfo;
import io.appmetrica.analytics.coreapi.internal.identifiers.AdTrackingInfoResult;
import io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus;
import io.appmetrica.analytics.coreutils.internal.reflection.ReflectionUtils;
import io.appmetrica.analytics.identifiers.internal.AdvIdentifiersProvider;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Qf */
/* JADX INFO: loaded from: classes.dex */
public final class C23733Qf implements InterfaceC23404D {

    /* JADX INFO: renamed from: a */
    public final String f163760a;

    /* JADX INFO: renamed from: b */
    public final C23709Pf f163761b;

    public C23733Qf(@NonNull String str) {
        this(str, new C23709Pf());
    }

    public C23733Qf(String str, C23709Pf c23709Pf) {
        this.f163760a = str;
        this.f163761b = c23709Pf;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23404D
    @NonNull
    /* JADX INFO: renamed from: a */
    public final AdTrackingInfoResult mo144054a(@NonNull Context context) {
        return mo144055a(context, new C24446sd());
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23404D
    @NonNull
    /* JADX INFO: renamed from: a */
    public final AdTrackingInfoResult mo144055a(@NonNull Context context, @NonNull InterfaceC23878Wh interfaceC23878Wh) {
        AdTrackingInfoResult adTrackingInfoResult;
        AdTrackingInfoResult adTrackingInfoResult2;
        if (ReflectionUtils.detectClassExists("io.appmetrica.analytics.identifiers.internal.AdvIdentifiersProvider")) {
            C23476Fm c23476Fm = (C23476Fm) interfaceC23878Wh;
            c23476Fm.f163251c = 0;
            adTrackingInfoResult = null;
            while (c23476Fm.m144174b()) {
                try {
                    return m144496b(context);
                } catch (InvocationTargetException e3) {
                    String message = e3.getTargetException() != null ? e3.getTargetException().getMessage() : null;
                    adTrackingInfoResult2 = new AdTrackingInfoResult(null, IdentifierStatus.UNKNOWN, "exception while fetching " + this.f163760a + " adv_id: " + message);
                    adTrackingInfoResult = adTrackingInfoResult2;
                    try {
                        Thread.sleep(((C23476Fm) interfaceC23878Wh).f163250b);
                    } catch (InterruptedException unused) {
                    }
                } catch (Throwable th) {
                    adTrackingInfoResult2 = new AdTrackingInfoResult(null, IdentifierStatus.UNKNOWN, "exception while fetching " + this.f163760a + " adv_id: " + th.getMessage());
                    adTrackingInfoResult = adTrackingInfoResult2;
                    Thread.sleep(((C23476Fm) interfaceC23878Wh).f163250b);
                }
            }
        } else {
            adTrackingInfoResult = new AdTrackingInfoResult(null, IdentifierStatus.IDENTIFIER_PROVIDER_UNAVAILABLE, "Module io.appmetrica.analytics:analytics-identifiers does not exist");
        }
        return adTrackingInfoResult == null ? new AdTrackingInfoResult() : adTrackingInfoResult;
    }

    /* JADX INFO: renamed from: b */
    public final AdTrackingInfoResult m144496b(Context context) throws NoSuchMethodException {
        int i3 = AdvIdentifiersProvider.f162931a;
        Method method = AdvIdentifiersProvider.class.getMethod("requestIdentifiers", Context.class, Bundle.class);
        Bundle bundle = new Bundle();
        bundle.putString("io.appmetrica.analytics.identifiers.extra.PROVIDER", this.f163760a);
        C23709Pf c23709Pf = this.f163761b;
        Object[] objArr = {context, bundle};
        AdTrackingInfo adTrackingInfo = null;
        Bundle bundle2 = (Bundle) method.invoke(null, objArr);
        c23709Pf.getClass();
        if (bundle2 == null) {
            return null;
        }
        Bundle bundle3 = bundle2.getBundle("io.appmetrica.analytics.identifiers.extra.TRACKING_INFO");
        if (bundle3 != null) {
            Object obj = AbstractC23360B5.f162991a.get(bundle3.getString("io.appmetrica.analytics.identifiers.extra.PROVIDER"));
            if (obj == null) {
                throw new IllegalArgumentException(("Provider " + bundle3.getString("io.appmetrica.analytics.identifiers.extra.PROVIDER") + " is invalid").toString());
            }
            adTrackingInfo = new AdTrackingInfo((AdTrackingInfo.Provider) obj, bundle3.getString("io.appmetrica.analytics.identifiers.extra.ID"), bundle3.containsKey("io.appmetrica.analytics.identifiers.extra.LIMITED") ? Boolean.valueOf(bundle3.getBoolean("io.appmetrica.analytics.identifiers.extra.LIMITED")) : null);
        }
        return new AdTrackingInfoResult(adTrackingInfo, IdentifierStatus.INSTANCE.from(bundle2.getString("io.appmetrica.analytics.identifiers.extra.STATUS")), bundle2.getString("io.appmetrica.analytics.identifiers.extra.ERROR_MESSAGE"));
    }
}
