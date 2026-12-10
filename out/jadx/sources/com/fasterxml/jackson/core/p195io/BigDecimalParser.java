package com.fasterxml.jackson.core.p195io;

import java.math.BigDecimal;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class BigDecimalParser {

    /* JADX INFO: renamed from: a */
    private final char[] f69616a;

    BigDecimalParser(char[] cArr) {
        this.f69616a = cArr;
    }

    /* JADX INFO: renamed from: a */
    private int m62216a(int i3, long j3) {
        long j4 = ((long) i3) - j3;
        if (j4 <= 2147483647L && j4 >= -2147483648L) {
            return (int) j4;
        }
        throw new NumberFormatException("Scale out of range: " + j4 + " while adjusting scale " + i3 + " to exponent " + j3);
    }

    /* JADX INFO: renamed from: b */
    public static BigDecimal m62217b(String str) {
        return m62218c(str.toCharArray());
    }

    /* JADX INFO: renamed from: c */
    public static BigDecimal m62218c(char[] cArr) {
        String str;
        int length = cArr.length;
        try {
            return length < 500 ? new BigDecimal(cArr) : new BigDecimalParser(cArr).m62220e(length / 10);
        } catch (NumberFormatException e3) {
            String message = e3.getMessage();
            if (message == null) {
                message = "Not a valid number representation";
            }
            if (cArr.length <= 1000) {
                str = new String(cArr);
            } else {
                str = new String(Arrays.copyOfRange(cArr, 0, 1000)) + "(truncated, full length is " + cArr.length + " chars)";
            }
            throw new NumberFormatException("Value \"" + str + "\" can not be represented as `java.math.BigDecimal`, reason: " + message);
        }
    }

    /* JADX INFO: renamed from: d */
    public static BigDecimal m62219d(char[] cArr, int i3, int i4) {
        if (i3 > 0 || i4 != cArr.length) {
            cArr = Arrays.copyOfRange(cArr, i3, i4 + i3);
        }
        return m62218c(cArr);
    }

    /* JADX INFO: renamed from: e */
    private BigDecimal m62220e(int i3) {
        int i4;
        int i5;
        BigDecimal bigDecimalM62221f;
        int length = this.f69616a.length;
        int i6 = -1;
        int iM62216a = 0;
        int i7 = -1;
        boolean z2 = false;
        boolean z3 = false;
        int i8 = 0;
        boolean z4 = false;
        for (int i9 = 0; i9 < length; i9++) {
            char c3 = this.f69616a[i9];
            if (c3 != '+') {
                if (c3 == 'E' || c3 == 'e') {
                    if (i6 >= 0) {
                        throw new NumberFormatException("Multiple exponent markers");
                    }
                    i6 = i9;
                } else if (c3 != '-') {
                    if (c3 == '.') {
                        if (i7 >= 0) {
                            throw new NumberFormatException("Multiple decimal points");
                        }
                        i7 = i9;
                    } else if (i7 >= 0 && i6 == -1) {
                        iM62216a++;
                    }
                } else if (i6 >= 0) {
                    if (z3) {
                        throw new NumberFormatException("Multiple signs in exponent");
                    }
                    z3 = true;
                } else {
                    if (z2) {
                        throw new NumberFormatException("Multiple signs in number");
                    }
                    i8 = i9 + 1;
                    z2 = true;
                    z4 = true;
                }
            } else if (i6 >= 0) {
                if (z3) {
                    throw new NumberFormatException("Multiple signs in exponent");
                }
                z3 = true;
            } else {
                if (z2) {
                    throw new NumberFormatException("Multiple signs in number");
                }
                i8 = i9 + 1;
                z2 = true;
            }
        }
        if (i6 >= 0) {
            i4 = 1;
            i5 = Integer.parseInt(new String(this.f69616a, i6 + 1, (length - i6) - 1));
            iM62216a = m62216a(iM62216a, i5);
            length = i6;
        } else {
            i4 = 1;
            i5 = 0;
        }
        if (i7 >= 0) {
            int i10 = (length - i7) - i4;
            bigDecimalM62221f = m62221f(i8, i7 - i8, i5, i3).add(m62221f(i7 + i4, i10, i5 - i10, i3));
        } else {
            bigDecimalM62221f = m62221f(i8, length - i8, i5, i3);
        }
        if (iM62216a != 0) {
            bigDecimalM62221f = bigDecimalM62221f.setScale(iM62216a);
        }
        return z4 ? bigDecimalM62221f.negate() : bigDecimalM62221f;
    }

    /* JADX INFO: renamed from: f */
    private BigDecimal m62221f(int i3, int i4, int i5, int i6) {
        if (i4 <= i6) {
            return i4 == 0 ? BigDecimal.ZERO : new BigDecimal(this.f69616a, i3, i4).movePointRight(i5);
        }
        int i7 = i4 / 2;
        return m62221f(i3, i7, (i5 + i4) - i7, i6).add(m62221f(i3 + i7, i4 - i7, i5, i6));
    }
}
