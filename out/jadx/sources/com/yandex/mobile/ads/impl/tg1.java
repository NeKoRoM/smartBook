package com.yandex.mobile.ads.impl;

import android.util.Log;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class tg1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private static final vw0 f158772a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f158773b = 0;

    static {
        int i3 = vw0.f160338d;
        f158772a = vw0.C22660a.m142255a();
    }

    /* JADX INFO: renamed from: a */
    public static void m141079a(@NotNull String format, @NotNull Object... args) {
        Intrinsics.m151744j(format, "format");
        Intrinsics.m151744j(args, "args");
        if (dl0.m135496a() || lw0.f155242a.m138663a()) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.f175975a;
            Locale locale = Locale.US;
            Object[] objArrCopyOf = Arrays.copyOf(args, args.length);
            String str = String.format(locale, format, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
            Intrinsics.m151743i(str, "format(...)");
            if (dl0.m135496a()) {
                Log.w("Yandex Mobile Ads", str);
            }
            if (lw0.f155242a.m138663a()) {
                f158772a.m142252a(kw0.f154809c, "Yandex Mobile Ads", str);
            }
        }
    }
}
