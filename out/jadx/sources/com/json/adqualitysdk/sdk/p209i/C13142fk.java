package com.json.adqualitysdk.sdk.p209i;

import android.media.AudioTrack;
import android.text.TextUtils;
import android.view.ViewConfiguration;
import com.json.InterfaceC13347c3;
import java.util.List;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.fk */
/* JADX INFO: loaded from: classes12.dex */
public final class C13142fk extends AbstractC13149fr {

    /* JADX INFO: renamed from: ﻛ */
    private static int[] f98144 = {-1671424336, -2027150409, -923997006, 731835637, 1078872449, -193579231, -964554221, 1282432273, 1185350504, -679824204, -591306663, 2061643878, 218113827, -1103266745, 255403512, -832399120, 1396216143, -548754342};

    /* JADX INFO: renamed from: ｋ */
    private static int f98145 = 0;

    /* JADX INFO: renamed from: ﾒ */
    private static int f98146 = 1;

    /* JADX INFO: renamed from: ﾇ */
    private AbstractC13149fr[] f98147;

    public C13142fk(List<AbstractC13149fr> list) {
        AbstractC13149fr[] abstractC13149frArr = new AbstractC13149fr[list.size()];
        this.f98147 = abstractC13149frArr;
        list.toArray(abstractC13149frArr);
    }

    /* JADX INFO: renamed from: ﾒ */
    private static String m92598(int[] iArr, int i3) {
        String str;
        synchronized (C13104e.f98024) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[iArr.length << 1];
                int[] iArr2 = (int[]) f98144.clone();
                C13104e.f98023 = 0;
                while (true) {
                    int i4 = C13104e.f98023;
                    if (i4 < iArr.length) {
                        int i5 = iArr[i4];
                        char c3 = (char) (i5 >> 16);
                        cArr[0] = c3;
                        char c4 = (char) i5;
                        cArr[1] = c4;
                        char c5 = (char) (iArr[i4 + 1] >> 16);
                        cArr[2] = c5;
                        char c6 = (char) iArr[i4 + 1];
                        cArr[3] = c6;
                        C13104e.f98022 = (c3 << 16) + c4;
                        C13104e.f98025 = (c5 << 16) + c6;
                        C13104e.m92554(iArr2);
                        for (int i6 = 0; i6 < 16; i6++) {
                            int i7 = C13104e.f98022 ^ iArr2[i6];
                            C13104e.f98022 = i7;
                            C13104e.f98025 = C13104e.m92553(i7) ^ C13104e.f98025;
                            int i8 = C13104e.f98022;
                            C13104e.f98022 = C13104e.f98025;
                            C13104e.f98025 = i8;
                        }
                        int i9 = C13104e.f98022;
                        C13104e.f98022 = C13104e.f98025;
                        C13104e.f98025 = i9;
                        C13104e.f98025 = i9 ^ iArr2[16];
                        C13104e.f98022 ^= iArr2[17];
                        int i10 = C13104e.f98023;
                        int i11 = C13104e.f98022;
                        cArr[0] = (char) (i11 >>> 16);
                        cArr[1] = (char) i11;
                        int i12 = C13104e.f98025;
                        cArr[2] = (char) (i12 >>> 16);
                        cArr[3] = (char) i12;
                        C13104e.m92554(iArr2);
                        int i13 = C13104e.f98023;
                        cArr2[i13 << 1] = cArr[0];
                        cArr2[(i13 << 1) + 1] = cArr[1];
                        cArr2[(i13 << 1) + 2] = cArr[2];
                        cArr2[(i13 << 1) + 3] = cArr[3];
                        C13104e.f98023 = i13 + 2;
                    } else {
                        str = new String(cArr2, 0, i3);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            int i3 = f98146 + InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL;
            f98145 = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            if (C13142fk.class == obj.getClass()) {
                C13142fk c13142fk = (C13142fk) obj;
                AbstractC13149fr[] abstractC13149frArr = this.f98147;
                if (abstractC13149frArr == null) {
                    if (c13142fk.f98147 != null) {
                        return false;
                    }
                    int i4 = f98145 + 79;
                    f98146 = i4 % 128;
                    return i4 % 2 != 0;
                }
                int i5 = f98146 + 57;
                f98145 = i5 % 128;
                int i6 = i5 % 2;
                AbstractC13149fr[] abstractC13149frArr2 = c13142fk.f98147;
                if (i6 == 0) {
                    return abstractC13149frArr.equals(abstractC13149frArr2);
                }
                int i7 = 84 / 0;
                return abstractC13149frArr.equals(abstractC13149frArr2);
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0027, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0028, code lost:
    
        r0 = r0 + 97;
        com.json.adqualitysdk.sdk.p209i.C13142fk.f98145 = r0 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0030, code lost:
    
        if ((r0 % 2) != 0) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0032, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0034, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0012, code lost:
    
        if (r4.f98147 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0017, code lost:
    
        if (r4.f98147 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0019, code lost:
    
        r0 = r4.f98147.hashCode();
        com.json.adqualitysdk.sdk.p209i.C13142fk.f98146 = (com.json.adqualitysdk.sdk.p209i.C13142fk.f98145 + 123) % 128;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int hashCode() {
        int i3 = f98146;
        int i4 = i3 + 123;
        f98145 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 21 / 0;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(m92598(new int[]{-402982558, 1453499767}, (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 1).intern());
        AbstractC13149fr[] abstractC13149frArr = this.f98147;
        f98146 = (f98145 + 83) % 128;
        for (AbstractC13149fr abstractC13149fr : abstractC13149frArr) {
            f98145 = (f98146 + 11) % 128;
            sb.append(m92598(new int[]{555754799, -1704364399}, 3 - TextUtils.indexOf((CharSequence) "", '0')).intern());
            sb.append(abstractC13149fr.toString());
            sb.append(m92598(new int[]{1365631229, 1373256013}, TextUtils.getOffsetBefore("", 0) + 1).intern());
        }
        sb.append(m92598(new int[]{-577931809, -219638143}, (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 1).intern());
        return sb.toString();
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13149fr
    /* JADX INFO: renamed from: ﻛ */
    public final C13098du mo92596(C13094dq c13094dq, C13059ci c13059ci) {
        C13098du c13098du = new C13098du(null);
        C13094dq c13094dq2 = new C13094dq(c13094dq);
        AbstractC13149fr[] abstractC13149frArr = this.f98147;
        int length = abstractC13149frArr.length;
        f98146 = (f98145 + 15) % 128;
        for (int i3 = 0; i3 < length; i3++) {
            int i4 = f98145 + 83;
            f98146 = i4 % 128;
            if (i4 % 2 == 0) {
                abstractC13149frArr[i3].mo92596(c13094dq2, c13059ci).m92534();
                throw null;
            }
            c13098du = abstractC13149frArr[i3].mo92596(c13094dq2, c13059ci);
            if (c13098du.m92534() || c13098du.m92535() || c13098du.m92532()) {
                return c13098du;
            }
        }
        return c13098du;
    }
}
