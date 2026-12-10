package com.yandex.mobile.ads.impl;

import com.yandex.mobile.ads.common.AdTheme;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes11.dex */
public final class ck1 {

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ck1$a */
    /* JADX INFO: loaded from: classes5.dex */
    public /* synthetic */ class C21414a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f151051a;

        static {
            int[] iArr = new int[AdTheme.values().length];
            try {
                iArr[AdTheme.DARK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AdTheme.LIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f151051a = iArr;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static bk1 m134961a(@NotNull AdTheme adTheme) {
        Intrinsics.m151744j(adTheme, "adTheme");
        int i3 = C21414a.f151051a[adTheme.ordinal()];
        if (i3 == 1) {
            return bk1.f150462d;
        }
        if (i3 == 2) {
            return bk1.f150461c;
        }
        throw new NoWhenBranchMatchedException();
    }
}
