package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class dc0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f151416a;

    public dc0(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        this.f151416a = context;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final InterfaceC22335qq m135353a(@NotNull EnumC22870z1 requestPolicy) {
        Intrinsics.m151744j(requestPolicy, "requestPolicy");
        int iOrdinal = requestPolicy.ordinal();
        if (iOrdinal == 0) {
            return new kx1();
        }
        if (iOrdinal == 1) {
            return new ud0(this.f151416a, om1.m139494a());
        }
        throw new NoWhenBranchMatchedException();
    }
}
