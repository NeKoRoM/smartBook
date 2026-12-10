package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class yu1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f161571a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final i42<tj0> f161572b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C22680wa f161573c;

    public yu1(@NotNull Context context, @NotNull i42<tj0> videoAdInfo) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        this.f161571a = context;
        this.f161572b = videoAdInfo;
        this.f161573c = new C22680wa(videoAdInfo.m137225g());
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final InterfaceC22342qw m143347a() {
        int iOrdinal = new cv1(this.f161573c).m135085a(this.f161572b).ordinal();
        if (iOrdinal == 0) {
            return new C22791xx(this.f161571a);
        }
        if (iOrdinal == 1) {
            return new C22719wx(this.f161571a);
        }
        if (iOrdinal == 2) {
            return new C21374bx();
        }
        throw new NoWhenBranchMatchedException();
    }
}
