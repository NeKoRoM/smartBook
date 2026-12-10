package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class n41 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final w11 f155794a;

    public /* synthetic */ n41(Context context, hj1 hj1Var) {
        this(context, hj1Var, new w11(context, hj1Var));
    }

    public n41(@NotNull Context context, @NotNull hj1 reporter, @NotNull w11 nativeAdResponseParser) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(nativeAdResponseParser, "nativeAdResponseParser");
        this.f155794a = nativeAdResponseParser;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final s11 m139027a(@NotNull C21976l7<String> adResponse) {
        Intrinsics.m151744j(adResponse, "adResponse");
        String strM138399E = adResponse.m138399E();
        if (strM138399E == null || strM138399E.length() == 0) {
            return null;
        }
        return this.f155794a.m142277a(strM138399E);
    }
}
