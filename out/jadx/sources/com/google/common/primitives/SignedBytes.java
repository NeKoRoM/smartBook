package com.google.common.primitives;

import com.google.common.annotations.GwtCompatible;
import java.util.Comparator;

/* JADX INFO: loaded from: classes9.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public final class SignedBytes {

    /* JADX INFO: loaded from: classes14.dex */
    private enum LexicographicalComparator implements Comparator<byte[]> {
        INSTANCE;

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public int compare(byte[] bArr, byte[] bArr2) {
            int iMin = Math.min(bArr.length, bArr2.length);
            for (int i3 = 0; i3 < iMin; i3++) {
                int iM81757a = SignedBytes.m81757a(bArr[i3], bArr2[i3]);
                if (iM81757a != 0) {
                    return iM81757a;
                }
            }
            return bArr.length - bArr2.length;
        }

        @Override // java.lang.Enum
        public String toString() {
            return "SignedBytes.lexicographicalComparator()";
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m81757a(byte b3, byte b4) {
        return b3 - b4;
    }
}
