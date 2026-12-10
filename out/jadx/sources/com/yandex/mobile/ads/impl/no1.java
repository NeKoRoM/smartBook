package com.yandex.mobile.ads.impl;

import javax.net.ssl.SSLSocketFactory;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class no1 implements InterfaceC21568et.a {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final String f155976a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final SSLSocketFactory f155977b;

    /* JADX INFO: renamed from: c */
    private final boolean f155978c;

    public no1(@NotNull String userAgent, @Nullable SSLSocketFactory sSLSocketFactory, boolean z2) {
        Intrinsics.m151744j(userAgent, "userAgent");
        this.f155976a = userAgent;
        this.f155977b = sSLSocketFactory;
        this.f155978c = z2;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21568et.a
    @NotNull
    /* JADX INFO: renamed from: a */
    public final InterfaceC21568et mo135984a() {
        if (!this.f155978c) {
            return new ko1(this.f155976a, new qd0(), this.f155977b);
        }
        int i3 = l81.f155018c;
        return new o81(l81.m138496a(8000, 8000, this.f155977b), this.f155976a, new qd0());
    }
}
