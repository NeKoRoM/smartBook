package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class b91 {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static t22 m134259a(@Nullable t52 t52Var, @NotNull f52 videoAdPosition) {
        nd1 nd1Var;
        Intrinsics.m151744j(videoAdPosition, "videoAdPosition");
        Intrinsics.m151744j(videoAdPosition, "videoAdPosition");
        int iOrdinal = videoAdPosition.ordinal();
        if (iOrdinal == 0) {
            nd1Var = nd1.f155871c;
        } else if (iOrdinal == 1) {
            nd1Var = nd1.f155872d;
        } else if (iOrdinal != 2) {
            nd1Var = iOrdinal != 3 ? nd1.f155874f : nd1.f155874f;
        } else {
            nd1Var = nd1.f155873e;
        }
        if (t52Var != null) {
            t22 t22VarM140942a = t22.m140942a(t52Var.m140988a() / 1000, nd1Var);
            Intrinsics.m151741g(t22VarM140942a);
            return t22VarM140942a;
        }
        t22 t22VarM140943a = t22.m140943a(nd1Var);
        Intrinsics.m151741g(t22VarM140943a);
        return t22VarM140943a;
    }
}
