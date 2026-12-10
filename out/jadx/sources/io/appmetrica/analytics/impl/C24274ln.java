package io.appmetrica.analytics.impl;

import java.util.UUID;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ln */
/* JADX INFO: loaded from: classes10.dex */
public final class C24274ln {
    /* JADX INFO: renamed from: a */
    public static boolean m145448a(String str) {
        UUID uuidFromString;
        if (str == null || str.length() != 32) {
            return false;
        }
        try {
            uuidFromString = UUID.fromString(m145449b(str));
        } catch (Throwable unused) {
            uuidFromString = null;
        }
        return uuidFromString != null;
    }

    /* JADX INFO: renamed from: b */
    public static String m145449b(String str) {
        return str.substring(0, 8) + "-" + str.substring(8, 12) + "-" + str.substring(12, 16) + "-" + str.substring(16, 20) + "-" + str.substring(20, 32);
    }
}
