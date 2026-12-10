package com.google.common.escape;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes11.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class UnicodeEscaper extends Escaper {
    protected UnicodeEscaper() {
    }

    /* JADX INFO: renamed from: b */
    protected static int m81245b(CharSequence charSequence, int i3, int i4) {
        Preconditions.m79303q(charSequence);
        if (i3 >= i4) {
            throw new IndexOutOfBoundsException("Index exceeds specified range");
        }
        int i5 = i3 + 1;
        char cCharAt = charSequence.charAt(i3);
        if (cCharAt < 55296 || cCharAt > 57343) {
            return cCharAt;
        }
        if (cCharAt > 56319) {
            String strValueOf = String.valueOf(charSequence);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 88);
            sb.append("Unexpected low surrogate character '");
            sb.append(cCharAt);
            sb.append("' with value ");
            sb.append((int) cCharAt);
            sb.append(" at index ");
            sb.append(i3);
            sb.append(" in '");
            sb.append(strValueOf);
            sb.append("'");
            throw new IllegalArgumentException(sb.toString());
        }
        if (i5 == i4) {
            return -cCharAt;
        }
        char cCharAt2 = charSequence.charAt(i5);
        if (Character.isLowSurrogate(cCharAt2)) {
            return Character.toCodePoint(cCharAt, cCharAt2);
        }
        String strValueOf2 = String.valueOf(charSequence);
        StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 89);
        sb2.append("Expected low surrogate but got char '");
        sb2.append(cCharAt2);
        sb2.append("' with value ");
        sb2.append((int) cCharAt2);
        sb2.append(" at index ");
        sb2.append(i5);
        sb2.append(" in '");
        sb2.append(strValueOf2);
        sb2.append("'");
        throw new IllegalArgumentException(sb2.toString());
    }

    /* JADX INFO: renamed from: e */
    private static char[] m81246e(char[] cArr, int i3, int i4) {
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
        int iMo81233f = mo81233f(str, 0, length);
        return iMo81233f == length ? str : m81247d(str, iMo81233f);
    }

    /* JADX INFO: renamed from: c */
    protected abstract char[] mo81232c(int i3);

    /* JADX INFO: renamed from: d */
    protected final String m81247d(String str, int i3) {
        int length = str.length();
        char[] cArrM81243a = Platform.m81243a();
        int i4 = 0;
        int length2 = 0;
        while (i3 < length) {
            int iM81245b = m81245b(str, i3, length);
            if (iM81245b < 0) {
                throw new IllegalArgumentException("Trailing high surrogate at end of input");
            }
            char[] cArrMo81232c = mo81232c(iM81245b);
            int i5 = (Character.isSupplementaryCodePoint(iM81245b) ? 2 : 1) + i3;
            if (cArrMo81232c != null) {
                int i6 = i3 - i4;
                int i7 = length2 + i6;
                int length3 = cArrMo81232c.length + i7;
                if (cArrM81243a.length < length3) {
                    cArrM81243a = m81246e(cArrM81243a, length2, length3 + (length - i3) + 32);
                }
                if (i6 > 0) {
                    str.getChars(i4, i3, cArrM81243a, length2);
                    length2 = i7;
                }
                if (cArrMo81232c.length > 0) {
                    System.arraycopy(cArrMo81232c, 0, cArrM81243a, length2, cArrMo81232c.length);
                    length2 += cArrMo81232c.length;
                }
                i4 = i5;
            }
            i3 = mo81233f(str, i5, length);
        }
        int i8 = length - i4;
        if (i8 > 0) {
            int i9 = i8 + length2;
            if (cArrM81243a.length < i9) {
                cArrM81243a = m81246e(cArrM81243a, length2, i9);
            }
            str.getChars(i4, length, cArrM81243a, length2);
            length2 = i9;
        }
        return new String(cArrM81243a, 0, length2);
    }

    /* JADX INFO: renamed from: f */
    protected int mo81233f(CharSequence charSequence, int i3, int i4) {
        while (i3 < i4) {
            int iM81245b = m81245b(charSequence, i3, i4);
            if (iM81245b < 0 || mo81232c(iM81245b) != null) {
                break;
            }
            i3 += Character.isSupplementaryCodePoint(iM81245b) ? 2 : 1;
        }
        return i3;
    }
}
