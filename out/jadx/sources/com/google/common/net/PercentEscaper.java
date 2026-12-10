package com.google.common.net;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import com.google.common.escape.UnicodeEscaper;

/* JADX INFO: loaded from: classes13.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class PercentEscaper extends UnicodeEscaper {

    /* JADX INFO: renamed from: d */
    private static final char[] f88052d = {'+'};

    /* JADX INFO: renamed from: e */
    private static final char[] f88053e = "0123456789ABCDEF".toCharArray();

    /* JADX INFO: renamed from: b */
    private final boolean f88054b;

    /* JADX INFO: renamed from: c */
    private final boolean[] f88055c;

    public PercentEscaper(String str, boolean z2) {
        Preconditions.m79303q(str);
        if (str.matches(".*[0-9A-Za-z].*")) {
            throw new IllegalArgumentException("Alphanumeric characters are always 'safe' and should not be explicitly specified");
        }
        String strConcat = str.concat("abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789");
        if (z2 && strConcat.contains(" ")) {
            throw new IllegalArgumentException("plusForSpace cannot be specified when space is a 'safe' character");
        }
        this.f88054b = z2;
        this.f88055c = m81617g(strConcat);
    }

    /* JADX INFO: renamed from: g */
    private static boolean[] m81617g(String str) {
        char[] charArray = str.toCharArray();
        int iMax = -1;
        for (char c3 : charArray) {
            iMax = Math.max((int) c3, iMax);
        }
        boolean[] zArr = new boolean[iMax + 1];
        for (char c4 : charArray) {
            zArr[c4] = true;
        }
        return zArr;
    }

    @Override // com.google.common.escape.UnicodeEscaper, com.google.common.escape.Escaper
    /* JADX INFO: renamed from: a */
    public String mo81226a(String str) {
        Preconditions.m79303q(str);
        int length = str.length();
        for (int i3 = 0; i3 < length; i3++) {
            char cCharAt = str.charAt(i3);
            boolean[] zArr = this.f88055c;
            if (cCharAt >= zArr.length || !zArr[cCharAt]) {
                return m81247d(str, i3);
            }
        }
        return str;
    }

    @Override // com.google.common.escape.UnicodeEscaper
    /* JADX INFO: renamed from: c */
    protected char[] mo81232c(int i3) {
        boolean[] zArr = this.f88055c;
        if (i3 < zArr.length && zArr[i3]) {
            return null;
        }
        if (i3 == 32 && this.f88054b) {
            return f88052d;
        }
        if (i3 <= 127) {
            char[] cArr = f88053e;
            return new char[]{'%', cArr[i3 >>> 4], cArr[i3 & 15]};
        }
        if (i3 <= 2047) {
            char[] cArr2 = f88053e;
            return new char[]{'%', cArr2[(i3 >>> 10) | 12], cArr2[(i3 >>> 6) & 15], '%', cArr2[((i3 >>> 4) & 3) | 8], cArr2[i3 & 15]};
        }
        if (i3 <= 65535) {
            char[] cArr3 = f88053e;
            return new char[]{'%', 'E', cArr3[i3 >>> 12], '%', cArr3[((i3 >>> 10) & 3) | 8], cArr3[(i3 >>> 6) & 15], '%', cArr3[((i3 >>> 4) & 3) | 8], cArr3[i3 & 15]};
        }
        if (i3 <= 1114111) {
            char[] cArr4 = f88053e;
            return new char[]{'%', 'F', cArr4[(i3 >>> 18) & 7], '%', cArr4[((i3 >>> 16) & 3) | 8], cArr4[(i3 >>> 12) & 15], '%', cArr4[((i3 >>> 10) & 3) | 8], cArr4[(i3 >>> 6) & 15], '%', cArr4[((i3 >>> 4) & 3) | 8], cArr4[i3 & 15]};
        }
        StringBuilder sb = new StringBuilder(43);
        sb.append("Invalid unicode character value ");
        sb.append(i3);
        throw new IllegalArgumentException(sb.toString());
    }

    @Override // com.google.common.escape.UnicodeEscaper
    /* JADX INFO: renamed from: f */
    protected int mo81233f(CharSequence charSequence, int i3, int i4) {
        Preconditions.m79303q(charSequence);
        while (i3 < i4) {
            char cCharAt = charSequence.charAt(i3);
            boolean[] zArr = this.f88055c;
            if (cCharAt >= zArr.length || !zArr[cCharAt]) {
                break;
            }
            i3++;
        }
        return i3;
    }
}
