package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.graphics.PointF;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import java.io.UnsupportedEncodingException;
import okhttp3.internal.http2.Settings;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.iz */
/* JADX INFO: loaded from: classes14.dex */
public class C13238iz {

    /* JADX INFO: renamed from: ﮐ */
    private static int f98764 = 0;

    /* JADX INFO: renamed from: ﱟ */
    private static int f98765 = 1;

    /* JADX INFO: renamed from: ﱡ */
    private static char f98766 = 0;

    /* JADX INFO: renamed from: ﺙ */
    private static long f98767 = 941489400638279886L;

    /* JADX INFO: renamed from: ﻏ */
    private static int f98768;

    /* JADX INFO: renamed from: ﻐ */
    private String f98769;

    /* JADX INFO: renamed from: ﻛ */
    private String f98770;

    /* JADX INFO: renamed from: ｋ */
    private String f98771;

    /* JADX INFO: renamed from: ﾇ */
    private boolean f98772;

    /* JADX INFO: renamed from: ﾒ */
    private String f98773;

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.iz$b */
    /* JADX INFO: loaded from: classes11.dex */
    public static class b extends C13238iz {

        /* JADX INFO: renamed from: ﻐ */
        private static boolean f98774 = true;

        /* JADX INFO: renamed from: ﻛ */
        private static char[] f98775 = {227, 239, 238, 234, 243, 174, 229};

        /* JADX INFO: renamed from: ﾇ */
        private static boolean f98776 = true;

        /* JADX INFO: renamed from: ﾒ */
        private static int f98777 = 128;

        public b(String str, String str2) {
            super(str, m93007(null, null, 126 - TextUtils.indexOf((CharSequence) "", '0', 0), "\u0083\u0083\u0082\u0081").intern(), str2, m93007(null, null, (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 127, "\u0081\u0083\u0087\u0086\u0083\u0082\u0085\u0084").intern(), (byte) 0);
        }

        /* JADX INFO: renamed from: ｋ */
        private static String m93007(String str, int[] iArr, int i3, String str2) throws UnsupportedEncodingException {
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
                    char[] cArr2 = f98775;
                    int i4 = f98777;
                    if (f98774) {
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
                    if (f98776) {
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
    }

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.iz$c */
    /* JADX INFO: loaded from: classes13.dex */
    public static class c extends C13238iz {

        /* JADX INFO: renamed from: ﻛ */
        private static long f98778 = 2387228237610253559L;

        public c(String str, String str2) {
            super(str, m93008("粔㏣\ue26f鋠", 20346 - TextUtils.lastIndexOf("", '0')).intern(), str2, m93008("粝ꄯ쟎\ue598ੵ⣅些猹", 56747 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))).intern(), (byte) 0);
        }

        /* JADX INFO: renamed from: ﾒ */
        private static String m93008(String str, int i3) {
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
                            cArr2[i4] = (char) (((long) (cArr[i4] ^ (C13131f.f98116 * i4))) ^ f98778);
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
    }

    private C13238iz(String str, String str2, String str3, String str4) {
        this.f98773 = str;
        this.f98769 = str2;
        this.f98771 = str3;
        this.f98770 = str4;
        this.f98772 = true;
    }

    /* synthetic */ C13238iz(String str, String str2, String str3, String str4, byte b3) {
        this(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: ﻏ */
    private static String m93000() {
        int i3 = f98765 + 21;
        f98768 = i3 % 128;
        if (i3 % 2 == 0) {
            return AbstractC13011ao.m90959().mo90969();
        }
        AbstractC13011ao.m90959().mo90969();
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ */
    private static String m93001(String str, String str2, String str3, char c3, int i3) {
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
                        cArr6[i8] = (char) (((((long) (c5 ^ cArr2[i8])) ^ f98767) ^ ((long) f98764)) ^ ((long) f98766));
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

    /* JADX INFO: renamed from: ﻐ */
    public final String m93002() {
        int i3 = f98768;
        int i4 = i3 + 35;
        f98765 = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
        String str = this.f98773;
        f98765 = (i3 + 29) % 128;
        return str;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0059  */
    /* JADX INFO: renamed from: ﻛ */
    public final String m93003() {
        f98768 = (f98765 + 65) % 128;
        String strIntern = m93001("\u10ceⓗ힟ഐ", "꫱漁镡鎮Ꞥ潎碖쫺ᙯ", "苼ሶ쵼ੂ", (char) (Color.rgb(0, 0, 0) + 16777216), (ViewConfiguration.getPressedStateDuration() >> 16) + 2081568386).intern();
        String strM93000 = m93000();
        if (this.f98772) {
            int i3 = f98765 + 125;
            f98768 = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 27 / 0;
                if (!TextUtils.isEmpty(strM93000)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(strIntern);
                    sb.append(m93001("\u10ceⓗ힟ഐ", "뇐\u0a78ꪧ迖", "③놂ꃡ\udb8f", (char) (36768 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)), TextUtils.getOffsetAfter("", 0)).intern());
                    sb.append(strM93000);
                    sb.append(m93001("\u10ceⓗ힟ഐ", "꓄", "悹鱔葄༨", (char) (10372 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))), (ViewConfiguration.getScrollBarSize() >> 8) + 1151095904).intern());
                    strIntern = sb.toString();
                }
            } else if (!TextUtils.isEmpty(strM93000)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(strIntern);
                sb2.append(m93001("\u10ceⓗ힟ഐ", "뇐\u0a78ꪧ迖", "③놂ꃡ\udb8f", (char) (36768 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)), TextUtils.getOffsetAfter("", 0)).intern());
                sb2.append(strM93000);
                sb2.append(m93001("\u10ceⓗ힟ഐ", "꓄", "悹鱔葄༨", (char) (10372 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))), (ViewConfiguration.getScrollBarSize() >> 8) + 1151095904).intern());
                strIntern = sb2.toString();
            }
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append(strIntern);
        sb3.append(this.f98773);
        sb3.append(m93001("\u10ceⓗ힟ഐ", "꓄", "悹鱔葄༨", (char) (10372 - (ViewConfiguration.getJumpTapTimeout() >> 16)), 1151095904 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))).intern());
        sb3.append(this.f98769);
        sb3.append(m93001("\u10ceⓗ힟ഐ", "쏷勁윔\ue698鬗", "ꤗ軓죡샷", (char) (KeyEvent.normalizeMetaState(0) + 63432), ExpandableListView.getPackedPositionChild(0L) - 510733398).intern());
        sb3.append(this.f98771);
        sb3.append(m93001("\u10ceⓗ힟ഐ", "飭", "韪䶍ⵅ핸", (char) ((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 30765), 1162710423 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))).intern());
        sb3.append(this.f98770);
        return sb3.toString();
    }

    /* JADX INFO: renamed from: ｋ */
    public final String m93004() {
        int i3 = f98768 + 43;
        f98765 = i3 % 128;
        if (i3 % 2 != 0) {
            return this.f98771;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ */
    public final String m93005() {
        f98768 = (f98765 + 83) % 128;
        String strReplace = m93003().replace(m93001("\u10ceⓗ힟ഐ", "꓄", "悹鱔葄༨", (char) (10373 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))), View.MeasureSpec.getMode(0) + 1151095904).intern(), m93001("\u10ceⓗ힟ഐ", "飭", "韪䶍ⵅ핸", (char) (30764 - TextUtils.lastIndexOf("", '0')), TextUtils.getTrimmedLength("") + 1162710423).intern());
        int i3 = f98765 + 7;
        f98768 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 77 / 0;
        }
        return strReplace;
    }

    /* JADX INFO: renamed from: ﾒ */
    public final void m93006() {
        int i3 = f98765;
        this.f98772 = false;
        int i4 = i3 + 83;
        f98768 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 46 / 0;
        }
    }
}
