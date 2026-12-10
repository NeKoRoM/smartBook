package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.InterfaceC13347c3;
import io.appmetrica.analytics.BuildConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.bb */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractC13025bb extends C13078da implements InterfaceC13060cj {

    /* JADX INFO: renamed from: ﭴ */
    private static int f96806 = 1;

    /* JADX INFO: renamed from: ﮉ */
    private static int f96807 = 0;

    /* JADX INFO: renamed from: ﮐ */
    private static int f96808 = 17;

    /* JADX INFO: renamed from: ﱡ */
    private static int f96810 = -551835651;

    /* JADX INFO: renamed from: ﺙ */
    private static short[] f96811 = null;

    /* JADX INFO: renamed from: ﾇ */
    private static int f96813 = 1039354965;

    /* JADX INFO: renamed from: ﻐ */
    private String f96814;

    /* JADX INFO: renamed from: ﻛ */
    private Map<String, a> f96815;

    /* JADX INFO: renamed from: ｋ */
    private String f96816;

    /* JADX INFO: renamed from: ﾒ */
    private String f96817;

    /* JADX INFO: renamed from: ﻏ */
    private static byte[] f96812 = {0, -88, -113, -97, -110, -106, -104, -68, -112, -126, -80, -111, -96, 120, -61, -104, -93, -9, Ascii.f52481EM, 39, Ascii.f52490SO, 50, -44, Ascii.DC4, 3, Ascii.f52490SO, -113, -6, 65, -113, 66, -121, 62, -55, -5, 39, -119, 65, -93, 67, -56, -3, 61, -111, 65, 55, -92, 56, 41, -93, -47, -24, -109, 57, -106, 105, -16, -14, 114, 113, -13, 50, 44, 40, -11, Ascii.SYN, -119, 34, 125, -120, -12, 82, -79, 66, 69, -13, 114, 108, -48, -12, 113, 112, 116, -30, -11, -46, 111, 93, -6, 86, -7, 66, 77, -14, -3, -78, -104, -15, -11, -70, -8, 48, -71, -123, 36, -65, -15, -66, -95};

    /* JADX INFO: renamed from: ﱟ */
    private static int[] f96809 = {1818116667, -1938434195, 1958546065, 1028171577, 909878810, 1920288154, -1972600456, -183425844, -227112542, -397618036, 1322296758, -1108848933, 243158880, 151336379, 380014112, 1719877593, -2043607218, -889288530};

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.bb$a */
    /* JADX INFO: loaded from: classes11.dex */
    interface a {
        /* JADX INFO: renamed from: ﾇ */
        Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch);
    }

    public AbstractC13025bb(String str) {
        this.f96814 = str;
    }

    /* JADX INFO: renamed from: პ */
    static /* synthetic */ Object m91201(List list, Class cls) {
        f96806 = (f96807 + 83) % 128;
        Object objM92277 = C13078da.m92277(list, 0, cls);
        int i3 = f96806 + 7;
        f96807 = i3 % 128;
        if (i3 % 2 == 0) {
            return objM92277;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ */
    private static String m91202(int i3, int i4, int i5, short s2, byte b3) {
        String string;
        synchronized (C13271m.f99031) {
            try {
                StringBuilder sb = new StringBuilder();
                int i6 = f96808;
                int i7 = i5 + i6;
                int i8 = i7 == -1 ? 1 : 0;
                if (i8 != 0) {
                    byte[] bArr = f96812;
                    i7 = bArr != null ? (byte) (bArr[f96813 + i4] + i6) : (short) (f96811[f96813 + i4] + i6);
                }
                if (i7 > 0) {
                    C13271m.f99036 = ((i4 + i7) - 2) + f96813 + i8;
                    C13271m.f99032 = b3;
                    char c3 = (char) (i3 + f96810);
                    C13271m.f99033 = c3;
                    sb.append(c3);
                    C13271m.f99035 = C13271m.f99033;
                    C13271m.f99034 = 1;
                    while (C13271m.f99034 < i7) {
                        byte[] bArr2 = f96812;
                        if (bArr2 != null) {
                            int i9 = C13271m.f99036;
                            C13271m.f99036 = i9 - 1;
                            C13271m.f99033 = (char) (C13271m.f99035 + (((byte) (bArr2[i9] + s2)) ^ C13271m.f99032));
                        } else {
                            short[] sArr = f96811;
                            int i10 = C13271m.f99036;
                            C13271m.f99036 = i10 - 1;
                            C13271m.f99033 = (char) (C13271m.f99035 + (((short) (sArr[i10] + s2)) ^ C13271m.f99032));
                        }
                        sb.append(C13271m.f99033);
                        C13271m.f99035 = C13271m.f99033;
                        C13271m.f99034++;
                    }
                }
                string = sb.toString();
            } catch (Throwable th) {
                throw th;
            }
        }
        return string;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x023f  */
    /* JADX INFO: renamed from: ﻛ */
    private Class m91203(String str, boolean z2) {
        f96807 = (f96806 + 87) % 128;
        try {
            byte b3 = 6;
            if (str.contains(m91202(551835697 - TextUtils.getOffsetBefore("", 0), ((Process.getThreadPriority(0) + 20) >> 6) - 1039354909, TextUtils.indexOf((CharSequence) "", '0', 0, 0) - 17, (short) (Color.alpha(0) - 104), (byte) ((-12) - (Process.myTid() >> 22))).intern())) {
                int i3 = f96806 + InterfaceC13347c3.d.b.f99513d;
                f96807 = i3 % 128;
                if (i3 % 2 == 0) {
                    return C13266ka.m93229(str, z2);
                }
                C13266ka.m93229(str, z2);
                throw null;
            }
            switch (str.hashCode()) {
                case -1325958191:
                    if (!str.equals(m91202(551835751 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), (-1039354901) - (ViewConfiguration.getScrollDefaultDelay() >> 16), View.combineMeasuredStates(0, 0) - 18, (short) ((-16777162) - Color.rgb(0, 0, 0)), (byte) ((KeyEvent.getMaxKeyCode() >> 16) - 75)).intern())) {
                        b3 = -1;
                    } else {
                        b3 = 2;
                    }
                    break;
                case 104431:
                    if (!str.equals(m91202(Color.argb(0, 0, 0, 0) + 551835756, (ViewConfiguration.getWindowTouchSlop() >> 8) - 1039354908, (Process.myPid() >> 22) - 18, (short) (108 - (ViewConfiguration.getLongPressTimeout() >> 16)), (byte) ((ViewConfiguration.getDoubleTapTimeout() >> 16) - 40)).intern())) {
                        b3 = -1;
                    } else {
                        b3 = 0;
                    }
                    break;
                case 3029738:
                    if (!str.equals(m91204(new int[]{1197911509, 583690718}, KeyEvent.normalizeMetaState(0) + 4).intern())) {
                        b3 = -1;
                    } else {
                        b3 = 4;
                    }
                    break;
                case 3039496:
                    if (!str.equals(m91202(551835749 - View.MeasureSpec.makeMeasureSpec(0, 0), (-1039354891) - ((byte) KeyEvent.getModifierMetaStateMask()), Color.rgb(0, 0, 0) + 16777198, (short) ((ViewConfiguration.getTapTimeout() >> 16) - 22), (byte) ((-83) - ((Process.getThreadPriority(0) + 20) >> 6))).intern())) {
                        b3 = -1;
                    }
                    break;
                case 3052374:
                    if (!str.equals(m91204(new int[]{640941786, 918026088}, (Process.myTid() >> 22) + 4).intern())) {
                        b3 = -1;
                    } else {
                        b3 = 5;
                    }
                    break;
                case 3327612:
                    if (!str.equals(m91202(551835759 - View.resolveSizeAndState(0, 0, 0), TextUtils.lastIndexOf("", '0') - 1039354904, ((byte) KeyEvent.getModifierMetaStateMask()) - 17, (short) (TextUtils.getCapsMode("", 0, 0) - 43), (byte) ((-3) - TextUtils.lastIndexOf("", '0', 0, 0))).intern())) {
                        b3 = -1;
                    } else {
                        f96806 = (f96807 + InterfaceC13347c3.d.b.f99516g) % 128;
                        b3 = 1;
                    }
                    break;
                case 3625364:
                    if (!str.equals(m91204(new int[]{-448118933, 1529085395}, '4' - AndroidCharacter.getMirror('0')).intern())) {
                        b3 = -1;
                    } else {
                        b3 = 7;
                    }
                    break;
                case 97526364:
                    if (!str.equals(m91202(551835753 - TextUtils.indexOf("", "", 0, 0), (ViewConfiguration.getWindowTouchSlop() >> 8) - 1039354895, View.MeasureSpec.getMode(0) - 18, (short) (TextUtils.indexOf("", "", 0) + 1), (byte) (64 - (Process.myPid() >> 22))).intern())) {
                        b3 = -1;
                    } else {
                        f96807 = (f96806 + 101) % 128;
                        b3 = 3;
                    }
                    break;
                case 109413500:
                    if (!str.equals(m91202(551835766 - Drawable.resolveOpacity(0, 0), TextUtils.lastIndexOf("", '0', 0) - 1039354885, (-18) - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (short) (83 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))), (byte) (TextUtils.getOffsetAfter("", 0) - 63)).intern())) {
                        b3 = -1;
                    } else {
                        b3 = 8;
                    }
                    break;
                default:
                    b3 = -1;
                    break;
            }
            switch (b3) {
                case 0:
                    return Integer.TYPE;
                case 1:
                    return Long.TYPE;
                case 2:
                    return Double.TYPE;
                case 3:
                    return Float.TYPE;
                case 4:
                    return Boolean.TYPE;
                case 5:
                    return Character.TYPE;
                case 6:
                    Class cls = Byte.TYPE;
                    int i4 = f96807 + InterfaceC13347c3.d.b.f99516g;
                    f96806 = i4 % 128;
                    if (i4 % 2 != 0) {
                        return cls;
                    }
                    throw null;
                case 7:
                    return Void.TYPE;
                case 8:
                    return Short.TYPE;
                default:
                    return mo91187(str);
            }
        } catch (Throwable th) {
            if (z2) {
                String str2 = this.f96814;
                StringBuilder sb = new StringBuilder();
                sb.append(m91202(551835718 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (-1039354881) - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (-18) - TextUtils.indexOf("", ""), (short) (73 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), (byte) ((-73) - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)))).intern());
                sb.append(str);
                sb.append(m91202((ViewConfiguration.getScrollDefaultDelay() >> 16) + 551835683, (-1039354875) - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), TextUtils.lastIndexOf("", '0', 0, 0) - 17, (short) ((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) - 32), (byte) ((-44) - KeyEvent.keyCodeFromString(""))).intern());
                C13066cp.m92184(str2, sb.toString(), th);
            }
            f96807 = (f96806 + 59) % 128;
            return null;
        }
    }

    /* JADX INFO: renamed from: ｋ */
    private static String m91204(int[] iArr, int i3) {
        String str;
        synchronized (C13104e.f98024) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[iArr.length << 1];
                int[] iArr2 = (int[]) f96809.clone();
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

    /* JADX INFO: renamed from: ﾒ */
    static /* synthetic */ Class m91205(AbstractC13025bb abstractC13025bb, String str) {
        int i3 = f96807 + 91;
        f96806 = i3 % 128;
        Class clsM91203 = abstractC13025bb.m91203(str, i3 % 2 == 0);
        int i4 = f96807 + 93;
        f96806 = i4 % 128;
        if (i4 % 2 != 0) {
            return clsM91203;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ */
    static /* synthetic */ String m91206(AbstractC13025bb abstractC13025bb) {
        int i3 = (f96807 + 69) % 128;
        f96806 = i3;
        String str = abstractC13025bb.f96816;
        f96807 = (i3 + 91) % 128;
        return str;
    }

    /* JADX INFO: renamed from: ﱟ */
    public final boolean m91207() {
        int i3 = f96807;
        int i4 = i3 + 63;
        f96806 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 91 / 0;
            if (this.f96816 != null) {
                return true;
            }
        } else if (this.f96816 != null) {
            return true;
        }
        int i6 = i3 + 81;
        f96806 = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 93 / 0;
        }
        return false;
    }

    /* JADX INFO: renamed from: ﺙ */
    public boolean mo91185() {
        int i3 = (f96806 + 125) % 128;
        f96807 = i3;
        f96806 = (i3 + 63) % 128;
        return false;
    }

    /* JADX INFO: renamed from: ﻏ */
    public boolean mo91208() {
        int i3 = f96807;
        int i4 = i3 + 83;
        f96806 = i4 % 128;
        boolean z2 = i4 % 2 == 0;
        int i5 = i3 + InterfaceC13347c3.d.b.f99513d;
        f96806 = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 97 / 0;
        }
        return z2;
    }

    /* JADX INFO: renamed from: ﻐ */
    public final Class m91209(String str) {
        f96806 = (f96807 + 41) % 128;
        Class clsM91203 = m91203(str, true);
        int i3 = f96807 + 75;
        f96806 = i3 % 128;
        if (i3 % 2 != 0) {
            return clsM91203;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ */
    abstract Map<String, a> mo91186();

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13060cj
    /* JADX INFO: renamed from: ﻛ */
    public final Object mo91210(String str, List<Object> list, InterfaceC13058ch interfaceC13058ch) {
        f96806 = (f96807 + 119) % 128;
        a aVar = this.f96815.get(str);
        try {
            if (aVar != null) {
                return aVar.mo91217(list, interfaceC13058ch);
            }
            String str2 = this.f96814;
            StringBuilder sb = new StringBuilder();
            sb.append(m91202(551835720 - (ViewConfiguration.getJumpTapTimeout() >> 16), (-1039354940) - (ViewConfiguration.getTapTimeout() >> 16), (-19) - ImageFormat.getBitsPerPixel(0), (short) ((-103) - View.resolveSizeAndState(0, 0, 0)), (byte) (Process.getGidForName("") + 48)).intern());
            sb.append(str);
            sb.append(m91204(new int[]{657837520, 363897201, 1903174536, 396118733, 1283019567, 1322485466, 753155004, -180673070, 1225451972, 1036838753, 338995166, 1200362691}, TextUtils.lastIndexOf("", '0') + 24).intern());
            C13066cp.m92184(str2, sb.toString(), null);
            f96807 = (f96806 + 125) % 128;
            return null;
        } catch (Exception e3) {
            String str3 = this.f96814;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m91202(551835720 - Color.argb(0, 0, 0, 0), TextUtils.indexOf("", "", 0, 0) - 1039354940, (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) - 19, (short) ((-103) - Color.argb(0, 0, 0, 0)), (byte) (TextUtils.getOffsetAfter("", 0) + 47)).intern());
            sb2.append(str);
            sb2.append(m91204(new int[]{-1361423425, -642923138}, (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 1).intern());
            C13066cp.m92184(str3, sb2.toString(), e3);
        }
    }

    /* JADX INFO: renamed from: ﻛ */
    public final synchronized String m91211() {
        try {
            f96807 = (f96806 + 101) % 128;
            if (!TextUtils.isEmpty(this.f96817)) {
                f96807 = (f96806 + 53) % 128;
                if (this.f96817.equals(m91204(new int[]{192872903, 586743636, -1712551053, 118336478}, View.combineMeasuredStates(0, 0) + 7).intern())) {
                    this.f96817 = mo91188();
                    f96807 = (f96806 + 41) % 128;
                }
            } else {
                this.f96817 = mo91188();
                f96807 = (f96806 + 41) % 128;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f96817;
    }

    /* JADX INFO: renamed from: ﻛ */
    public final void m91212(String str) {
        int i3 = (f96807 + 57) % 128;
        f96806 = i3;
        this.f96816 = str;
        f96807 = (i3 + 83) % 128;
    }

    /* JADX INFO: renamed from: ｋ */
    public String mo91213() {
        String str = this.f96816;
        if (str != null) {
            f96807 = (f96806 + 65) % 128;
            return str;
        }
        String strM91211 = m91211();
        int i3 = f96807 + BuildConfig.API_LEVEL;
        f96806 = i3 % 128;
        if (i3 % 2 != 0) {
            return strM91211;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ */
    final void m91214(InterfaceC13183gy interfaceC13183gy, InterfaceC13058ch interfaceC13058ch, String str, Object... objArr) {
        try {
            ArrayList arrayList = new ArrayList(Arrays.asList(objArr));
            arrayList.add(0, interfaceC13183gy);
            interfaceC13058ch.mo92003(str, arrayList);
            int i3 = f96806 + 65;
            f96807 = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
        } catch (Throwable th) {
            String str2 = this.f96814;
            StringBuilder sb = new StringBuilder();
            sb.append(m91202(551835719 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), Color.alpha(0) - 1039354865, (-18) - (ViewConfiguration.getFadingEdgeLength() >> 16), (short) (TextUtils.lastIndexOf("", '0', 0) + 40), (byte) ((-27) - (ViewConfiguration.getDoubleTapTimeout() >> 16))).intern());
            sb.append(this);
            C13066cp.m92184(str2, sb.toString(), th);
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    abstract Class mo91187(String str);

    /* JADX INFO: renamed from: ﾇ */
    abstract String mo91188();

    /* JADX INFO: renamed from: ﾒ */
    public final Class m91215(String str) {
        try {
            if (Prode.m90742()) {
                Class clsMo91187 = mo91187(str);
                f96806 = (f96807 + 99) % 128;
                return clsMo91187;
            }
            int i3 = f96806 + 63;
            f96807 = i3 % 128;
            return i3 % 2 != 0 ? m91203(str, true) : m91203(str, false);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: ﾒ */
    public final void m91216() {
        Map<String, a> mapMo91186 = mo91186();
        this.f96815 = mapMo91186;
        mapMo91186.put(m91202(TextUtils.getCapsMode("", 0, 0) + 551835766, KeyEvent.normalizeMetaState(0) - 1039354965, (-18) - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (short) ((-30) - ExpandableListView.getPackedPositionChild(0L)), (byte) (116 - (ViewConfiguration.getScrollBarFadeDuration() >> 16))).intern(), new a() { // from class: com.ironsource.adqualitysdk.sdk.i.bb.5
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                AbstractC13025bb.this.m91212((String) AbstractC13025bb.m91201(list, String.class));
                return AbstractC13025bb.m91206(AbstractC13025bb.this);
            }
        });
        this.f96815.put(m91204(new int[]{-1149417546, 1847052587, -405491841, -9929838, -460269818, 1722417785, 803704995, -332808322, 1816397591, -664875651}, 19 - TextUtils.indexOf("", "", 0, 0)).intern(), new a() { // from class: com.ironsource.adqualitysdk.sdk.i.bb.4
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return Boolean.valueOf(AbstractC13025bb.this.m91207());
            }
        });
        this.f96815.put(m91202(551835753 - ((byte) KeyEvent.getModifierMetaStateMask()), (-1039354948) - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), ImageFormat.getBitsPerPixel(0) - 17, (short) ((-14) - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))), (byte) (TextUtils.getTrimmedLength("") + 10)).intern(), new a() { // from class: com.ironsource.adqualitysdk.sdk.i.bb.2
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb.a
            /* JADX INFO: renamed from: ﾇ */
            public final Object mo91217(List<Object> list, InterfaceC13058ch interfaceC13058ch) {
                return AbstractC13025bb.m91205(AbstractC13025bb.this, (String) list.get(0));
            }
        });
        int i3 = f96806 + 25;
        f96807 = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }
}
