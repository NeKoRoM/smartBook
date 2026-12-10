package com.yandex.mobile.ads.impl;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.mt */
/* JADX INFO: loaded from: classes3.dex */
public final class C22090mt {

    /* JADX INFO: renamed from: a */
    @NotNull
    private static final a f155696a = new a();

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.mt$a */
    public static final class a extends ThreadLocal<DateFormat> {
        a() {
        }

        @Override // java.lang.ThreadLocal
        public final DateFormat initialValue() {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
            simpleDateFormat.setLenient(false);
            simpleDateFormat.setTimeZone(v12.f159685d);
            return simpleDateFormat;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final String m138970a(@NotNull Date date) {
        Intrinsics.m151744j(date, "<this>");
        String str = f155696a.get().format(date);
        Intrinsics.m151743i(str, "format(...)");
        return str;
    }
}
