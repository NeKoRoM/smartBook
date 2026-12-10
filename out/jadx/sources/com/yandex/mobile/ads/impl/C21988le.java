package com.yandex.mobile.ads.impl;

import android.media.AudioManager;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.dataflow.qual.Pure;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.le */
/* JADX INFO: loaded from: classes6.dex */
public final class C21988le {
    @EnsuresNonNull
    @Pure
    /* JADX INFO: renamed from: a */
    public static Object m138526a(@Nullable AudioManager audioManager) {
        if (audioManager != null) {
            return audioManager;
        }
        throw new IllegalStateException();
    }

    @EnsuresNonNull
    @Pure
    /* JADX INFO: renamed from: a */
    public static <T> T m138527a(@Nullable T t2) {
        t2.getClass();
        return t2;
    }

    @EnsuresNonNull
    @Pure
    /* JADX INFO: renamed from: a */
    public static String m138528a(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException();
        }
        return str;
    }

    @Pure
    /* JADX INFO: renamed from: a */
    public static void m138529a(int i3, int i4) {
        if (i3 < 0 || i3 >= i4) {
            throw new IndexOutOfBoundsException();
        }
    }

    @Pure
    /* JADX INFO: renamed from: a */
    public static void m138530a(String str, boolean z2) {
        if (!z2) {
            throw new IllegalArgumentException(String.valueOf(str));
        }
    }

    @Pure
    /* JADX INFO: renamed from: a */
    public static void m138531a(boolean z2) {
        if (!z2) {
            throw new IllegalArgumentException();
        }
    }

    @Pure
    /* JADX INFO: renamed from: b */
    public static void m138532b(boolean z2) {
        if (!z2) {
            throw new IllegalStateException();
        }
    }
}
