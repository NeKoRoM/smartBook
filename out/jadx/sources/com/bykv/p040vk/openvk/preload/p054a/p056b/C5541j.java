package com.bykv.p040vk.openvk.preload.p054a.p056b;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.a.b.j */
/* JADX INFO: loaded from: classes5.dex */
public final class C5541j {
    /* JADX INFO: renamed from: a */
    private static String m55899a(int i3) {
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
        throw new IllegalArgumentException("Unknown DateFormat style: ".concat(String.valueOf(i3)));
    }

    /* JADX INFO: renamed from: a */
    public static DateFormat m55900a(int i3, int i4) {
        return new SimpleDateFormat(m55899a(i3) + " " + m55901b(i4), Locale.US);
    }

    /* JADX INFO: renamed from: b */
    private static String m55901b(int i3) {
        if (i3 == 0 || i3 == 1) {
            return "h:mm:ss a z";
        }
        if (i3 == 2) {
            return "h:mm:ss a";
        }
        if (i3 == 3) {
            return "h:mm a";
        }
        throw new IllegalArgumentException("Unknown DateFormat style: ".concat(String.valueOf(i3)));
    }
}
