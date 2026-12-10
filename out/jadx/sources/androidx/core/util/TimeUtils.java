package androidx.core.util;

import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo
public final class TimeUtils {

    /* JADX INFO: renamed from: a */
    private static final Object f35903a = new Object();

    /* JADX INFO: renamed from: b */
    private static char[] f35904b = new char[24];

    /* JADX INFO: renamed from: a */
    private static int m27681a(int i3, int i4, boolean z2, int i5) {
        if (i3 > 99 || (z2 && i5 >= 3)) {
            return i4 + 3;
        }
        if (i3 > 9 || (z2 && i5 >= 2)) {
            return i4 + 2;
        }
        if (z2 || i3 > 0) {
            return i4 + 1;
        }
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public static void m27682b(long j3, StringBuilder sb) {
        synchronized (f35903a) {
            sb.append(f35904b, 0, m27683c(j3, 0));
        }
    }

    /* JADX INFO: renamed from: c */
    private static int m27683c(long j3, int i3) {
        char c3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        long j4 = j3;
        if (f35904b.length < i3) {
            f35904b = new char[i3];
        }
        char[] cArr = f35904b;
        if (j4 == 0) {
            int i9 = i3 - 1;
            while (i9 > 0) {
                cArr[0] = ' ';
            }
            cArr[0] = '0';
            return 1;
        }
        if (j4 > 0) {
            c3 = '+';
        } else {
            j4 = -j4;
            c3 = '-';
        }
        int i10 = (int) (j4 % 1000);
        int iFloor = (int) Math.floor(j4 / 1000);
        if (iFloor > 86400) {
            i4 = iFloor / 86400;
            iFloor -= 86400 * i4;
        } else {
            i4 = 0;
        }
        if (iFloor > 3600) {
            i5 = iFloor / 3600;
            iFloor -= i5 * 3600;
        } else {
            i5 = 0;
        }
        if (iFloor > 60) {
            int i11 = iFloor / 60;
            i6 = iFloor - (i11 * 60);
            i7 = i11;
        } else {
            i6 = iFloor;
            i7 = 0;
        }
        if (i3 != 0) {
            int iM27681a = m27681a(i4, 1, false, 0);
            int iM27681a2 = iM27681a + m27681a(i5, 1, iM27681a > 0, 2);
            int iM27681a3 = iM27681a2 + m27681a(i7, 1, iM27681a2 > 0, 2);
            int iM27681a4 = iM27681a3 + m27681a(i6, 1, iM27681a3 > 0, 2);
            i8 = 0;
            for (int iM27681a5 = iM27681a4 + m27681a(i10, 2, true, iM27681a4 > 0 ? 3 : 0) + 1; iM27681a5 < i3; iM27681a5++) {
                cArr[i8] = ' ';
                i8++;
            }
        } else {
            i8 = 0;
        }
        cArr[i8] = c3;
        int i12 = i8 + 1;
        boolean z2 = i3 != 0;
        int iM27684d = m27684d(cArr, i4, 'd', i12, false, 0);
        int iM27684d2 = m27684d(cArr, i5, 'h', iM27684d, iM27684d != i12, z2 ? 2 : 0);
        int iM27684d3 = m27684d(cArr, i7, 'm', iM27684d2, iM27684d2 != i12, z2 ? 2 : 0);
        int iM27684d4 = m27684d(cArr, i6, 's', iM27684d3, iM27684d3 != i12, z2 ? 2 : 0);
        int iM27684d5 = m27684d(cArr, i10, 'm', iM27684d4, true, (!z2 || iM27684d4 == i12) ? 0 : 3);
        cArr[iM27684d5] = 's';
        return iM27684d5 + 1;
    }

    /* JADX INFO: renamed from: d */
    private static int m27684d(char[] cArr, int i3, char c3, int i4, boolean z2, int i5) {
        int i6;
        if (!z2 && i3 <= 0) {
            return i4;
        }
        if ((!z2 || i5 < 3) && i3 <= 99) {
            i6 = i4;
        } else {
            int i7 = i3 / 100;
            cArr[i4] = (char) (i7 + 48);
            i6 = i4 + 1;
            i3 -= i7 * 100;
        }
        if ((z2 && i5 >= 2) || i3 > 9 || i4 != i6) {
            int i8 = i3 / 10;
            cArr[i6] = (char) (i8 + 48);
            i6++;
            i3 -= i8 * 10;
        }
        cArr[i6] = (char) (i3 + 48);
        cArr[i6 + 1] = c3;
        return i6 + 2;
    }
}
