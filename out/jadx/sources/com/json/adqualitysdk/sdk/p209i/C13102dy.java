package com.json.adqualitysdk.sdk.p209i;

import java.io.UnsupportedEncodingException;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.dy */
/* JADX INFO: loaded from: classes9.dex */
public final class C13102dy extends AbstractC13103dz {

    /* JADX INFO: renamed from: ﻛ */
    private static int f98010 = 1;

    /* JADX INFO: renamed from: ﾇ */
    private static int f98011;

    /* JADX INFO: renamed from: ﾒ */
    private static char[] f98012 = {'*', 'b', 'b'};

    /* JADX INFO: renamed from: ﻐ */
    private AbstractC13103dz f98013;

    /* JADX INFO: renamed from: ｋ */
    private C13110ef f98014;

    public C13102dy(C13110ef c13110ef, AbstractC13103dz abstractC13103dz, C13090dm c13090dm) {
        super(c13090dm);
        this.f98014 = c13110ef;
        this.f98013 = abstractC13103dz;
    }

    /* JADX INFO: renamed from: ﾇ */
    private static String m92546(String str, boolean z2, int[] iArr) throws UnsupportedEncodingException {
        String str2;
        Object bytes = str;
        if (str != null) {
            bytes = str.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        synchronized (C13158g.f98230) {
            try {
                int i3 = iArr[0];
                int i4 = iArr[1];
                int i5 = iArr[2];
                int i6 = iArr[3];
                char[] cArr = new char[i4];
                System.arraycopy(f98012, i3, cArr, 0, i4);
                if (bArr != null) {
                    char[] cArr2 = new char[i4];
                    C13158g.f98229 = 0;
                    char c3 = 0;
                    while (true) {
                        int i7 = C13158g.f98229;
                        if (i7 >= i4) {
                            break;
                        }
                        if (bArr[i7] == 1) {
                            cArr2[i7] = (char) (((cArr[i7] << 1) + 1) - c3);
                        } else {
                            cArr2[i7] = (char) ((cArr[i7] << 1) - c3);
                        }
                        c3 = cArr2[i7];
                        C13158g.f98229 = i7 + 1;
                    }
                    cArr = cArr2;
                }
                if (i6 > 0) {
                    char[] cArr3 = new char[i4];
                    System.arraycopy(cArr, 0, cArr3, 0, i4);
                    int i8 = i4 - i6;
                    System.arraycopy(cArr3, 0, cArr, i8, i6);
                    System.arraycopy(cArr3, i6, cArr, 0, i8);
                }
                if (z2) {
                    char[] cArr4 = new char[i4];
                    C13158g.f98229 = 0;
                    while (true) {
                        int i9 = C13158g.f98229;
                        if (i9 >= i4) {
                            break;
                        }
                        cArr4[i9] = cArr[(i4 - i9) - 1];
                        C13158g.f98229 = i9 + 1;
                    }
                    cArr = cArr4;
                }
                if (i5 > 0) {
                    C13158g.f98229 = 0;
                    while (true) {
                        int i10 = C13158g.f98229;
                        if (i10 >= i4) {
                            break;
                        }
                        cArr[i10] = (char) (cArr[i10] - iArr[2]);
                        C13158g.f98229 = i10 + 1;
                    }
                }
                str2 = new String(cArr);
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0039, code lost:
    
        if (r5.f98014 != null) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        f98011 = (f98010 + 99) % 128;
        if (this == obj) {
            return true;
        }
        if (obj != null && C13102dy.class == obj.getClass()) {
            C13102dy c13102dy = (C13102dy) obj;
            C13110ef c13110ef = this.f98014;
            if (c13110ef != null) {
                f98011 = (f98010 + 119) % 128;
                if (!c13110ef.equals(c13102dy.f98014)) {
                    f98010 = (f98011 + 107) % 128;
                    return false;
                }
                AbstractC13103dz abstractC13103dz = this.f98013;
                AbstractC13103dz abstractC13103dz2 = c13102dy.f98013;
                if (abstractC13103dz != null) {
                    return abstractC13103dz.equals(abstractC13103dz2);
                }
                if (abstractC13103dz2 == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode;
        C13110ef c13110ef = this.f98014;
        int iHashCode2 = 0;
        if (c13110ef != null) {
            iHashCode = c13110ef.hashCode();
            f98011 = (f98010 + 53) % 128;
        } else {
            iHashCode = 0;
        }
        int i3 = iHashCode * 31;
        AbstractC13103dz abstractC13103dz = this.f98013;
        if (abstractC13103dz != null) {
            f98011 = (f98010 + 65) % 128;
            iHashCode2 = abstractC13103dz.hashCode();
        }
        return i3 + iHashCode2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f98014);
        sb.append(m92546("\u0000\u0001\u0001", true, new int[]{0, 3, 52, 0}).intern());
        sb.append(this.f98013);
        String string = sb.toString();
        f98011 = (f98010 + 63) % 128;
        return string;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13103dz
    /* JADX INFO: renamed from: ﻛ */
    public final C13098du mo92511(C13094dq c13094dq, C13059ci c13059ci) {
        C13098du c13098duM92552;
        int i3 = f98010 + 71;
        f98011 = i3 % 128;
        if (i3 % 2 != 0) {
            c13098duM92552 = this.f98013.m92552(c13094dq, c13059ci);
            c13094dq.m92509(this.f98014.m92568(), c13098duM92552.m92538());
            int i4 = 94 / 0;
        } else {
            c13098duM92552 = this.f98013.m92552(c13094dq, c13059ci);
            c13094dq.m92509(this.f98014.m92568(), c13098duM92552.m92538());
        }
        int i5 = f98011 + 95;
        f98010 = i5 % 128;
        if (i5 % 2 != 0) {
            return c13098duM92552;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ */
    public final C13110ef m92547() {
        int i3 = (f98010 + 25) % 128;
        f98011 = i3;
        C13110ef c13110ef = this.f98014;
        int i4 = i3 + 67;
        f98010 = i4 % 128;
        if (i4 % 2 != 0) {
            return c13110ef;
        }
        throw null;
    }
}
