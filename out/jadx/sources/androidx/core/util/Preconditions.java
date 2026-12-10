package androidx.core.util;

import android.text.TextUtils;
import androidx.annotation.RestrictTo;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
@RestrictTo
public final class Preconditions {
    /* JADX INFO: renamed from: a */
    public static void m27663a(boolean z2) {
        if (!z2) {
            throw new IllegalArgumentException();
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m27664b(boolean z2, Object obj) {
        if (!z2) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }

    /* JADX INFO: renamed from: c */
    public static float m27665c(float f3, String str) {
        if (Float.isNaN(f3)) {
            throw new IllegalArgumentException(str + " must not be NaN");
        }
        if (!Float.isInfinite(f3)) {
            return f3;
        }
        throw new IllegalArgumentException(str + " must not be infinite");
    }

    /* JADX INFO: renamed from: d */
    public static int m27666d(int i3, int i4, int i5, String str) {
        if (i3 < i4) {
            throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%d, %d] (too low)", str, Integer.valueOf(i4), Integer.valueOf(i5)));
        }
        if (i3 <= i5) {
            return i3;
        }
        throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%d, %d] (too high)", str, Integer.valueOf(i4), Integer.valueOf(i5)));
    }

    /* JADX INFO: renamed from: e */
    public static int m27667e(int i3) {
        if (i3 >= 0) {
            return i3;
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: f */
    public static int m27668f(int i3, String str) {
        if (i3 >= 0) {
            return i3;
        }
        throw new IllegalArgumentException(str);
    }

    /* JADX INFO: renamed from: g */
    public static int m27669g(int i3, int i4) {
        if ((i3 & i4) == i3) {
            return i3;
        }
        throw new IllegalArgumentException("Requested flags 0x" + Integer.toHexString(i3) + ", but only 0x" + Integer.toHexString(i4) + " are allowed");
    }

    /* JADX INFO: renamed from: h */
    public static Object m27670h(Object obj) {
        obj.getClass();
        return obj;
    }

    /* JADX INFO: renamed from: i */
    public static Object m27671i(Object obj, Object obj2) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(String.valueOf(obj2));
    }

    /* JADX INFO: renamed from: j */
    public static void m27672j(boolean z2) {
        m27673k(z2, null);
    }

    /* JADX INFO: renamed from: k */
    public static void m27673k(boolean z2, String str) {
        if (!z2) {
            throw new IllegalStateException(str);
        }
    }

    /* JADX INFO: renamed from: l */
    public static CharSequence m27674l(CharSequence charSequence, Object obj) {
        if (TextUtils.isEmpty(charSequence)) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
        return charSequence;
    }
}
