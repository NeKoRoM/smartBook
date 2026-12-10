package com.yandex.mobile.ads.impl;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class kg0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private static final jg0 f154650a = new jg0(dj1.EnumC21483b.f151545S, dj1.EnumC21483b.f151544R, dj1.EnumC21483b.f151546T, dj1.EnumC21483b.f151547U);

    /* JADX INFO: renamed from: b */
    @NotNull
    private static final jg0 f154651b = new jg0(dj1.EnumC21483b.f151575y, dj1.EnumC21483b.f151574x, dj1.EnumC21483b.f151576z, dj1.EnumC21483b.f151527A);

    @NotNull
    /* JADX INFO: renamed from: a */
    public static jg0 m138201a(@NotNull EnumC22231p8 adStructureType) {
        Intrinsics.m151744j(adStructureType, "adStructureType");
        int iOrdinal = adStructureType.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            return f154650a;
        }
        if (iOrdinal == 2) {
            return f154651b;
        }
        throw new NoWhenBranchMatchedException();
    }
}
