package com.json.adqualitysdk.sdk.p209i;

import android.text.TextUtils;
import android.view.ViewConfiguration;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.fq */
/* JADX INFO: loaded from: classes11.dex */
public final class C13148fq extends AbstractC13149fr {

    /* JADX INFO: renamed from: ﻛ */
    private static long f98179 = -6436339404437565125L;

    /* JADX INFO: renamed from: ｋ */
    private static int f98180 = 0;

    /* JADX INFO: renamed from: ﾒ */
    private static int f98181 = 1;

    /* JADX INFO: renamed from: ﻐ */
    private AbstractC13103dz f98182;

    /* JADX INFO: renamed from: ﾇ */
    private AbstractC13149fr f98183;

    public C13148fq(AbstractC13103dz abstractC13103dz, AbstractC13149fr abstractC13149fr) {
        this.f98182 = abstractC13103dz;
        this.f98183 = abstractC13149fr;
    }

    /* JADX INFO: renamed from: ｋ */
    private static String m92606(String str, int i3) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13131f.f98117) {
            try {
                C13131f.f98116 = i3;
                char[] cArr2 = new char[cArr.length];
                C13131f.f98118 = 0;
                while (true) {
                    int i4 = C13131f.f98118;
                    if (i4 < cArr.length) {
                        cArr2[i4] = (char) (((long) (cArr[i4] ^ (C13131f.f98116 * i4))) ^ f98179);
                        C13131f.f98118++;
                    } else {
                        str2 = new String(cArr2);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0038, code lost:
    
        if (r2.equals(r6.f98182) == false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0044, code lost:
    
        if (r6.f98182 != null) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0046, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0047, code lost:
    
        r2 = r5.f98183;
        r6 = r6.f98183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004b, code lost:
    
        if (r2 == null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0051, code lost:
    
        return r2.equals(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0052, code lost:
    
        if (r6 != null) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0054, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        if (this == obj) {
            f98181 = (f98180 + 63) % 128;
            return true;
        }
        if (obj != null) {
            f98180 = (f98181 + 17) % 128;
            if (C13148fq.class == obj.getClass()) {
                C13148fq c13148fq = (C13148fq) obj;
                AbstractC13103dz abstractC13103dz = this.f98182;
                if (abstractC13103dz != null) {
                    int i3 = f98180 + 25;
                    f98181 = i3 % 128;
                    if (i3 % 2 == 0) {
                        abstractC13103dz.equals(c13148fq.f98182);
                        throw null;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode;
        int i3 = (f98181 + 85) % 128;
        f98180 = i3;
        AbstractC13103dz abstractC13103dz = this.f98182;
        int iHashCode2 = 0;
        if (abstractC13103dz != null) {
            int i4 = i3 + 99;
            f98181 = i4 % 128;
            if (i4 % 2 == 0) {
                iHashCode = abstractC13103dz.hashCode();
                int i5 = 32 / 0;
            } else {
                iHashCode = abstractC13103dz.hashCode();
            }
        } else {
            iHashCode = 0;
        }
        int i6 = iHashCode * 31;
        AbstractC13149fr abstractC13149fr = this.f98183;
        if (abstractC13149fr != null) {
            iHashCode2 = abstractC13149fr.hashCode();
        } else {
            f98181 = (f98180 + 87) % 128;
        }
        return i6 + iHashCode2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(m92606("兌樀⟴\ue0ae밒禄㋡", TextUtils.getOffsetBefore("", 0) + 15187).intern());
        sb.append(this.f98182);
        sb.append(m92606("儒㭼", (ViewConfiguration.getJumpTapTimeout() >> 16) + 27239).intern());
        sb.append(this.f98183);
        String string = sb.toString();
        int i3 = f98181 + 19;
        f98180 = i3 % 128;
        if (i3 % 2 == 0) {
            return string;
        }
        throw null;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13149fr
    /* JADX INFO: renamed from: ﻛ */
    public final C13098du mo92596(C13094dq c13094dq, C13059ci c13059ci) {
        while (this.f98182.m92552(c13094dq, c13059ci).m92537()) {
            f98181 = (f98180 + 83) % 128;
            C13098du c13098duMo92596 = this.f98183.mo92596(c13094dq, c13059ci);
            if (c13098duMo92596.m92535()) {
                break;
            }
            if (c13098duMo92596.m92534()) {
                f98181 = (f98180 + 39) % 128;
                return c13098duMo92596;
            }
        }
        return new C13098du(null);
    }
}
