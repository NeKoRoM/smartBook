package io.appmetrica.analytics.impl;

import android.content.Context;
import javax.net.ssl.SSLSocketFactory;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Bk */
/* JADX INFO: loaded from: classes5.dex */
public final class C23375Bk implements InterfaceC23767S2 {

    /* JADX INFO: renamed from: a */
    public final Context f163012a;

    public C23375Bk(@NotNull Context context) {
        this.f163012a = context;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final Context m143996a() {
        return this.f163012a;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23767S2, io.appmetrica.analytics.impl.InterfaceC24272ll
    /* JADX INFO: renamed from: a */
    public final void mo143955a(@NotNull C24139gl c24139gl) {
    }

    @Override // io.appmetrica.analytics.coreapi.internal.p387io.SslSocketFactoryProvider
    @Nullable
    public final SSLSocketFactory getSslSocketFactory() {
        return null;
    }
}
