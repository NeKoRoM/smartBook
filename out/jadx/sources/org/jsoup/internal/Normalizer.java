package org.jsoup.internal;

import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public final class Normalizer {
    /* JADX INFO: renamed from: a */
    public static String m164112a(String str) {
        return str != null ? str.toLowerCase(Locale.ENGLISH) : "";
    }

    /* JADX INFO: renamed from: b */
    public static String m164113b(String str) {
        return m164112a(str).trim();
    }

    /* JADX INFO: renamed from: c */
    public static String m164114c(String str, boolean z2) {
        return z2 ? m164112a(str) : m164113b(str);
    }
}
