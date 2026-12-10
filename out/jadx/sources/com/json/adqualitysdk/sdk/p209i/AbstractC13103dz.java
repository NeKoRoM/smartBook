package com.json.adqualitysdk.sdk.p209i;

import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import io.appmetrica.analytics.BuildConfig;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.dz */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC13103dz {

    /* JADX INFO: renamed from: ﱟ */
    private static int f98015 = 1;

    /* JADX INFO: renamed from: ﱡ */
    private static int f98016 = 0;

    /* JADX INFO: renamed from: ﻛ */
    private static char f98017 = 2572;

    /* JADX INFO: renamed from: ｋ */
    private static char f98018 = 6006;

    /* JADX INFO: renamed from: ﾇ */
    private static char f98019 = 51751;

    /* JADX INFO: renamed from: ﾒ */
    private static char f98020 = 57168;

    /* JADX INFO: renamed from: ﻐ */
    private C13090dm f98021;

    public AbstractC13103dz(C13090dm c13090dm) {
        this.f98021 = c13090dm;
    }

    /* JADX INFO: renamed from: ﻛ */
    private static String m92548(String str, int i3) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13265k.f98996) {
            try {
                char[] cArr2 = new char[cArr.length];
                C13265k.f98995 = 0;
                char[] cArr3 = new char[2];
                while (true) {
                    int i4 = C13265k.f98995;
                    if (i4 < cArr.length) {
                        cArr3[0] = cArr[i4];
                        cArr3[1] = cArr[i4 + 1];
                        int i5 = 58224;
                        for (int i6 = 0; i6 < 16; i6++) {
                            char c3 = cArr3[1];
                            char c4 = cArr3[0];
                            char c5 = (char) (c3 - (((c4 + i5) ^ ((c4 << 4) + f98019)) ^ ((c4 >>> 5) + f98018)));
                            cArr3[1] = c5;
                            cArr3[0] = (char) (c4 - (((c5 >>> 5) + f98017) ^ ((c5 + i5) ^ ((c5 << 4) + f98020))));
                            i5 -= 40503;
                        }
                        int i7 = C13265k.f98995;
                        cArr2[i7] = cArr3[0];
                        cArr2[i7 + 1] = cArr3[1];
                        C13265k.f98995 = i7 + 2;
                    } else {
                        str2 = new String(cArr2, 0, i3);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0024 A[PHI: r6
      0x0024: PHI (r6v4 java.lang.Object) = (r6v3 java.lang.Object), (r6v6 java.lang.Object) binds: [B:10:0x0022, B:7:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: ﻛ */
    static String m92549(Object[] objArr) {
        Object obj;
        StringBuilder sb = new StringBuilder();
        int length = objArr.length;
        int i3 = 0;
        boolean z2 = true;
        while (i3 < length) {
            int i4 = f98015 + 87;
            f98016 = i4 % 128;
            if (i4 % 2 != 0) {
                obj = objArr[i3];
                int i5 = 50 / 0;
                if (!z2) {
                    sb.append(m92548("뢨\ude90", (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 1).intern());
                }
            } else {
                obj = objArr[i3];
                if (!z2) {
                    sb.append(m92548("뢨\ude90", (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 1).intern());
                }
            }
            if (obj instanceof String) {
                sb.append(m92548("\ue612쿬", 1 - KeyEvent.normalizeMetaState(0)).intern());
                sb.append(obj);
                sb.append(m92548("\ue612쿬", 1 - TextUtils.indexOf("", "", 0, 0)).intern());
            } else {
                sb.append(obj);
            }
            i3++;
            z2 = false;
        }
        String string = sb.toString();
        f98016 = (f98015 + 51) % 128;
        return string;
    }

    /* JADX INFO: renamed from: ﻛ */
    public abstract C13098du mo92511(C13094dq c13094dq, C13059ci c13059ci);

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0044, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0045, code lost:
    
        return "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0014, code lost:
    
        if (r4.f98021 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
    
        if (r4.f98021 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001b, code lost:
    
        r0 = new java.lang.StringBuilder();
        r0.append(m92548("晉톞鷩㤯爴俍妿䕥蟗뛋\ueaf9꾫", 11 - android.text.TextUtils.indexOf("", "", 0, 0)).intern());
        r0.append(r4.f98021);
        r0 = r0.toString();
        com.json.adqualitysdk.sdk.p209i.AbstractC13103dz.f98016 = (com.json.adqualitysdk.sdk.p209i.AbstractC13103dz.f98015 + 53) % 128;
     */
    /* JADX INFO: renamed from: ﻛ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String m92550() {
        int i3 = f98015 + 43;
        f98016 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 94 / 0;
        }
    }

    /* JADX INFO: renamed from: ｋ */
    public final int m92551() {
        int i3 = f98015 + 27;
        f98016 = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        C13090dm c13090dm = this.f98021;
        if (c13090dm == null) {
            return -1;
        }
        int iM92486 = c13090dm.m92486();
        int i4 = f98015 + BuildConfig.API_LEVEL;
        f98016 = i4 % 128;
        if (i4 % 2 == 0) {
            return iM92486;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ */
    public final C13098du m92552(C13094dq c13094dq, C13059ci c13059ci) {
        C13098du c13098duMo92511;
        AbstractC13103dz abstractC13103dz = this;
        while (true) {
            c13098duMo92511 = abstractC13103dz.mo92511(c13094dq, c13059ci);
            if (c13098duMo92511 == null) {
                break;
            }
            f98016 = (f98015 + 39) % 128;
            if (!(c13098duMo92511.m92538() instanceof AbstractC13103dz)) {
                break;
            }
            f98015 = (f98016 + 63) % 128;
            abstractC13103dz = (AbstractC13103dz) c13098duMo92511.m92538();
            f98015 = (f98016 + 99) % 128;
        }
        return c13098duMo92511;
    }
}
