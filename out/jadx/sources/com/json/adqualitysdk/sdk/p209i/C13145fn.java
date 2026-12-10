package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.media.AudioTrack;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.fn */
/* JADX INFO: loaded from: classes2.dex */
public final class C13145fn extends AbstractC13149fr {

    /* JADX INFO: renamed from: ﱟ */
    private static char f98160 = 49282;

    /* JADX INFO: renamed from: ﱡ */
    private static int f98161 = 1;

    /* JADX INFO: renamed from: ﺙ */
    private static char f98162 = 61524;

    /* JADX INFO: renamed from: ﻏ */
    private static int f98163 = 0;

    /* JADX INFO: renamed from: ﻛ */
    private static char f98164 = 15465;

    /* JADX INFO: renamed from: ﾇ */
    private static char f98165 = 33723;

    /* JADX INFO: renamed from: ﻐ */
    private AbstractC13103dz f98166;

    /* JADX INFO: renamed from: ｋ */
    private AbstractC13149fr f98167;

    /* JADX INFO: renamed from: ﾒ */
    private AbstractC13149fr f98168;

    public C13145fn(AbstractC13103dz abstractC13103dz, AbstractC13149fr abstractC13149fr, AbstractC13149fr abstractC13149fr2) {
        this.f98166 = abstractC13103dz;
        this.f98168 = abstractC13149fr;
        this.f98167 = abstractC13149fr2;
    }

    /* JADX INFO: renamed from: ｋ */
    private static String m92602(String str, int i3) {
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
                            char c5 = (char) (c3 - (((c4 + i5) ^ ((c4 << 4) + f98162)) ^ ((c4 >>> 5) + f98160)));
                            cArr3[1] = c5;
                            cArr3[0] = (char) (c4 - (((c5 >>> 5) + f98164) ^ ((c5 + i5) ^ ((c5 << 4) + f98165))));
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

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0050, code lost:
    
        if (r5.f98168 != null) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        if (this == obj) {
            int i3 = f98163 + 69;
            f98161 = i3 % 128;
            return i3 % 2 != 0;
        }
        if (obj == null || C13145fn.class != obj.getClass()) {
            f98161 = (f98163 + 83) % 128;
            return false;
        }
        C13145fn c13145fn = (C13145fn) obj;
        AbstractC13103dz abstractC13103dz = this.f98166;
        if (abstractC13103dz == null ? c13145fn.f98166 != null : !abstractC13103dz.equals(c13145fn.f98166)) {
            return false;
        }
        AbstractC13149fr abstractC13149fr = this.f98168;
        if (abstractC13149fr != null) {
            f98163 = (f98161 + 125) % 128;
            if (!abstractC13149fr.equals(c13145fn.f98168)) {
                f98161 = (f98163 + 71) % 128;
                return false;
            }
            AbstractC13149fr abstractC13149fr2 = this.f98167;
            AbstractC13149fr abstractC13149fr3 = c13145fn.f98167;
            if (abstractC13149fr2 != null) {
                return abstractC13149fr2.equals(abstractC13149fr3);
            }
            return abstractC13149fr3 == null;
        }
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        AbstractC13103dz abstractC13103dz = this.f98166;
        if (abstractC13103dz != null) {
            int i3 = f98161 + 1;
            f98163 = i3 % 128;
            if (i3 % 2 != 0) {
                iHashCode = abstractC13103dz.hashCode();
                int i4 = 54 / 0;
            } else {
                iHashCode = abstractC13103dz.hashCode();
            }
        } else {
            iHashCode = 0;
        }
        int i5 = iHashCode * 31;
        AbstractC13149fr abstractC13149fr = this.f98168;
        if (abstractC13149fr != null) {
            iHashCode2 = abstractC13149fr.hashCode();
            f98161 = (f98163 + 1) % 128;
        } else {
            iHashCode2 = 0;
        }
        int i6 = (i5 + iHashCode2) * 31;
        AbstractC13149fr abstractC13149fr2 = this.f98167;
        int iHashCode3 = i6 + (abstractC13149fr2 != null ? abstractC13149fr2.hashCode() : 0);
        f98163 = (f98161 + 97) % 128;
        return iHashCode3;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(m92602("\uecf7\ud9a2립佚", (ViewConfiguration.getTouchSlop() >> 8) + 4).intern());
        sb.append(this.f98166);
        sb.append(m92602("撯ᒷ", (ViewConfiguration.getPressedStateDuration() >> 16) + 1).intern());
        if (!(!(this.f98168 instanceof C13142fk))) {
            f98161 = (f98163 + 123) % 128;
            sb.append(m92602("蓤ⱐ", TextUtils.indexOf("", "", 0, 0) + 1).intern());
            f98161 = (f98163 + 9) % 128;
        } else {
            sb.append(m92602("㵎᠊", (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))).intern());
        }
        sb.append(this.f98168);
        AbstractC13149fr abstractC13149fr = this.f98167;
        if (abstractC13149fr != null) {
            if (abstractC13149fr instanceof C13142fk) {
                int i3 = f98163 + 7;
                f98161 = i3 % 128;
                sb.append(m92602("蓤ⱐ", i3 % 2 == 0 ? 0 % (KeyEvent.getMaxKeyCode() % 31) : 1 - (KeyEvent.getMaxKeyCode() >> 16)).intern());
            } else {
                sb.append(m92602("㵎᠊", Color.rgb(0, 0, 0) + 16777217).intern());
            }
            sb.append(m92602("ป恗餎꒝", View.resolveSizeAndState(0, 0, 0) + 4).intern());
            if (!(this.f98167 instanceof C13142fk)) {
                sb.append(m92602("㵎᠊", (ViewConfiguration.getLongPressTimeout() >> 16) + 1).intern());
                f98161 = (f98163 + 39) % 128;
            } else {
                f98161 = (f98163 + 33) % 128;
                sb.append(m92602("蓤ⱐ", (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))).intern());
            }
            sb.append(this.f98167);
        }
        return sb.toString();
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13149fr
    /* JADX INFO: renamed from: ﻛ */
    public final C13098du mo92596(C13094dq c13094dq, C13059ci c13059ci) {
        f98161 = (f98163 + 27) % 128;
        if (!this.f98166.m92552(c13094dq, c13059ci).m92537()) {
            AbstractC13149fr abstractC13149fr = this.f98167;
            if (abstractC13149fr == null) {
                return new C13098du(Boolean.FALSE);
            }
            f98161 = (f98163 + 69) % 128;
            return abstractC13149fr.mo92596(c13094dq, c13059ci);
        }
        f98163 = (f98161 + 25) % 128;
        C13098du c13098duMo92596 = this.f98168.mo92596(c13094dq, c13059ci);
        int i3 = f98163 + 99;
        f98161 = i3 % 128;
        if (i3 % 2 != 0) {
            return c13098duMo92596;
        }
        throw null;
    }
}
