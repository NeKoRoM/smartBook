package com.yandex.mobile.ads.impl;

import javax.net.ssl.SSLSocketFactory;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class m81 {

    /* JADX INFO: renamed from: a */
    private final int f155405a;

    /* JADX INFO: renamed from: b */
    private final int f155406b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private final SSLSocketFactory f155407c;

    public m81(int i3, int i4, @Nullable SSLSocketFactory sSLSocketFactory) {
        this.f155405a = i3;
        this.f155406b = i4;
        this.f155407c = sSLSocketFactory;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m81)) {
            return false;
        }
        m81 m81Var = (m81) obj;
        return this.f155405a == m81Var.f155405a && this.f155406b == m81Var.f155406b && Intrinsics.m151739e(this.f155407c, m81Var.f155407c);
    }

    public final int hashCode() {
        int iM137827a = jr1.m137827a(this.f155406b, this.f155405a * 31, 31);
        SSLSocketFactory sSLSocketFactory = this.f155407c;
        return iM137827a + (sSLSocketFactory == null ? 0 : sSLSocketFactory.hashCode());
    }

    @NotNull
    public final String toString() {
        return "OkHttpConfiguration(connectionTimeoutMs=" + this.f155405a + ", readTimeoutMs=" + this.f155406b + ", sslSocketFactory=" + this.f155407c + ")";
    }
}
