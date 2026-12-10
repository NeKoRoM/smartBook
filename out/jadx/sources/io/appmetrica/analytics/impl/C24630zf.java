package io.appmetrica.analytics.impl;

import android.content.Context;
import androidx.annotation.NonNull;
import com.android.installreferrer.api.InstallReferrerClient;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.zf */
/* JADX INFO: loaded from: classes14.dex */
public final class C24630zf implements InterfaceC23608La {

    /* JADX INFO: renamed from: a */
    public final InstallReferrerClient f166064a;

    /* JADX INFO: renamed from: b */
    public final ICommonExecutor f166065b;

    public C24630zf(@NonNull Context context, @NonNull ICommonExecutor iCommonExecutor) throws Throwable {
        this(InstallReferrerClient.newBuilder(context).build(), iCommonExecutor);
    }

    public C24630zf(InstallReferrerClient installReferrerClient, ICommonExecutor iCommonExecutor) {
        this.f166064a = installReferrerClient;
        this.f166065b = iCommonExecutor;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23608La
    /* JADX INFO: renamed from: a */
    public final void mo144347a(@NonNull InterfaceC23565Jf interfaceC23565Jf) throws Throwable {
        this.f166064a.startConnection(new C24578xf(this, interfaceC23565Jf));
    }
}
