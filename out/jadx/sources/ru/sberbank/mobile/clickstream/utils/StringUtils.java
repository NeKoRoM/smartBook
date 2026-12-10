package ru.sberbank.mobile.clickstream.utils;

/* JADX INFO: loaded from: classes10.dex */
public final class StringUtils {
    /* JADX INFO: renamed from: a */
    public static boolean m165886a(CharSequence charSequence) {
        if (m165887b(charSequence)) {
            return true;
        }
        int length = charSequence.length();
        for (int i3 = 0; i3 < length; i3++) {
            if (!Character.isWhitespace(charSequence.charAt(i3))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m165887b(CharSequence charSequence) {
        return charSequence == null || charSequence.length() == 0;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m165888c(CharSequence charSequence) {
        return !m165887b(charSequence);
    }
}
