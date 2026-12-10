package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Objects;
import java.util.Arrays;

/* JADX INFO: loaded from: classes13.dex */
@GwtIncompatible
@ElementTypesAreNonnullByDefault
final class CompactHashing {
    /* JADX INFO: renamed from: a */
    static Object m79876a(int i3) {
        if (i3 >= 2 && i3 <= 1073741824 && Integer.highestOneBit(i3) == i3) {
            if (i3 <= 256) {
                return new byte[i3];
            }
            return i3 <= 65536 ? new short[i3] : new int[i3];
        }
        StringBuilder sb = new StringBuilder(52);
        sb.append("must be power of 2 between 2^1 and 2^30: ");
        sb.append(i3);
        throw new IllegalArgumentException(sb.toString());
    }

    /* JADX INFO: renamed from: b */
    static int m79877b(int i3, int i4) {
        return i3 & (~i4);
    }

    /* JADX INFO: renamed from: c */
    static int m79878c(int i3, int i4) {
        return i3 & i4;
    }

    /* JADX INFO: renamed from: d */
    static int m79879d(int i3, int i4, int i5) {
        return (i3 & (~i5)) | (i4 & i5);
    }

    /* JADX INFO: renamed from: e */
    static int m79880e(int i3) {
        return (i3 < 32 ? 4 : 2) * (i3 + 1);
    }

    /* JADX INFO: renamed from: f */
    static int m79881f(Object obj, Object obj2, int i3, Object obj3, int[] iArr, Object[] objArr, Object[] objArr2) {
        int iM80159d = Hashing.m80159d(obj);
        int i4 = iM80159d & i3;
        int iM79883h = m79883h(obj3, i4);
        if (iM79883h == 0) {
            return -1;
        }
        int iM79877b = m79877b(iM80159d, i3);
        int i5 = -1;
        while (true) {
            int i6 = iM79883h - 1;
            int i7 = iArr[i6];
            if (m79877b(i7, i3) == iM79877b && Objects.m79272a(obj, objArr[i6]) && (objArr2 == null || Objects.m79272a(obj2, objArr2[i6]))) {
                int iM79878c = m79878c(i7, i3);
                if (i5 == -1) {
                    m79884i(obj3, i4, iM79878c);
                } else {
                    iArr[i5] = m79879d(iArr[i5], iM79878c, i3);
                }
                return i6;
            }
            int iM79878c2 = m79878c(i7, i3);
            if (iM79878c2 == 0) {
                return -1;
            }
            i5 = i6;
            iM79883h = iM79878c2;
        }
    }

    /* JADX INFO: renamed from: g */
    static void m79882g(Object obj) {
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
    }

    /* JADX INFO: renamed from: h */
    static int m79883h(Object obj, int i3) {
        if (obj instanceof byte[]) {
            return ((byte[]) obj)[i3] & 255;
        }
        return obj instanceof short[] ? ((short[]) obj)[i3] & 65535 : ((int[]) obj)[i3];
    }

    /* JADX INFO: renamed from: i */
    static void m79884i(Object obj, int i3, int i4) {
        if (obj instanceof byte[]) {
            ((byte[]) obj)[i3] = (byte) i4;
        } else if (obj instanceof short[]) {
            ((short[]) obj)[i3] = (short) i4;
        } else {
            ((int[]) obj)[i3] = i4;
        }
    }

    /* JADX INFO: renamed from: j */
    static int m79885j(int i3) {
        return Math.max(4, Hashing.m80156a(i3 + 1, 1.0d));
    }
}
