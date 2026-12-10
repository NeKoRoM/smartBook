package com.yandex.mobile.ads.impl;

import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.zl */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractC22898zl {

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.zl$a */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class a {
        @NotNull
        /* JADX INFO: renamed from: a */
        public static AbstractC22898zl m143592a(@NotNull X509TrustManager trustManager) {
            Intrinsics.m151744j(trustManager, "trustManager");
            return qb1.f157237a.mo134308a(trustManager);
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public abstract List mo141419a(@NotNull String str, @NotNull List list) throws SSLPeerUnverifiedException;
}
