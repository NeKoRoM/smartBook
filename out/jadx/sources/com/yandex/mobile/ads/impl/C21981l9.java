package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.l9 */
/* JADX INFO: loaded from: classes6.dex */
public final class C21981l9 {
    @JvmStatic
    /* JADX INFO: renamed from: a */
    public static final boolean m138499a(@NotNull Context context, @NotNull ms1 adSize) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adSize, "adSize");
        return adSize.mo138967c(context) <= w92.m142371b(context) && adSize.mo138964a(context) <= w92.m142373c(context);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0052  */
    /* JADX WARN: Code duplicated, block: B:21:0x0054  */
    @JvmStatic
    /* JADX INFO: renamed from: a */
    public static final boolean m138500a(@NotNull Context context, @NotNull ms1 sizeInfo, @NotNull ms1 containerSizeInfo) {
        boolean z2;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sizeInfo, "sizeInfo");
        Intrinsics.m151744j(containerSizeInfo, "containerSizeInfo");
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sizeInfo, "sizeInfo");
        Intrinsics.m151744j(containerSizeInfo, "containerSizeInfo");
        int iMo138967c = containerSizeInfo.mo138967c(context);
        int iMo138964a = containerSizeInfo.mo138964a(context);
        int iMo138967c2 = sizeInfo.mo138967c(context);
        int iMo138964a2 = sizeInfo.mo138964a(context);
        int iOrdinal = containerSizeInfo.mo138965a().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                if (iMo138967c2 <= iMo138967c || iMo138967c <= 0 || (iMo138964a2 > iMo138964a && iMo138964a != 0)) {
                    z2 = false;
                } else {
                    z2 = true;
                }
            } else if (iOrdinal == 2) {
                z2 = true;
            } else {
                if (iOrdinal != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                if (iMo138967c2 <= iMo138967c) {
                }
                z2 = false;
            }
        } else if (iMo138967c2 > iMo138967c || iMo138967c <= 0 || iMo138964a2 > iMo138964a) {
            z2 = false;
        } else {
            z2 = true;
        }
        return z2 && m138501b(context, sizeInfo);
    }

    @JvmStatic
    /* JADX INFO: renamed from: b */
    public static final boolean m138501b(@NotNull Context context, @NotNull ms1 adSize) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adSize, "adSize");
        return adSize.mo138967c(context) <= w92.m142373c(context) && adSize.mo138964a(context) <= w92.m142371b(context);
    }
}
