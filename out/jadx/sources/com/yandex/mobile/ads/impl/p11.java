package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
public final class p11 implements vj1<s11> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final vk1<s11> f156552a;

    public /* synthetic */ p11(Context context, hj1 hj1Var) {
        this(context, hj1Var, new w11(context, hj1Var));
    }

    public p11(@NotNull Context context, @NotNull hj1 reporter, @NotNull vk1<s11> nativeAdResponseParser) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(nativeAdResponseParser, "nativeAdResponseParser");
        this.f156552a = nativeAdResponseParser;
    }

    @Override // com.yandex.mobile.ads.impl.vj1
    /* JADX INFO: renamed from: a */
    public final s11 mo135882a(d71 networkResponse) {
        Intrinsics.m151744j(networkResponse, "networkResponse");
        return this.f156552a.mo137077a(networkResponse);
    }

    @Override // com.yandex.mobile.ads.impl.vj1
    /* JADX INFO: renamed from: a */
    public final boolean mo135883a() {
        return true;
    }
}
