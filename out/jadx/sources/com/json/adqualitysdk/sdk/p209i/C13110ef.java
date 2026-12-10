package com.json.adqualitysdk.sdk.p209i;

import android.text.TextUtils;
import android.widget.ExpandableListView;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ef */
/* JADX INFO: loaded from: classes11.dex */
public final class C13110ef extends AbstractC13103dz {

    /* JADX INFO: renamed from: ﻐ */
    private static char[] f98053 = {'E', 'r', 'o', ' ', 'e', 'v', 'a', 'l', 'u', 't', 'i', 'n', 'g', 'x', 'p', 's'};

    /* JADX INFO: renamed from: ｋ */
    private static char f98054 = 4;

    /* JADX INFO: renamed from: ﾇ */
    private static int f98055 = 1;

    /* JADX INFO: renamed from: ﾒ */
    private static int f98056;

    /* JADX INFO: renamed from: ﻛ */
    private String f98057;

    public C13110ef(String str, C13090dm c13090dm) {
        super(c13090dm);
        this.f98057 = C13096ds.m92512(str);
    }

    /* JADX INFO: renamed from: ﻐ */
    private static String m92567(int i3, byte b3, String str) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13185h.f98353) {
            try {
                char[] cArr2 = f98053;
                char c3 = f98054;
                char[] cArr3 = new char[i3];
                if (i3 % 2 != 0) {
                    i3--;
                    cArr3[i3] = (char) (cArr[i3] - b3);
                }
                if (i3 > 1) {
                    C13185h.f98356 = 0;
                    while (true) {
                        int i4 = C13185h.f98356;
                        if (i4 >= i3) {
                            break;
                        }
                        C13185h.f98355 = cArr[i4];
                        C13185h.f98358 = cArr[C13185h.f98356 + 1];
                        if (C13185h.f98355 == C13185h.f98358) {
                            cArr3[C13185h.f98356] = (char) (C13185h.f98355 - b3);
                            cArr3[C13185h.f98356 + 1] = (char) (C13185h.f98358 - b3);
                        } else {
                            C13185h.f98359 = C13185h.f98355 / c3;
                            C13185h.f98354 = C13185h.f98355 % c3;
                            C13185h.f98357 = C13185h.f98358 / c3;
                            C13185h.f98352 = C13185h.f98358 % c3;
                            if (C13185h.f98354 == C13185h.f98352) {
                                C13185h.f98359 = ((C13185h.f98359 + c3) - 1) % c3;
                                C13185h.f98357 = ((C13185h.f98357 + c3) - 1) % c3;
                                int i5 = (C13185h.f98359 * c3) + C13185h.f98354;
                                int i6 = (C13185h.f98357 * c3) + C13185h.f98352;
                                int i7 = C13185h.f98356;
                                cArr3[i7] = cArr2[i5];
                                cArr3[i7 + 1] = cArr2[i6];
                            } else if (C13185h.f98359 == C13185h.f98357) {
                                C13185h.f98354 = ((C13185h.f98354 + c3) - 1) % c3;
                                C13185h.f98352 = ((C13185h.f98352 + c3) - 1) % c3;
                                int i8 = (C13185h.f98359 * c3) + C13185h.f98354;
                                int i9 = (C13185h.f98357 * c3) + C13185h.f98352;
                                int i10 = C13185h.f98356;
                                cArr3[i10] = cArr2[i8];
                                cArr3[i10 + 1] = cArr2[i9];
                            } else {
                                int i11 = (C13185h.f98359 * c3) + C13185h.f98352;
                                int i12 = (C13185h.f98357 * c3) + C13185h.f98354;
                                int i13 = C13185h.f98356;
                                cArr3[i13] = cArr2[i11];
                                cArr3[i13 + 1] = cArr2[i12];
                            }
                        }
                        C13185h.f98356 += 2;
                    }
                }
                str2 = new String(cArr3);
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    public final boolean equals(Object obj) {
        int i3 = f98056 + 47;
        f98055 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        if (this == obj) {
            return true;
        }
        if (obj != null && C13110ef.class == obj.getClass()) {
            boolean zEquals = this.f98057.equals(((C13110ef) obj).f98057);
            f98056 = (f98055 + 83) % 128;
            return zEquals;
        }
        int i4 = f98056 + 21;
        f98055 = i4 % 128;
        if (i4 % 2 != 0) {
            return false;
        }
        throw null;
    }

    public final int hashCode() {
        String str = this.f98057;
        if (str != null) {
            f98056 = (f98055 + 21) % 128;
            return str.hashCode();
        }
        int i3 = f98055 + 27;
        f98056 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 85 / 0;
        }
        return 0;
    }

    public final String toString() {
        int i3 = f98056 + 119;
        f98055 = i3 % 128;
        if (i3 % 2 == 0) {
            m92568();
            throw null;
        }
        String strM92568 = m92568();
        f98055 = (f98056 + 31) % 128;
        return strM92568;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13103dz
    /* JADX INFO: renamed from: ﻛ */
    public final C13098du mo92511(C13094dq c13094dq, C13059ci c13059ci) {
        try {
            C13098du c13098du = new C13098du(c13094dq.m92507(m92568()));
            int i3 = f98056 + 85;
            f98055 = i3 % 128;
            if (i3 % 2 != 0) {
                return c13098du;
            }
            throw null;
        } catch (Exception e3) {
            C13093dp c13093dpM92058 = c13059ci.m92058(m92568());
            if (c13093dpM92058 != null) {
                C13098du c13098du2 = new C13098du(c13093dpM92058);
                int i4 = f98056 + 59;
                f98055 = i4 % 128;
                if (i4 % 2 != 0) {
                    return c13098du2;
                }
                throw null;
            }
            String strM92050 = c13059ci.m92050();
            StringBuilder sb = new StringBuilder();
            sb.append(m92567(28 - ExpandableListView.getPackedPositionGroup(0L), (byte) (41 - TextUtils.getOffsetAfter("", 0)), "\u0001\u0002\u0002\u0003\u0002\u0000\u0005\u0006\u0007\u0004\n\u0004\n\u000b\b\u000f\u0000\u0007\u000e\u000f\u0000\u0005\u009c\u009c\u000e\u0006\u000f\u0007").intern());
            sb.append(this);
            sb.append(m92550());
            C13066cp.m92184(strM92050, sb.toString(), e3);
            return new C13098du(null);
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    public final String m92568() {
        int i3 = f98056 + 117;
        f98055 = i3 % 128;
        if (i3 % 2 != 0) {
            return this.f98057;
        }
        int i4 = 94 / 0;
        return this.f98057;
    }
}
