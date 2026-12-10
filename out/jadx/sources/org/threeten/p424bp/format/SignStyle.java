package org.threeten.p424bp.format;

/* JADX INFO: loaded from: classes13.dex */
public enum SignStyle {
    NORMAL,
    ALWAYS,
    NEVER,
    NOT_NEGATIVE,
    EXCEEDS_PAD;

    boolean parse(boolean z2, boolean z3, boolean z4) {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return (z2 && z3) ? false : true;
        }
        if (iOrdinal == 1 || iOrdinal == 4) {
            return true;
        }
        return (z3 || z4) ? false : true;
    }
}
