package com.google.gson.internal;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public class PreJava9DateFormatProvider {
    /* JADX INFO: renamed from: a */
    private static String m87219a(int i3) {
        if (i3 == 0) {
            return "EEEE, MMMM d, yyyy";
        }
        if (i3 == 1) {
            return "MMMM d, yyyy";
        }
        if (i3 == 2) {
            return "MMM d, yyyy";
        }
        if (i3 == 3) {
            return "M/d/yy";
        }
        throw new IllegalArgumentException("Unknown DateFormat style: " + i3);
    }

    /* JADX INFO: renamed from: b */
    private static String m87220b(int i3) {
        if (i3 == 0 || i3 == 1) {
            return "h:mm:ss a z";
        }
        if (i3 == 2) {
            return "h:mm:ss a";
        }
        if (i3 == 3) {
            return "h:mm a";
        }
        throw new IllegalArgumentException("Unknown DateFormat style: " + i3);
    }

    /* JADX INFO: renamed from: c */
    public static DateFormat m87221c(int i3, int i4) {
        return new SimpleDateFormat(m87219a(i3) + " " + m87220b(i4), Locale.US);
    }
}
