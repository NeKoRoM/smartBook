package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.os.StatFs;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes14.dex */
public final class jv0 {

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.jv0$a */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class C21887a {
        @JvmStatic
        /* JADX INFO: renamed from: a */
        public static long m137862a(@NotNull Context context, long j3, long j4) {
            long availableBlocks;
            Intrinsics.m151744j(context, "context");
            long jI = RangesKt.m151908i(j3, j4);
            try {
                StatFs statFs = new StatFs(C22792xy.m142886a(context, "").getAbsolutePath());
                availableBlocks = ((long) statFs.getAvailableBlocks()) * ((long) statFs.getBlockSize());
            } catch (IllegalArgumentException unused) {
                dl0.m135498c(new Object[0]);
                availableBlocks = jI;
            }
            long j5 = 100;
            return RangesKt.m151904e(RangesKt.m151908i((((long) 2) * availableBlocks) / j5, j4), RangesKt.m151908i(jI, (availableBlocks * ((long) 50)) / j5));
        }
    }

    /* JADX INFO: renamed from: a */
    public static long m137861a() {
        Runtime runtime = Runtime.getRuntime();
        return Runtime.getRuntime().maxMemory() - (runtime.totalMemory() - runtime.freeMemory());
    }
}
