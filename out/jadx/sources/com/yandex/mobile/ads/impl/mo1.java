package com.yandex.mobile.ads.impl;

import android.content.Context;
import javax.net.ssl.SSLSocketFactory;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class mo1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final pm1 f155606a;

    public mo1(@NotNull pm1 sslSocketFactoryCreator) {
        Intrinsics.m151744j(sslSocketFactoryCreator, "sslSocketFactoryCreator");
        this.f155606a = sslSocketFactoryCreator;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final no1 m138922a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        String strMo140218a = C22119nb.m139094a().mo140218a();
        SSLSocketFactory sSLSocketFactoryMo139842a = this.f155606a.mo139842a(context);
        int i3 = wp1.f160607l;
        un1 un1VarM142488a = wp1.C22708a.m142505a().m142488a(context);
        return new no1(strMo140218a, sSLSocketFactoryMo139842a, un1VarM142488a != null && un1VarM142488a.m141549n0());
    }
}
