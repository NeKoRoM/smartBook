package com.yandex.mobile.ads.impl;

import android.util.Log;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class tk0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private static final vw0 f158823a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private static final String f158824b;

    /* JADX INFO: renamed from: c */
    private static boolean f158825c;

    static {
        int i3 = vw0.f160338d;
        f158823a = vw0.C22660a.m142255a();
        f158824b = "YandexAds";
        f158825c = true;
    }

    /* JADX INFO: renamed from: a */
    private static String m141120a(String str) {
        return "[Integration] " + str;
    }

    @JvmStatic
    /* JADX INFO: renamed from: a */
    public static final void m141121a(@NotNull String format, @NotNull Object... args) {
        Intrinsics.m151744j(format, "format");
        Intrinsics.m151744j(args, "args");
        if (f158825c || lw0.f155242a.m138663a()) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.f175975a;
            Locale locale = Locale.US;
            Object[] objArrCopyOf = Arrays.copyOf(args, args.length);
            String str = String.format(locale, format, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
            Intrinsics.m151743i(str, "format(...)");
            String strM141120a = m141120a(str);
            if (f158825c) {
                Log.e(f158824b, strM141120a);
            }
            if (lw0.f155242a.m138663a()) {
                f158823a.m142252a(kw0.f154810d, f158824b, strM141120a);
            }
        }
    }

    @JvmStatic
    /* JADX INFO: renamed from: a */
    public static final void m141122a(boolean z2) {
        f158825c = z2;
    }

    @JvmStatic
    /* JADX INFO: renamed from: b */
    public static final void m141123b(@NotNull String format, @NotNull Object... args) {
        Intrinsics.m151744j(format, "format");
        Intrinsics.m151744j(args, "args");
        if (f158825c || lw0.f155242a.m138663a()) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.f175975a;
            Locale locale = Locale.US;
            Object[] objArrCopyOf = Arrays.copyOf(args, args.length);
            String str = String.format(locale, format, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
            Intrinsics.m151743i(str, "format(...)");
            String strM141120a = m141120a(str);
            if (f158825c) {
                Log.i(f158824b, strM141120a);
            }
            if (lw0.f155242a.m138663a()) {
                f158823a.m142252a(kw0.f154808b, f158824b, strM141120a);
            }
        }
    }

    @JvmStatic
    /* JADX INFO: renamed from: c */
    public static final void m141124c(@NotNull String format, @NotNull Object... args) {
        Intrinsics.m151744j(format, "format");
        Intrinsics.m151744j(args, "args");
        if (f158825c || lw0.f155242a.m138663a()) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.f175975a;
            Locale locale = Locale.US;
            Object[] objArrCopyOf = Arrays.copyOf(args, args.length);
            String str = String.format(locale, format, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
            Intrinsics.m151743i(str, "format(...)");
            String strM141120a = m141120a(str);
            if (f158825c) {
                Log.w(f158824b, strM141120a);
            }
            if (lw0.f155242a.m138663a()) {
                f158823a.m142252a(kw0.f154809c, f158824b, strM141120a);
            }
        }
    }
}
