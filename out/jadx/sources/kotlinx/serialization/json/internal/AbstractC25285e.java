package kotlinx.serialization.json.internal;

import com.fasterxml.jackson.module.kotlin.AbstractC9537c;

/* JADX INFO: renamed from: kotlinx.serialization.json.internal.e */
/* JADX INFO: loaded from: classes10.dex */
public abstract /* synthetic */ class AbstractC25285e {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ String m160751a(long j3, int i3) {
        if (j3 == 0) {
            return "0";
        }
        if (j3 > 0) {
            return Long.toString(j3, i3);
        }
        if (i3 < 2 || i3 > 36) {
            i3 = 10;
        }
        int i4 = 64;
        char[] cArr = new char[64];
        int i5 = i3 - 1;
        if ((i3 & i5) == 0) {
            int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(i3);
            do {
                i4--;
                cArr[i4] = Character.forDigit(((int) j3) & i5, i3);
                j3 >>>= iNumberOfTrailingZeros;
            } while (j3 != 0);
        } else {
            long jM65819a = (i3 & 1) == 0 ? (j3 >>> 1) / ((long) (i3 >>> 1)) : AbstractC9537c.m65819a(j3, i3);
            long j4 = i3;
            cArr[63] = Character.forDigit((int) (j3 - (jM65819a * j4)), i3);
            i4 = 63;
            while (jM65819a > 0) {
                i4--;
                cArr[i4] = Character.forDigit((int) (jM65819a % j4), i3);
                jM65819a /= j4;
            }
        }
        return new String(cArr, i4, 64 - i4);
    }
}
