package com.yandex.mobile.ads.impl;

import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class nf1 {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static String m139121a(long j3) {
        long jCeil = (long) Math.ceil(j3 / 1000);
        StringCompanionObject stringCompanionObject = StringCompanionObject.f175975a;
        String str = String.format(Locale.US, "%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(jCeil / 60), Long.valueOf(jCeil % 60)}, 2));
        Intrinsics.m151743i(str, "format(...)");
        return str;
    }
}
