package com.google.android.gms.internal.mlkit_translate;

/* JADX INFO: loaded from: classes10.dex */
public final class zzb {
    public static String zza(String str) {
        int length = str.length();
        int i3 = 0;
        while (i3 < length) {
            if (zzb(str.charAt(i3))) {
                char[] charArray = str.toCharArray();
                while (i3 < length) {
                    char c3 = charArray[i3];
                    if (zzb(c3)) {
                        charArray[i3] = (char) (c3 ^ ' ');
                    }
                    i3++;
                }
                return String.valueOf(charArray);
            }
            i3++;
        }
        return str;
    }

    public static boolean zzb(char c3) {
        return c3 >= 'A' && c3 <= 'Z';
    }
}
