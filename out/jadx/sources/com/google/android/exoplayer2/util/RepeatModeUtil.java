package com.google.android.exoplayer2.util;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes12.dex */
@Deprecated
public final class RepeatModeUtil {

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface RepeatToggleModes {
    }

    /* JADX INFO: renamed from: a */
    public static int m73894a(int i3, int i4) {
        for (int i5 = 1; i5 <= 2; i5++) {
            int i6 = (i3 + i5) % 3;
            if (m73895b(i6, i4)) {
                return i6;
            }
        }
        return i3;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m73895b(int i3, int i4) {
        if (i3 == 0) {
            return true;
        }
        if (i3 != 1) {
            return i3 == 2 && (i4 & 2) != 0;
        }
        return (i4 & 1) != 0;
    }
}
