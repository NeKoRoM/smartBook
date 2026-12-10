package com.google.common.escape;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes7.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class CharEscaper extends Escaper {
    protected CharEscaper() {
    }

    /* JADX INFO: renamed from: d */
    private static char[] m81235d(char[] cArr, int i3, int i4) {
        if (i4 < 0) {
            throw new AssertionError("Cannot increase internal buffer any further");
        }
        char[] cArr2 = new char[i4];
        if (i3 > 0) {
            System.arraycopy(cArr, 0, cArr2, 0, i3);
        }
        return cArr2;
    }

    @Override // com.google.common.escape.Escaper
    /* JADX INFO: renamed from: a */
    public String mo81226a(String str) {
        Preconditions.m79303q(str);
        int length = str.length();
        for (int i3 = 0; i3 < length; i3++) {
            if (mo81227b(str.charAt(i3)) != null) {
                return m81236c(str, i3);
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: b */
    protected abstract char[] mo81227b(char c3);

    /* JADX INFO: renamed from: c */
    protected final String m81236c(String str, int i3) {
        int length = str.length();
        char[] cArrM81243a = Platform.m81243a();
        int length2 = cArrM81243a.length;
        int i4 = 0;
        int i5 = 0;
        while (i3 < length) {
            char[] cArrMo81227b = mo81227b(str.charAt(i3));
            if (cArrMo81227b != null) {
                int length3 = cArrMo81227b.length;
                int i6 = i3 - i4;
                int i7 = i5 + i6;
                int i8 = i7 + length3;
                if (length2 < i8) {
                    length2 = ((length - i3) * 2) + i8;
                    cArrM81243a = m81235d(cArrM81243a, i5, length2);
                }
                if (i6 > 0) {
                    str.getChars(i4, i3, cArrM81243a, i5);
                    i5 = i7;
                }
                if (length3 > 0) {
                    System.arraycopy(cArrMo81227b, 0, cArrM81243a, i5, length3);
                    i5 += length3;
                }
                i4 = i3 + 1;
            }
            i3++;
        }
        int i9 = length - i4;
        if (i9 > 0) {
            int i10 = i9 + i5;
            if (length2 < i10) {
                cArrM81243a = m81235d(cArrM81243a, i5, i10);
            }
            str.getChars(i4, length, cArrM81243a, i5);
            i5 = i10;
        }
        return new String(cArrM81243a, 0, i5);
    }
}
