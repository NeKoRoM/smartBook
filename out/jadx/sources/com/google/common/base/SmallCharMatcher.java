package com.google.common.base;

import com.google.common.annotations.GwtIncompatible;

/* JADX INFO: loaded from: classes10.dex */
@GwtIncompatible
@ElementTypesAreNonnullByDefault
final class SmallCharMatcher extends CharMatcher.NamedFastMatcher {

    /* JADX INFO: renamed from: c */
    private final char[] f86054c;

    /* JADX INFO: renamed from: d */
    private final boolean f86055d;

    /* JADX INFO: renamed from: f */
    private final long f86056f;

    /* JADX INFO: renamed from: x */
    private boolean m79329x(int i3) {
        return 1 == ((this.f86056f >> i3) & 1);
    }

    /* JADX INFO: renamed from: y */
    static int m79330y(int i3) {
        return Integer.rotateLeft(i3 * (-862048943), 15) * 461845907;
    }

    @Override // com.google.common.base.CharMatcher
    /* JADX INFO: renamed from: o */
    public boolean mo79202o(char c3) {
        if (c3 == 0) {
            return this.f86055d;
        }
        if (!m79329x(c3)) {
            return false;
        }
        int length = this.f86054c.length - 1;
        int iM79330y = m79330y(c3) & length;
        int i3 = iM79330y;
        do {
            char c4 = this.f86054c[i3];
            if (c4 == 0) {
                return false;
            }
            if (c4 == c3) {
                return true;
            }
            i3 = (i3 + 1) & length;
        } while (i3 != iM79330y);
        return false;
    }
}
