package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class lb1 extends AbstractC22190oi<d71> {

    /* JADX INFO: renamed from: w */
    private static final int f155033w = (int) TimeUnit.SECONDS.toMillis(10);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lb1(@NotNull Context context, @NotNull String url, @NotNull AbstractC22190oi.a<d71> listener) {
        super(context, 0, url, listener);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(url, "url");
        Intrinsics.m151744j(listener, "listener");
        m138507a(context);
    }

    /* JADX INFO: renamed from: a */
    private final void m138507a(Context context) {
        Integer numM141497B;
        Intrinsics.m151744j(context, "context");
        int i3 = wp1.f160607l;
        un1 un1VarM142488a = wp1.C22708a.m142505a().m142488a(context);
        m138242a(new C22468sx(1.0f, f155033w, (un1VarM142488a == null || (numM141497B = un1VarM142488a.m141497B()) == null) ? 0 : numM141497B.intValue()));
    }

    @Override // com.yandex.mobile.ads.impl.kj1
    @NotNull
    /* JADX INFO: renamed from: a */
    protected final kk1<d71> mo134636a(@NotNull d71 response) {
        Intrinsics.m151744j(response, "response");
        kk1<d71> kk1VarM138271a = kk1.m138271a(response, sd0.m140693a(response));
        Intrinsics.m151743i(kk1VarM138271a, "success(...)");
        return kk1VarM138271a;
    }
}
