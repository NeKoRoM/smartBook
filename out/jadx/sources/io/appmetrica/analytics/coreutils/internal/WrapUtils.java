package io.appmetrica.analytics.coreutils.internal;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.concurrent.TimeUnit;
import p004a2.AbstractC0270a;

/* JADX INFO: loaded from: classes6.dex */
public class WrapUtils {
    public static double getFiniteDoubleOrDefault(double d3, double d4) {
        return AbstractC0270a.m165a(d3) ? d3 : d4;
    }

    public static long getMillisOrDefault(@Nullable Long l2, @NonNull TimeUnit timeUnit, long j3) {
        return l2 == null ? j3 : timeUnit.toMillis(l2.longValue());
    }

    @NonNull
    public static <T> T getOrDefault(@Nullable T t2, @NonNull T t3) {
        return t2 == null ? t3 : t2;
    }

    @NonNull
    public static String getOrDefaultIfEmpty(@Nullable String str, @NonNull String str2) {
        return TextUtils.isEmpty(str) ? str2 : str;
    }

    @Nullable
    public static <T> T getOrDefaultNullable(@Nullable T t2, @Nullable T t3) {
        return t2 == null ? t3 : t2;
    }

    @Nullable
    public static String getOrDefaultNullableIfEmpty(@Nullable String str, @Nullable String str2) {
        return TextUtils.isEmpty(str) ? str2 : str;
    }

    @NonNull
    public static <T> String wrapToTag(@Nullable T t2) {
        if (t2 == null) {
            return "<null>";
        }
        return t2.toString().isEmpty() ? "<empty>" : t2.toString();
    }
}
