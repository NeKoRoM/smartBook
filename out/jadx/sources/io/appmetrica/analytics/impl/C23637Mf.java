package io.appmetrica.analytics.impl;

import android.content.Context;
import com.android.installreferrer.api.InstallReferrerClient;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.coreutils.internal.reflection.ReflectionUtils;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Mf */
/* JADX INFO: loaded from: classes14.dex */
public final class C23637Mf {
    public C23637Mf(InterfaceC23608La interfaceC23608La) {
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC23608La m144388a(Context context, IHandlerExecutor iHandlerExecutor) {
        C24630zf c24630zf;
        if (ReflectionUtils.detectClassExists("com.android.installreferrer.api.InstallReferrerClient")) {
            try {
                c24630zf = new C24630zf(InstallReferrerClient.newBuilder(context).build(), iHandlerExecutor);
            } catch (Throwable unused) {
                c24630zf = null;
            }
        } else {
            c24630zf = null;
        }
        return c24630zf == null ? new C23613Lf() : c24630zf;
    }
}
