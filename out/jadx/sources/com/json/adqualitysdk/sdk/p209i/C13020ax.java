package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.json.InterfaceC13347c3;
import io.appmetrica.analytics.BuildConfig;
import java.io.UnsupportedEncodingException;
import okhttp3.internal.http2.Settings;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ax */
/* JADX INFO: loaded from: classes.dex */
public final class C13020ax {

    /* JADX INFO: renamed from: ﬤ */
    private static int f96734 = 1;

    /* JADX INFO: renamed from: ﭖ */
    private static int f96735;

    /* JADX INFO: renamed from: ﱟ */
    private String f96742;

    /* JADX INFO: renamed from: ﺙ */
    private e f96743 = e.f96772;

    /* JADX INFO: renamed from: ﻏ */
    private a f96744 = a.f96760;

    /* JADX INFO: renamed from: ﻐ */
    private String f96745;

    /* JADX INFO: renamed from: ﻛ */
    private String f96746;

    /* JADX INFO: renamed from: ｋ */
    private String f96747;

    /* JADX INFO: renamed from: ﾇ */
    private String f96748;

    /* JADX INFO: renamed from: ﾒ */
    private String f96749;

    /* JADX INFO: renamed from: ﱡ */
    private static char[] f96741 = {61662, 44403, 19350, 59435, 34383, 9440, 49467, 24006, 1, 59013, 33492, 'S', 24018, 47917, 6278, 30445, 54349, 12766, 36778, 'A', 24002, 47901, 6279, 30457, 54354, 12685, 36862, 60745, 19077, 43064, 1641, '-', 23947, 47969, 6367, 30389, 54291, 12745, 36775, 60701, 19195, 43089, 1551, 25573, 49475, 7988, ' ', 24739, 15699, 56298, 30727, 5754, 46291, 20802, 61306, 36307, 10786, 51337, 26317, 801, 41350, 32690, 7193, 47765, 22688, 62808, 37809, 12303, 52845, 27819, 2334, 42867, 17859, 57978, 32845, 24317, 64265, 39318, 14285, 54323, 29313, 4326, 44381, 19370, 59393, 34306, 9375, 49458, 40795, 15770, 55826, 30827, 5850, 45857, 20885, 61385, 35886, 10954, 51377, 25933, 1016, 41453, 32350, 7414, 47390, 22399, 62899, 37387, 12410, '%', 24021, 47980, 6305, 30428, 54389, 12740, 36860, 60757, 19108, 43023, 1611, 25511, 49408, 7988, 31903, 55827, 14374, 38341, 62241, 20696, 44784, 3115, 27038, 51120, 9551, 33465, 57590, 15880, 39869, 63745, 22378, 46256, 4617, 28798, 52678, 11069, 34970, 59012, 17448, 41353, 65462, 23880, 47754, 6381, 30222, 54199, 12565, 36686, 60584, 18953, 43121, 1484, 25393, 49526, 'F', 24007, 47909, 6302, 30461, 54362, 12740, 36862, 60767, 19190, 43029, 1612, 25505, 49434, 8061, 31963, 55820, 14447, 38358, 62263, 20696, 44797, 3115, 27012, 51198, 9555, 33471, 57590, 15943, 39868};

    /* JADX INFO: renamed from: ﮐ */
    private static long f96740 = -608110176035185242L;

    /* JADX INFO: renamed from: ﭴ */
    private static boolean f96736 = true;

    /* JADX INFO: renamed from: ﮌ */
    private static boolean f96739 = true;

    /* JADX INFO: renamed from: ﮉ */
    private static int f96738 = 122;

    /* JADX INFO: renamed from: ﭸ */
    private static char[] f96737 = {190, 195, 205, 187, 188, 198, 191, 209, 223, 220, 208, 227, 241, 199, 237, 219, 225, 180, 154, 221, 233, 232, 238, 236, 167, 200, 224, 226, 222, 197, 240, 239, 234, 207, 229, 192, 230};

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ax$5, reason: invalid class name */
    /* JADX INFO: loaded from: classes5.dex */
    static /* synthetic */ class AnonymousClass5 {

        /* JADX INFO: renamed from: ﻐ */
        static final /* synthetic */ int[] f96750;

        /* JADX INFO: renamed from: ﾇ */
        static final /* synthetic */ int[] f96751;

        static {
            int[] iArr = new int[a.valuesCustom().length];
            f96751 = iArr;
            try {
                iArr[a.f96754.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f96751[a.f96762.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f96751[a.f96759.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f96751[a.f96763.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f96751[a.f96761.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[e.valuesCustom().length];
            f96750 = iArr2;
            try {
                iArr2[e.f96773.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f96750[e.f96771.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f96750[e.f96770.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f96750[e.f96767.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f96750[e.f96769.ordinal()] = 5;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ax$a */
    public enum a {
        f96760,
        f96762,
        f96759,
        f96763,
        f96761,
        f96754;


        /* JADX INFO: renamed from: ﭸ */
        private static int f96752 = 0;

        /* JADX INFO: renamed from: ﮌ */
        private static int f96753 = 1;

        /* JADX INFO: renamed from: ﱟ */
        private static char f96755;

        /* JADX INFO: renamed from: ﱡ */
        private static int f96756;

        /* JADX INFO: renamed from: ﺙ */
        private static long f96757;

        static {
            m91161();
            f96753 = (f96752 + 13) % 128;
        }

        public static a valueOf(String str) {
            int i3 = f96753 + InterfaceC13347c3.d.b.f99513d;
            f96752 = i3 % 128;
            if (i3 % 2 == 0) {
                return (a) Enum.valueOf(a.class, str);
            }
            Enum.valueOf(a.class, str);
            throw null;
        }

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static a[] valuesCustom() throws CloneNotSupportedException {
            int i3 = f96753 + 73;
            f96752 = i3 % 128;
            if (i3 % 2 != 0) {
                values().clone();
                throw null;
            }
            a[] aVarArr = (a[]) values().clone();
            int i4 = f96752 + 91;
            f96753 = i4 % 128;
            if (i4 % 2 != 0) {
                return aVarArr;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ﻐ */
        private static String m91160(String str, String str2, String str3, char c3, int i3) {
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
                            cArr6[i8] = (char) (((((long) (c5 ^ cArr2[i8])) ^ f96757) ^ ((long) f96756)) ^ ((long) f96755));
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

        /* JADX INFO: renamed from: ﻛ */
        static void m91161() {
            f96757 = -1252542493458281073L;
            f96756 = 0;
            f96755 = (char) 0;
        }
    }

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ax$e */
    /* JADX INFO: loaded from: classes5.dex */
    public enum e {
        f96772,
        f96773,
        f96771,
        f96770,
        f96769,
        f96767;


        /* JADX INFO: renamed from: ﮐ */
        private static int f96764 = 1;

        /* JADX INFO: renamed from: ﱟ */
        private static int f96765;

        /* JADX INFO: renamed from: ﱡ */
        private static char[] f96766;

        static {
            m91163();
            int i3 = f96765 + 95;
            f96764 = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 77 / 0;
            }
        }

        public static e valueOf(String str) {
            f96764 = (f96765 + 7) % 128;
            e eVar = (e) Enum.valueOf(e.class, str);
            f96764 = (f96765 + 107) % 128;
            return eVar;
        }

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static e[] valuesCustom() {
            f96765 = (f96764 + BuildConfig.API_LEVEL) % 128;
            e[] eVarArr = (e[]) values().clone();
            f96764 = (f96765 + 57) % 128;
            return eVarArr;
        }

        /* JADX INFO: renamed from: ﻐ */
        private static String m91162(String str, boolean z2, int[] iArr) throws UnsupportedEncodingException {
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
                    System.arraycopy(f96766, i3, cArr, 0, i4);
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

        /* JADX INFO: renamed from: ｋ */
        static void m91163() {
            f96766 = new char[]{'+', 'N', 'I', '#', 'E', 'L', 'K', 'E', 'H', 'K', 'J', 'O', 161, 161, 164, 164, 155, 156, 160, 167, 167, 161, 160, ']', 184, 'P', 163, 171, 167, 158, 164, 165, 161, ')', 'P', 'P', 'R', 'K'};
        }
    }

    C13020ax(String str) {
        this.f96747 = str;
    }

    /* JADX INFO: renamed from: ﱟ */
    private String m91147() {
        int i3 = f96735;
        int i4 = i3 + 119;
        f96734 = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
        if (this.f96745 == null || this.f96746 == null) {
            f96734 = (i3 + InterfaceC13347c3.d.b.f99513d) % 128;
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(m91149(null, null, 128 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), "\u0093\u0092\u009d\u0089\u0097\u0098\u0095¡¡ \u008f\u0093\u008f\u0096\u0095\u008c\u008f\u0098\u0089\u008b\u0093\u009e\u0081\u0083").intern());
        sb.append(this.f96745);
        sb.append(m91149(null, null, Color.blue(0) + 127, "\u0093\u0099\u0093").intern());
        sb.append(this.f96746);
        return sb.toString();
    }

    /* JADX INFO: renamed from: ﺙ */
    private String m91148() {
        int i3 = f96734 + 23;
        f96735 = i3 % 128;
        if (i3 % 2 == 0) {
            return this.f96743.name();
        }
        this.f96743.name();
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ */
    private static String m91149(String str, int[] iArr, int i3, String str2) throws UnsupportedEncodingException {
        Object bytes = str2;
        if (str2 != null) {
            bytes = str2.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13273o.f99039) {
            try {
                char[] cArr2 = f96737;
                int i4 = f96738;
                if (f96739) {
                    int length = bArr.length;
                    C13273o.f99038 = length;
                    char[] cArr3 = new char[length];
                    C13273o.f99037 = 0;
                    while (C13273o.f99037 < C13273o.f99038) {
                        int i5 = C13273o.f99037;
                        int i6 = C13273o.f99038 - 1;
                        int i7 = C13273o.f99037;
                        cArr3[i5] = (char) (cArr2[bArr[i6 - i7] + i3] - i4);
                        C13273o.f99037 = i7 + 1;
                    }
                    return new String(cArr3);
                }
                if (f96736) {
                    int length2 = cArr.length;
                    C13273o.f99038 = length2;
                    char[] cArr4 = new char[length2];
                    C13273o.f99037 = 0;
                    while (C13273o.f99037 < C13273o.f99038) {
                        int i8 = C13273o.f99037;
                        int i9 = C13273o.f99038 - 1;
                        int i10 = C13273o.f99037;
                        cArr4[i8] = (char) (cArr2[cArr[i9 - i10] - i3] - i4);
                        C13273o.f99037 = i10 + 1;
                    }
                    return new String(cArr4);
                }
                int length3 = iArr.length;
                C13273o.f99038 = length3;
                char[] cArr5 = new char[length3];
                C13273o.f99037 = 0;
                while (C13273o.f99037 < C13273o.f99038) {
                    int i11 = C13273o.f99037;
                    int i12 = C13273o.f99038 - 1;
                    int i13 = C13273o.f99037;
                    cArr5[i11] = (char) (cArr2[iArr[i12 - i13] - i3] - i4);
                    C13273o.f99037 = i13 + 1;
                }
                return new String(cArr5);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ﻐ */
    private void m91150() {
        f96734 = (f96735 + 23) % 128;
        if (this.f96747.equals(m91149(null, null, 127 - TextUtils.indexOf("", "", 0), "\u008d\u0089\u008c\u008b\u008a\u0089\u0088").intern())) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(m91151());
        sb2.append(m91154((char) (TextUtils.indexOf((CharSequence) "", '0') + 33503), 1 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), 10 - TextUtils.getCapsMode("", 0, 0)).intern());
        sb.append(sb2.toString());
        String strM91152 = m91152();
        if (strM91152 != null) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(strM91152);
            sb3.append(m91154((char) (33502 - (ViewConfiguration.getLongPressTimeout() >> 16)), TextUtils.indexOf("", "") + 1, 10 - Gravity.getAbsoluteGravity(0, 0)).intern());
            sb.append(sb3.toString());
        }
        String strM91147 = m91147();
        if (strM91147 != null) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append(strM91147);
            sb4.append(m91154((char) (33502 - (ViewConfiguration.getDoubleTapTimeout() >> 16)), View.resolveSizeAndState(0, 0, 0) + 1, TextUtils.lastIndexOf("", '0') + 11).intern());
            sb.append(sb4.toString());
        }
        StringBuilder sb5 = new StringBuilder();
        sb5.append(m91154((char) TextUtils.getTrimmedLength(""), 9 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), (ViewConfiguration.getScrollBarSize() >> 8) + 11).intern());
        sb5.append(m91148());
        sb5.append(m91154((char) (ImageFormat.getBitsPerPixel(0) + 33503), TextUtils.indexOf("", "", 0, 0) + 1, 10 - TextUtils.getOffsetBefore("", 0)).intern());
        sb.append(sb5.toString());
        e eVar = this.f96743;
        if (eVar != e.f96770) {
            f96735 = (f96734 + 93) % 128;
            if (eVar != e.f96769) {
                String strM91153 = m91153(this.f96744);
                if (strM91153 != null) {
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(m91149(null, null, 127 - (KeyEvent.getMaxKeyCode() >> 16), "\u0093\u0092\u0089\u0091\u0090\u008f\u008f\u0089\u008e").intern());
                    sb6.append(strM91153);
                    sb.append(sb6.toString());
                }
                C13270l.m93307(m91154((char) ((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) - 1), Process.getGidForName("") + 13, 19 - (ViewConfiguration.getScrollDefaultDelay() >> 16)).intern(), sb.toString());
                return;
            }
        }
        C13270l.m93297(m91154((char) ((-1) - ((byte) KeyEvent.getModifierMetaStateMask())), TextUtils.lastIndexOf("", '0', 0) + 13, 19 - Gravity.getAbsoluteGravity(0, 0)).intern(), sb.toString());
    }

    /* JADX INFO: renamed from: ﻛ */
    private String m91151() {
        StringBuilder sb = new StringBuilder();
        sb.append(m91154((char) (ViewConfiguration.getKeyRepeatDelay() >> 16), 16 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), 30 - MotionEvent.axisFromString("")).intern());
        sb.append(this.f96747);
        sb.append(m91149(null, null, 128 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), "\u0093\u0098\u0095\u0097\u0094\u0089\u0096\u0096\u0095\u0094\u0093").intern());
        String string = sb.toString();
        if (this.f96748 != null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(string);
            sb2.append(this.f96748);
            sb2.append(m91154((char) (((byte) KeyEvent.getModifierMetaStateMask()) + 1), -ExpandableListView.getPackedPositionChild(0L), 46 - (ViewConfiguration.getFadingEdgeLength() >> 16)).intern());
            string = sb2.toString();
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append(string);
        sb3.append(m91149(null, null, (ViewConfiguration.getKeyRepeatDelay() >> 16) + 127, "\u0099\u0099\u0099\u0099\u0099\u0099\u0099\u0099\u0099\u0099\u0099\u0099\u0099\u0099").intern());
        String string2 = sb3.toString();
        int i3 = f96734 + InterfaceC13347c3.d.b.f99516g;
        f96735 = i3 % 128;
        if (i3 % 2 == 0) {
            return string2;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ */
    private String m91152() {
        String strIntern;
        if (this.f96747 == null || (strIntern = this.f96749) == null) {
            return null;
        }
        int i3 = f96735 + 43;
        f96734 = i3 % 128;
        if (i3 % 2 != 0 ? strIntern.equals(m91154((char) (23944 - View.combineMeasuredStates(0, 0)), 3 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), 7 - ExpandableListView.getPackedPositionType(0L)).intern()) : strIntern.equals(m91154((char) (5577 >>> View.combineMeasuredStates(0, 0)), (ExpandableListView.getPackedPositionForGroup(0) > 1L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 1L ? 0 : -1)) + 2, 34 % ExpandableListView.getPackedPositionType(0L)).intern())) {
            if (this.f96743 != e.f96769) {
                strIntern = m91149(null, null, 127 - TextUtils.getTrimmedLength(""), "\u009d\u0089\u009c\u0094\u0097\u0089\u009b\u0093\u0097\u0095\u009a").intern();
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.f96747);
        sb.append(m91149(null, null, (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 127, "\u0093\u0092\u0096\u0095\u008c\u008f\u0098\u0089\u009f\u0093\u009e\u0081\u0083\u0093").intern());
        sb.append(strIntern);
        String string = sb.toString();
        f96735 = (f96734 + 1) % 128;
        return string;
    }

    /* JADX INFO: renamed from: ｋ */
    private String m91153(a aVar) {
        int i3 = f96735;
        int i4 = i3 + 121;
        f96734 = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
        if (aVar != null) {
            f96734 = (i3 + 121) % 128;
            int i5 = AnonymousClass5.f96751[aVar.ordinal()];
            if (i5 == 1) {
                return m91149(null, null, 127 - ExpandableListView.getPackedPositionType(0L), "\u009d\u0089\u0098\u0098 \u0094\u0094\u0095\u0093\u0098\u0095\u0098\u0098\u0089\u0093\u0096\u008d\u0095\u0096£\u0096¢").intern();
            }
            if (i5 == 2) {
                return String.format(m91154((char) (24710 - View.combineMeasuredStates(0, 0)), (Process.myPid() >> 22) + 62, 48 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))).intern(), this.f96747, this.f96749, this.f96742);
            }
            if (i5 == 3) {
                return String.format(m91154((char) View.MeasureSpec.getMode(0), 55 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), Process.getGidForName("") + InterfaceC13347c3.d.b.f99517h).intern(), this.f96747, this.f96749);
            }
            if (i5 == 4) {
                return m91154((char) View.combineMeasuredStates(0, 0), (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 29, 164 - View.MeasureSpec.getMode(0)).intern();
            }
            if (i5 == 5) {
                return m91149(null, null, 128 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), "\u0098\u0095\u0097\u0094\u0089\u0096\u0096\u0095\u0094\u0093\u0089\u0097\u0090\u0089\u0098\u0094\u0093\u0095\u0097\u0093\u009d\u0089¥\u008c\u0090¤").intern();
            }
        }
        int i6 = f96735 + 53;
        f96734 = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 84 / 0;
        }
        return null;
    }

    /* JADX INFO: renamed from: ﾒ */
    private static String m91154(char c3, int i3, int i4) {
        String str;
        synchronized (C13077d.f97765) {
            try {
                char[] cArr = new char[i3];
                C13077d.f97764 = 0;
                while (true) {
                    int i5 = C13077d.f97764;
                    if (i5 < i3) {
                        cArr[i5] = (char) ((((long) f96741[i4 + i5]) ^ (((long) i5) * f96740)) ^ ((long) c3));
                        C13077d.f97764 = i5 + 1;
                    } else {
                        str = new String(cArr);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: ﻐ */
    final void m91155(a aVar) {
        f96734 = (f96735 + 89) % 128;
        this.f96744 = aVar;
        m91156(e.f96767);
        int i3 = f96735 + 43;
        f96734 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ */
    final void m91156(e eVar) {
        int i3 = f96734 + 31;
        f96735 = i3 % 128;
        if (i3 % 2 != 0) {
            this.f96743 = eVar;
            e eVar2 = e.f96772;
            throw null;
        }
        this.f96743 = eVar;
        if (eVar != e.f96767) {
            this.f96744 = a.f96760;
            f96734 = (f96735 + 41) % 128;
        }
        int i4 = AnonymousClass5.f96750[eVar.ordinal()];
        if (i4 == 3 || i4 == 4 || i4 == 5) {
            m91150();
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    final String m91157() {
        f96735 = (f96734 + 5) % 128;
        String strM91153 = m91153(this.f96744);
        f96734 = (f96735 + 117) % 128;
        return strM91153;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x006a  */
    /* JADX INFO: renamed from: ﾇ */
    final void m91158(C13062cl c13062cl) {
        f96734 = (f96735 + 15) % 128;
        c13062cl.m92143();
        this.f96747 = c13062cl.m92141();
        this.f96748 = c13062cl.m92139();
        this.f96749 = c13062cl.m92137();
        if (m91154((char) ((ViewConfiguration.getTouchSlop() >> 8) + 61595), TextUtils.indexOf("", "", 0, 0) + 7, ViewConfiguration.getWindowTouchSlop() >> 8).intern().equals(this.f96749)) {
            this.f96749 = m91154((char) ((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 23943), View.MeasureSpec.getMode(0) + 3, 7 - (ViewConfiguration.getPressedStateDuration() >> 16)).intern();
        } else {
            f96735 = (f96734 + 71) % 128;
            if (m91149(null, null, AndroidCharacter.getMirror('0') + 'O', "\u0081\u0087\u0086\u0085\u0084\u0083\u0082\u0081").intern().equals(this.f96749)) {
                this.f96749 = m91154((char) ((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 23943), View.MeasureSpec.getMode(0) + 3, 7 - (ViewConfiguration.getPressedStateDuration() >> 16)).intern();
            }
        }
        this.f96745 = c13062cl.m92138();
        this.f96746 = c13062cl.m92136();
        this.f96742 = c13062cl.m92135();
    }

    /* JADX INFO: renamed from: ﾒ */
    final boolean m91159() {
        e eVar = this.f96743;
        if (eVar == e.f96773) {
            return true;
        }
        f96735 = (f96734 + 79) % 128;
        if (eVar == e.f96771 || eVar == e.f96772) {
            return true;
        }
        f96735 = (f96734 + 83) % 128;
        return false;
    }
}
