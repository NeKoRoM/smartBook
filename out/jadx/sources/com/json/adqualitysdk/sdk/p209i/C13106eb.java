package com.json.adqualitysdk.sdk.p209i;

import com.json.InterfaceC13347c3;
import java.io.UnsupportedEncodingException;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.eb */
/* JADX INFO: loaded from: classes2.dex */
public final class C13106eb extends AbstractC13103dz {

    /* JADX INFO: renamed from: ﻐ */
    private static int f98031 = 0;

    /* JADX INFO: renamed from: ﻛ */
    private static char[] f98032 = {23};

    /* JADX INFO: renamed from: ﾇ */
    private static int f98033 = 1;

    /* JADX INFO: renamed from: ｋ */
    private AbstractC13103dz f98034;

    /* JADX INFO: renamed from: ﾒ */
    private String f98035;

    public C13106eb(AbstractC13103dz abstractC13103dz, String str, C13090dm c13090dm) {
        super(c13090dm);
        this.f98034 = abstractC13103dz;
        this.f98035 = str;
    }

    /* JADX INFO: renamed from: ﾒ */
    private static String m92558(String str, boolean z2, int[] iArr) throws UnsupportedEncodingException {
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
                System.arraycopy(f98032, i3, cArr, 0, i4);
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

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0033, code lost:
    
        if (r0.equals(r6.f98034) == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0038, code lost:
    
        if (r6.f98034 != null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003a, code lost:
    
        r6 = com.json.adqualitysdk.sdk.p209i.C13106eb.f98033 + 15;
        com.json.adqualitysdk.sdk.p209i.C13106eb.f98031 = r6 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0044, code lost:
    
        if ((r6 % 2) != 0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0046, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0047, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0048, code lost:
    
        r0 = r5.f98035;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004a, code lost:
    
        if (r0 == null) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004c, code lost:
    
        r1 = com.json.adqualitysdk.sdk.p209i.C13106eb.f98033 + 49;
        com.json.adqualitysdk.sdk.p209i.C13106eb.f98031 = r1 % 128;
        r1 = r1 % 2;
        r6 = r6.f98035;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0058, code lost:
    
        if (r1 != 0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005e, code lost:
    
        return r0.equals(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005f, code lost:
    
        r0.equals(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0062, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0065, code lost:
    
        if (r6.f98035 != null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0067, code lost:
    
        r6 = com.json.adqualitysdk.sdk.p209i.C13106eb.f98033 + 81;
        com.json.adqualitysdk.sdk.p209i.C13106eb.f98031 = r6 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0071, code lost:
    
        if ((r6 % 2) == 0) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0073, code lost:
    
        r6 = 29 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0076, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        int i3 = f98031;
        f98033 = (i3 + 77) % 128;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            f98033 = (i3 + 73) % 128;
            if (C13106eb.class == obj.getClass()) {
                C13106eb c13106eb = (C13106eb) obj;
                AbstractC13103dz abstractC13103dz = this.f98034;
                if (abstractC13103dz != null) {
                    f98031 = (f98033 + 47) % 128;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode;
        int i3 = f98031;
        int i4 = i3 + 23;
        f98033 = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
        AbstractC13103dz abstractC13103dz = this.f98034;
        int iHashCode2 = 0;
        if (abstractC13103dz != null) {
            f98033 = (i3 + 13) % 128;
            iHashCode = abstractC13103dz.hashCode();
            f98031 = (f98033 + 45) % 128;
        } else {
            iHashCode = 0;
        }
        int i5 = iHashCode * 31;
        String str = this.f98035;
        if (str != null) {
            int i6 = f98031 + 35;
            f98033 = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 29 / 0;
                iHashCode2 = str.hashCode();
            } else {
                iHashCode2 = str.hashCode();
            }
        }
        return i5 + iHashCode2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f98034.toString());
        sb.append(m92558("\u0000", false, new int[]{0, 1, 0, 1}).intern());
        sb.append(this.f98035);
        String string = sb.toString();
        int i3 = f98031 + InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL;
        f98033 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 69 / 0;
        }
        return string;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13103dz
    /* JADX INFO: renamed from: ﻛ */
    public final C13098du mo92511(C13094dq c13094dq, C13059ci c13059ci) {
        int i3 = f98033 + 53;
        f98031 = i3 % 128;
        if (i3 % 2 != 0) {
            boolean z2 = this.f98034.m92552(c13094dq, c13059ci).m92538() instanceof C13059ci;
            throw null;
        }
        Object objM92538 = this.f98034.m92552(c13094dq, c13059ci).m92538();
        if (objM92538 instanceof C13059ci) {
            return new C13098du(((C13059ci) objM92538).m92058(this.f98035));
        }
        try {
            C13098du c13098du = new C13098du(objM92538.getClass().getDeclaredField(this.f98035).get(objM92538));
            f98033 = (f98031 + 33) % 128;
            return c13098du;
        } catch (Exception unused) {
            return new C13098du(null);
        }
    }
}
