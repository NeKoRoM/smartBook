package com.json.adqualitysdk.sdk.p209i;

import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.json.InterfaceC13347c3;
import okhttp3.internal.http2.Settings;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.fm */
/* JADX INFO: loaded from: classes.dex */
public final class C13144fm extends AbstractC13149fr {

    /* JADX INFO: renamed from: ﮐ */
    private static int f98151 = 0;

    /* JADX INFO: renamed from: ﱟ */
    private static char f98152 = 0;

    /* JADX INFO: renamed from: ﺙ */
    private static int f98153 = 1;

    /* JADX INFO: renamed from: ﻏ */
    private static int f98154 = 0;

    /* JADX INFO: renamed from: ﻛ */
    private static long f98155 = 2278220960851398579L;

    /* JADX INFO: renamed from: ﻐ */
    private AbstractC13149fr f98156;

    /* JADX INFO: renamed from: ｋ */
    private AbstractC13103dz f98157;

    /* JADX INFO: renamed from: ﾇ */
    private AbstractC13103dz f98158;

    /* JADX INFO: renamed from: ﾒ */
    private AbstractC13103dz f98159;

    public C13144fm(AbstractC13103dz abstractC13103dz, AbstractC13103dz abstractC13103dz2, AbstractC13103dz abstractC13103dz3, AbstractC13149fr abstractC13149fr) {
        this.f98159 = abstractC13103dz;
        this.f98158 = abstractC13103dz2;
        this.f98157 = abstractC13103dz3;
        this.f98156 = abstractC13149fr;
    }

    /* JADX INFO: renamed from: ﻐ */
    private static String m92600(String str, String str2, String str3, char c3, int i3) {
        String str4;
        Object charArray = str3;
        if (str3 != null) {
            charArray = str3.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        Object charArray2 = str2;
        if (str2 != null) {
            charArray2 = str2.toCharArray();
        }
        char[] cArr2 = (char[]) charArray2;
        Object charArray3 = str;
        if (str != null) {
            charArray3 = str.toCharArray();
        }
        char[] cArr3 = (char[]) charArray3;
        synchronized (C13239j.f98781) {
            try {
                char[] cArr4 = (char[]) cArr.clone();
                char[] cArr5 = (char[]) cArr3.clone();
                cArr4[0] = (char) (c3 ^ cArr4[0]);
                cArr5[2] = (char) (cArr5[2] + ((char) i3));
                int length = cArr2.length;
                char[] cArr6 = new char[length];
                C13239j.f98779 = 0;
                while (true) {
                    int i4 = C13239j.f98779;
                    if (i4 < length) {
                        int i5 = (i4 + 2) % 4;
                        int i6 = (i4 + 3) % 4;
                        int i7 = cArr4[i4 % 4] * 32718;
                        char c4 = cArr5[i5];
                        char c5 = (char) ((i7 + c4) % Settings.DEFAULT_INITIAL_WINDOW_SIZE);
                        C13239j.f98780 = c5;
                        cArr5[i6] = (char) (((cArr4[i6] * 32718) + c4) / Settings.DEFAULT_INITIAL_WINDOW_SIZE);
                        cArr4[i6] = c5;
                        int i8 = C13239j.f98779;
                        cArr6[i8] = (char) (((((long) (c5 ^ cArr2[i8])) ^ f98155) ^ ((long) f98154)) ^ ((long) f98152));
                        C13239j.f98779 = i8 + 1;
                    } else {
                        str4 = new String(cArr6);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str4;
    }

    /* JADX INFO: renamed from: ﾇ */
    private static C13098du m92601(AbstractC13103dz abstractC13103dz, C13094dq c13094dq, C13059ci c13059ci) {
        f98151 = (f98153 + 63) % 128;
        if (abstractC13103dz != null) {
            return abstractC13103dz.m92552(c13094dq, c13059ci);
        }
        C13098du c13098du = new C13098du(null);
        int i3 = f98153 + InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR;
        f98151 = i3 % 128;
        if (i3 % 2 == 0) {
            return c13098du;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0037, code lost:
    
        if (r2.equals(r6.f98158) == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x003c, code lost:
    
        if (r6.f98158 != null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x003e, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x003f, code lost:
    
        r2 = r5.f98157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0041, code lost:
    
        if (r2 == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0043, code lost:
    
        r3 = com.json.adqualitysdk.sdk.p209i.C13144fm.f98151 + 119;
        com.json.adqualitysdk.sdk.p209i.C13144fm.f98153 = r3 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x004d, code lost:
    
        if ((r3 % 2) == 0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0055, code lost:
    
        if (r2.equals(r6.f98157) != false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0058, code lost:
    
        r2.equals(r6.f98157);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x005e, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0061, code lost:
    
        if (r6.f98157 == null) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0063, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0064, code lost:
    
        r2 = r5.f98156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0066, code lost:
    
        if (r2 == null) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0068, code lost:
    
        com.json.adqualitysdk.sdk.p209i.C13144fm.f98151 = (com.json.adqualitysdk.sdk.p209i.C13144fm.f98153 + 17) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0076, code lost:
    
        return r2.equals(r6.f98156);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0079, code lost:
    
        if (r6.f98156 != null) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x007b, code lost:
    
        com.json.adqualitysdk.sdk.p209i.C13144fm.f98153 = (com.json.adqualitysdk.sdk.p209i.C13144fm.f98151 + 11) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0083, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C13144fm.class == obj.getClass()) {
            C13144fm c13144fm = (C13144fm) obj;
            AbstractC13103dz abstractC13103dz = this.f98159;
            if (abstractC13103dz == null ? c13144fm.f98159 != null : !abstractC13103dz.equals(c13144fm.f98159)) {
                return false;
            }
            AbstractC13103dz abstractC13103dz2 = this.f98158;
            if (abstractC13103dz2 != null) {
                f98153 = (f98151 + 87) % 128;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode;
        AbstractC13103dz abstractC13103dz = this.f98159;
        int iHashCode2 = (abstractC13103dz != null ? abstractC13103dz.hashCode() : 0) * 31;
        AbstractC13103dz abstractC13103dz2 = this.f98158;
        int iHashCode3 = (iHashCode2 + (abstractC13103dz2 != null ? abstractC13103dz2.hashCode() : 0)) * 31;
        AbstractC13103dz abstractC13103dz3 = this.f98157;
        if (abstractC13103dz3 != null) {
            f98153 = (f98151 + 119) % 128;
            iHashCode = abstractC13103dz3.hashCode();
        } else {
            f98151 = (f98153 + 29) % 128;
            iHashCode = 0;
        }
        int i3 = (iHashCode3 + iHashCode) * 31;
        AbstractC13149fr abstractC13149fr = this.f98156;
        return i3 + (abstractC13149fr != null ? abstractC13149fr.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(m92600("辳덥\udde4ᾝ", "ܰ扥㍛ࣚ⬠", "䏚ﾺ㡳섎", (char) (3639 - MotionEvent.axisFromString("")), (ViewConfiguration.getWindowTouchSlop() >> 8) + 1946139203).intern());
        AbstractC13103dz abstractC13103dz = this.f98159;
        if (abstractC13103dz != null) {
            sb.append(abstractC13103dz);
        }
        sb.append(m92600("辳덥\udde4ᾝ", "锠쎋", "劰匜\udba5뱭", (char) (28122 - MotionEvent.axisFromString("")), (-1) - TextUtils.lastIndexOf("", '0')).intern());
        sb.append(this.f98158);
        sb.append(m92600("辳덥\udde4ᾝ", "锠쎋", "劰匜\udba5뱭", (char) (Drawable.resolveOpacity(0, 0) + 28123), (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) - 1).intern());
        AbstractC13103dz abstractC13103dz2 = this.f98157;
        if (abstractC13103dz2 != null) {
            int i3 = f98151 + 37;
            f98153 = i3 % 128;
            if (i3 % 2 == 0) {
                sb.append(abstractC13103dz2);
                throw null;
            }
            sb.append(abstractC13103dz2);
            f98153 = (f98151 + 83) % 128;
        }
        sb.append(m92600("辳덥\udde4ᾝ", "䤽툭", "\ue042⭛뺨翯", (char) (61375 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))), (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) - 1).intern());
        sb.append(this.f98156);
        return sb.toString();
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13149fr
    /* JADX INFO: renamed from: ﻛ */
    public final C13098du mo92596(C13094dq c13094dq, C13059ci c13059ci) {
        m92601(this.f98159, c13094dq, c13059ci);
        f98153 = (f98151 + 65) % 128;
        while (this.f98158.m92552(c13094dq, c13059ci).m92537()) {
            C13098du c13098duMo92596 = this.f98156.mo92596(c13094dq, c13059ci);
            if (c13098duMo92596.m92535()) {
                break;
            }
            if (c13098duMo92596.m92534()) {
                f98153 = (f98151 + 99) % 128;
                return c13098duMo92596;
            }
            m92601(this.f98157, c13094dq, c13059ci);
        }
        return new C13098du(null);
    }
}
