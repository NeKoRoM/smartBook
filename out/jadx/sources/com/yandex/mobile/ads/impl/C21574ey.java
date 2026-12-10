package com.yandex.mobile.ads.impl;

import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ey */
/* JADX INFO: loaded from: classes4.dex */
public final class C21574ey implements pu1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final a f152203a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private pu1 f152204b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ey$a */
    /* JADX INFO: loaded from: classes5.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        boolean mo134865a(@NotNull SSLSocket sSLSocket);

        @NotNull
        /* JADX INFO: renamed from: b */
        C21462dc mo134866b(@NotNull SSLSocket sSLSocket);
    }

    public C21574ey(@NotNull C21400cc socketAdapterFactory) {
        Intrinsics.m151744j(socketAdapterFactory, "socketAdapterFactory");
        this.f152203a = socketAdapterFactory;
    }

    @Override // com.yandex.mobile.ads.impl.pu1
    /* JADX INFO: renamed from: a */
    public final void mo135346a(@NotNull SSLSocket sslSocket, @Nullable String str, @NotNull List<? extends fg1> protocols) {
        pu1 pu1Var;
        Intrinsics.m151744j(sslSocket, "sslSocket");
        Intrinsics.m151744j(protocols, "protocols");
        synchronized (this) {
            try {
                if (this.f152204b == null && this.f152203a.mo134865a(sslSocket)) {
                    this.f152204b = this.f152203a.mo134866b(sslSocket);
                }
                pu1Var = this.f152204b;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (pu1Var != null) {
            pu1Var.mo135346a(sslSocket, str, protocols);
        }
    }

    @Override // com.yandex.mobile.ads.impl.pu1
    /* JADX INFO: renamed from: a */
    public final boolean mo135347a() {
        return true;
    }

    @Override // com.yandex.mobile.ads.impl.pu1
    /* JADX INFO: renamed from: a */
    public final boolean mo135348a(@NotNull SSLSocket sslSocket) {
        Intrinsics.m151744j(sslSocket, "sslSocket");
        return this.f152203a.mo134865a(sslSocket);
    }

    @Override // com.yandex.mobile.ads.impl.pu1
    @Nullable
    /* JADX INFO: renamed from: b */
    public final String mo135349b(@NotNull SSLSocket sslSocket) {
        pu1 pu1Var;
        Intrinsics.m151744j(sslSocket, "sslSocket");
        synchronized (this) {
            try {
                if (this.f152204b == null && this.f152203a.mo134865a(sslSocket)) {
                    this.f152204b = this.f152203a.mo134866b(sslSocket);
                }
                pu1Var = this.f152204b;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (pu1Var != null) {
            return pu1Var.mo135349b(sslSocket);
        }
        return null;
    }
}
