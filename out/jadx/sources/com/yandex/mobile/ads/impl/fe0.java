package com.yandex.mobile.ads.impl;

import android.content.Context;
import javax.net.ssl.SSLSocketFactory;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class fe0 {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static AbstractC22006li m136144a(@NotNull Context context, @Nullable ee0.InterfaceC21540b interfaceC21540b, @Nullable SSLSocketFactory sSLSocketFactory) {
        Intrinsics.m151744j(context, "context");
        int i3 = wp1.f160607l;
        un1 un1VarM142488a = wp1.C22708a.m142505a().m142488a(context);
        return (un1VarM142488a == null || !un1VarM142488a.m141549n0()) ? new ee0(interfaceC21540b, sSLSocketFactory) : new ge0(interfaceC21540b, sSLSocketFactory);
    }
}
