package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.view.ViewConfiguration;
import io.appmetrica.analytics.BuildConfig;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ee */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC13109ee extends AbstractC13103dz {

    /* JADX INFO: renamed from: ﻐ */
    private static int f98048 = 0;

    /* JADX INFO: renamed from: ﾇ */
    private static int f98049 = 136;

    /* JADX INFO: renamed from: ﾒ */
    private static int f98050 = 1;

    /* JADX INFO: renamed from: ﻛ */
    private AbstractC13103dz f98051;

    /* JADX INFO: renamed from: ｋ */
    private AbstractC13103dz f98052;

    public AbstractC13109ee(AbstractC13103dz abstractC13103dz, AbstractC13103dz abstractC13103dz2, C13090dm c13090dm) {
        super(c13090dm);
        this.f98051 = abstractC13103dz;
        this.f98052 = abstractC13103dz2;
    }

    /* JADX INFO: renamed from: ﻛ */
    private static String m92563(boolean z2, String str, int i3, int i4, int i5) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C12995a.f96254) {
            try {
                char[] cArr2 = new char[i4];
                C12995a.f96253 = 0;
                while (true) {
                    int i6 = C12995a.f96253;
                    if (i6 >= i4) {
                        break;
                    }
                    C12995a.f96251 = cArr[i6];
                    cArr2[C12995a.f96253] = (char) (C12995a.f96251 + i3);
                    int i7 = C12995a.f96253;
                    cArr2[i7] = (char) (cArr2[i7] - f98049);
                    C12995a.f96253 = i7 + 1;
                }
                if (i5 > 0) {
                    C12995a.f96252 = i5;
                    char[] cArr3 = new char[i4];
                    System.arraycopy(cArr2, 0, cArr3, 0, i4);
                    int i8 = C12995a.f96252;
                    System.arraycopy(cArr3, 0, cArr2, i4 - i8, i8);
                    int i9 = C12995a.f96252;
                    System.arraycopy(cArr3, i9, cArr2, 0, i4 - i9);
                }
                if (z2) {
                    char[] cArr4 = new char[i4];
                    C12995a.f96253 = 0;
                    while (true) {
                        int i10 = C12995a.f96253;
                        if (i10 >= i4) {
                            break;
                        }
                        cArr4[i10] = cArr2[(i4 - i10) - 1];
                        C12995a.f96253 = i10 + 1;
                    }
                    cArr2 = cArr4;
                }
                str2 = new String(cArr2);
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            int i3 = f98050 + 73;
            f98048 = i3 % 128;
            return i3 % 2 == 0;
        }
        if (obj != null && getClass() == obj.getClass()) {
            AbstractC13109ee abstractC13109ee = (AbstractC13109ee) obj;
            AbstractC13103dz abstractC13103dz = this.f98051;
            if (abstractC13103dz == null ? abstractC13109ee.f98051 != null : !abstractC13103dz.equals(abstractC13109ee.f98051)) {
                return false;
            }
            AbstractC13103dz abstractC13103dz2 = this.f98052;
            AbstractC13103dz abstractC13103dz3 = abstractC13109ee.f98052;
            if (abstractC13103dz2 != null) {
                return abstractC13103dz2.equals(abstractC13103dz3);
            }
            if (abstractC13103dz3 == null) {
                f98050 = (f98048 + 53) % 128;
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode;
        AbstractC13103dz abstractC13103dz = this.f98051;
        int iHashCode2 = 0;
        if (abstractC13103dz != null) {
            int i3 = f98048 + 121;
            f98050 = i3 % 128;
            if (i3 % 2 == 0) {
                iHashCode = abstractC13103dz.hashCode();
                int i4 = 87 / 0;
            } else {
                iHashCode = abstractC13103dz.hashCode();
            }
        } else {
            iHashCode = 0;
        }
        int i5 = iHashCode * 31;
        AbstractC13103dz abstractC13103dz2 = this.f98052;
        if (abstractC13103dz2 != null) {
            f98048 = (f98050 + 5) % 128;
            iHashCode2 = abstractC13103dz2.hashCode();
        }
        return i5 + iHashCode2;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f98051);
        sb.append(m92563(true, "\u0000", 168 - (ViewConfiguration.getJumpTapTimeout() >> 16), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), 1 - Color.blue(0)).intern());
        sb.append(mo92564());
        sb.append(m92563(true, "\u0000", (ViewConfiguration.getScrollBarSize() >> 8) + 168, 1 - (ViewConfiguration.getScrollBarSize() >> 8), Color.alpha(0) + 1).intern());
        sb.append(this.f98052);
        String string = sb.toString();
        int i3 = f98048 + 61;
        f98050 = i3 % 128;
        if (i3 % 2 != 0) {
            return string;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ */
    public abstract String mo92564();

    /* JADX INFO: renamed from: ﾇ */
    public final AbstractC13103dz m92565() {
        int i3 = (f98048 + 9) % 128;
        f98050 = i3;
        AbstractC13103dz abstractC13103dz = this.f98051;
        f98048 = (i3 + 93) % 128;
        return abstractC13103dz;
    }

    /* JADX INFO: renamed from: ﾒ */
    public final AbstractC13103dz m92566() {
        int i3 = (f98050 + 119) % 128;
        f98048 = i3;
        AbstractC13103dz abstractC13103dz = this.f98052;
        int i4 = i3 + BuildConfig.API_LEVEL;
        f98050 = i4 % 128;
        if (i4 % 2 != 0) {
            return abstractC13103dz;
        }
        throw null;
    }
}
