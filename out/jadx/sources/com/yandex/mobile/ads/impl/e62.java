package com.yandex.mobile.ads.impl;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Locale;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class e62 {
    @JvmStatic
    @Nullable
    /* JADX INFO: renamed from: a */
    public static final Long m135704a(@Nullable String str) {
        if (str == null) {
            return null;
        }
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("hh:mm:ss", Locale.US);
            return Long.valueOf(simpleDateFormat.parse(str).getTime() - simpleDateFormat.parse("00:00:00").getTime());
        } catch (ParseException unused) {
            dl0.m135498c(new Object[0]);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m135705a() {
        throw new IllegalArgumentException("AdBreak not set!");
    }

    @JvmStatic
    /* JADX INFO: renamed from: a */
    public static final void m135706a(@Nullable Object obj) {
        Intrinsics.m151744j("AdBreak", "fieldDescription");
        if (obj != null) {
            return;
        }
        m135705a();
        throw null;
    }

    @JvmStatic
    @Nullable
    /* JADX INFO: renamed from: b */
    public static final Integer m135707b(@Nullable String str) {
        if (str == null) {
            return null;
        }
        try {
            return Integer.valueOf(Integer.parseInt(str));
        } catch (NumberFormatException unused) {
            dl0.m135498c(new Object[0]);
            return null;
        }
    }
}
