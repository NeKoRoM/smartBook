package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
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
import com.google.protobuf.DescriptorProtos;
import com.json.C13832nb;
import com.json.C13864o6;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import io.appmetrica.analytics.BuildConfig;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.do */
/* JADX INFO: loaded from: classes9.dex */
public final class C13092do {

    /* JADX INFO: renamed from: ﬤ */
    private static int f97927 = 1;

    /* JADX INFO: renamed from: טּ */
    private static int f97928;

    /* JADX INFO: renamed from: ﭖ */
    private static boolean f97929;

    /* JADX INFO: renamed from: ﭴ */
    private static int f97930;

    /* JADX INFO: renamed from: ﭸ */
    private static char[] f97931;

    /* JADX INFO: renamed from: ﮉ */
    private static boolean f97932;

    /* JADX INFO: renamed from: ﮌ */
    private static long f97933;

    /* JADX INFO: renamed from: ﮐ */
    private static final Pattern f97934;

    /* JADX INFO: renamed from: ﱟ */
    private static final Pattern f97935;

    /* JADX INFO: renamed from: ﱡ */
    private static char[] f97936;

    /* JADX INFO: renamed from: ﺙ */
    private static final List<String> f97937;

    /* JADX INFO: renamed from: ﻏ */
    private static final Pattern f97938;

    /* JADX INFO: renamed from: ﻐ */
    private static final Pattern f97939;

    /* JADX INFO: renamed from: ﻛ */
    private static final Pattern f97940;

    /* JADX INFO: renamed from: ｋ */
    private static final Pattern f97941;

    /* JADX INFO: renamed from: ﾇ */
    private static final Pattern f97942;

    /* JADX INFO: renamed from: ﾒ */
    private static final Pattern f97943;

    static {
        m92495();
        f97940 = Pattern.compile(m92493((char) (ViewConfiguration.getMaximumFlingVelocity() >> 16), 24 - TextUtils.lastIndexOf("", '0', 0, 0), TextUtils.lastIndexOf("", '0', 0) + 30).intern());
        f97943 = Pattern.compile(m92493((char) (TextUtils.indexOf((CharSequence) "", '0', 0) + 1), Color.blue(0) + 16, 54 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)).intern());
        f97942 = Pattern.compile(m92494(null, null, ExpandableListView.getPackedPositionChild(0L) + 128, "\u0094\u009d\u009c\u009b\u0094\u0093\u009a\u0099\u0094\u0098\u0098\u0097\u0096\u0095\u0094\u0093").intern());
        f97941 = Pattern.compile(m92493((char) ((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 27591), 14 - TextUtils.lastIndexOf("", '0'), 69 - MotionEvent.axisFromString("")).intern());
        f97939 = Pattern.compile(m92494(null, null, 127 - (ViewConfiguration.getPressedStateDuration() >> 16), "¡\u009b \u009f\u009e\u009a\u0093").intern());
        f97934 = Pattern.compile(m92493((char) ((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 60939), (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 33, TextUtils.getTrimmedLength("") + 85).intern());
        f97938 = Pattern.compile(m92493((char) (ExpandableListView.getPackedPositionType(0L) + 39392), 3 - TextUtils.getOffsetAfter("", 0), TextUtils.lastIndexOf("", '0', 0) + 119).intern());
        f97935 = Pattern.compile(m92494(null, null, 127 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), "\u0099\u0098\u0099\u0098\u0093").intern());
        f97937 = Arrays.asList(m92494(null, null, 127 - (ViewConfiguration.getScrollBarSize() >> 8), "¢\u0088").intern(), m92493((char) (1 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))), View.MeasureSpec.getMode(0) + 4, 169 - AndroidCharacter.getMirror('0')).intern(), m92493((char) Gravity.getAbsoluteGravity(0, 0), 4 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 125).intern(), m92493((char) (13116 - ExpandableListView.getPackedPositionGroup(0L)), Drawable.resolveOpacity(0, 0) + 6, View.getDefaultSize(0, 0) + TsExtractor.TS_STREAM_TYPE_AC3).intern(), m92494(null, null, 127 - View.resolveSize(0, 0), "\u0082\u008d\u0085\u008c\u0087").intern(), m92493((char) (36669 - Color.red(0)), 4 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 136).intern(), m92493((char) (TextUtils.indexOf("", "", 0, 0) + 32648), (ViewConfiguration.getEdgeSlop() >> 16) + 5, 138 - (Process.myPid() >> 22)).intern());
        int i3 = f97927 + 75;
        f97928 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 38 / 0;
        }
    }

    /* JADX INFO: renamed from: ﻐ */
    private static String m92493(char c3, int i3, int i4) {
        String str;
        synchronized (C13077d.f97765) {
            try {
                char[] cArr = new char[i3];
                C13077d.f97764 = 0;
                while (true) {
                    int i5 = C13077d.f97764;
                    if (i5 < i3) {
                        cArr[i5] = (char) ((((long) f97936[i4 + i5]) ^ (((long) i5) * f97933)) ^ ((long) c3));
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
    private static String m92494(String str, int[] iArr, int i3, String str2) throws UnsupportedEncodingException {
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
                char[] cArr2 = f97931;
                int i4 = f97930;
                if (f97929) {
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
                if (f97932) {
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

    /* JADX INFO: renamed from: ｋ */
    static void m92495() {
        f97936 = new char[]{C13832nb.f102278T, 55420, 62758, '-', 11639, 'L', 11583, 23244, 34923, 46362, 58093, 'f', 11579, 23256, 34941, 46349, 9160, 3795, 31016, 43974, 38640, 49477, 13191, 7927, 18764, 48043, 58883, 53592, 1008, '^', 11521, 23253, 34851, 46354, 57987, 4145, 15660, 27380, 39029, 50649, 62085, 8281, 19903, 31382, 43015, 54669, 672, 12388, 23939, 35633, 47174, 58851, 4939, 16474, '^', 11640, 23196, 34865, 46418, 58014, 4160, 15700, 27308, 39025, 50650, 62204, 8293, 19899, 31430, 43108, 27545, 18118, 12611, 58340, 56982, 35160, 31728, 22253, 313, 62390, 44659, 39220, 19398, 9736, 4352, 61013, 49930, 46302, 26152, 23321, 3208, 65082, 54055, 34047, 30334, 11218, 7310, 52818, 41908, 38045, 17932, 15238, 60587, 56943, 45960, 25914, 22093, 3048, 64819, 44582, 33771, 30067, 9819, 7088, 52565, 48870, 37790, 17720, 39358, 46236, 50034, 'e', 11574, 23239, 34923, 'n', 11567, 23256, 34914, 13134, 7683, 27132, 47943, 34342, 53648, 36681, 41493, 54768, 32747, 21171, 9544, 63461, 51848};
        f97933 = -6218969929924399782L;
        f97932 = true;
        f97929 = true;
        f97930 = 227;
        f97931 = new char[]{296, 341, 338, 259, 339, 324, 342, 332, 337, 330, 343, 344, 328, 312, 326, 349, 327, 331, 321, 266, 267, 290, 285, 319, 351, 318, 320, 268, 269, 275, 272, 284, 270, 329};
    }

    /* JADX INFO: renamed from: ﾇ */
    private static String m92496(String str) {
        f97927 = (f97928 + 31) % 128;
        String strSubstring = str.substring(1, str.length() - 1);
        int i3 = f97928 + 77;
        f97927 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 32 / 0;
        }
        return strSubstring;
    }

    /* JADX INFO: renamed from: ﾒ */
    private static String m92497(Pattern pattern, String str) {
        f97927 = (f97928 + 21) % 128;
        Matcher matcher = pattern.matcher(str);
        if (!(!matcher.find())) {
            return str.substring(matcher.start(), matcher.end());
        }
        int i3 = f97928 + 77;
        f97927 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 89 / 0;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0324 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:102:0x0355 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x0380 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x0121  */
    /* JADX WARN: Code duplicated, block: B:89:0x0351  */
    /* JADX INFO: renamed from: ﾒ */
    public static List<C13097dt> m92498(String str, String str2, String str3) {
        boolean z2;
        int length;
        int length2;
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        int i4 = 0;
        while (i3 < str3.length()) {
            int i5 = i3 + 1;
            if (i5 < str3.length()) {
                f97928 = (f97927 + 91) % 128;
                z2 = true;
            } else {
                f97928 = (f97927 + BuildConfig.API_LEVEL) % 128;
                z2 = false;
            }
            char cCharAt = z2 ? str3.charAt(i5) : (char) 0;
            char cCharAt2 = str3.charAt(i3);
            if (cCharAt2 != '\n') {
                if (cCharAt2 != '%' && cCharAt2 != '[' && cCharAt2 != ']' && cCharAt2 != '{' && cCharAt2 != '}') {
                    if (cCharAt2 != '!') {
                        if (cCharAt2 != '\"') {
                            switch (cCharAt2) {
                                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                                    String strM92496 = m92496(m92497(f97942, str3.substring(i3)));
                                    if (strM92496.length() == 1) {
                                        arrayList.add(new C13097dt(C13097dt.b.f97981, String.valueOf((int) strM92496.charAt(0)), i4));
                                    } else {
                                        arrayList.add(new C13097dt(C13097dt.b.f97983, strM92496, i4));
                                    }
                                    length = strM92496.length();
                                    length2 = length + 2;
                                    i3 += length2;
                                    break;
                                case '(':
                                case ')':
                                case '*':
                                case ',':
                                case '.':
                                case '/':
                                    break;
                                case '+':
                                    if (cCharAt == '+') {
                                        arrayList.add(new C13097dt(C13097dt.b.f97980, m92493((char) ((ViewConfiguration.getPressedStateDuration() >> 16) + 55383), TextUtils.indexOf("", "", 0, 0) + 2, 1 - (KeyEvent.getMaxKeyCode() >> 16)).intern(), i4));
                                    } else if (cCharAt == '-') {
                                        arrayList.add(new C13097dt(C13097dt.b.f97980, m92493((char) TextUtils.getOffsetBefore("", 0), (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 2, (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 4).intern(), i4));
                                    }
                                    i3 += 2;
                                    break;
                                case '-':
                                    if (cCharAt == '-') {
                                        arrayList.add(new C13097dt(C13097dt.b.f97980, m92493((char) TextUtils.getOffsetBefore("", 0), (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 2, (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 4).intern(), i4));
                                        i3 += 2;
                                    }
                                    break;
                                default:
                                    switch (cCharAt2) {
                                        case ':':
                                        case ';':
                                            break;
                                        case C13864o6.f102389f /* 60 */:
                                        case '=':
                                        case IronSourceConstants.RETRY_LIMIT /* 62 */:
                                            break;
                                        default:
                                            if (!Character.isWhitespace(str3.charAt(i3))) {
                                                C13097dt.b bVar = C13097dt.b.f97977;
                                                String strM92497 = m92497(f97934, str3.substring(i3));
                                                if (TextUtils.isEmpty(strM92497)) {
                                                    bVar = C13097dt.b.f97979;
                                                    strM92497 = m92497(f97940, str3.substring(i3));
                                                    if (!TextUtils.isEmpty(strM92497)) {
                                                        int i6 = f97928 + 41;
                                                        f97927 = i6 % 128;
                                                        if (i6 % 2 != 0 ? strM92497.equals(m92494(null, null, 127 - (ViewConfiguration.getLongPressTimeout() >> 16), "\u008d\u008c\u0082\u008b").intern()) : strM92497.equals(m92494(null, null, 75 << (ViewConfiguration.getLongPressTimeout() / InterfaceC13347c3.d.b.f99513d), "\u008d\u008c\u0082\u008b").intern())) {
                                                            bVar = C13097dt.b.f97976;
                                                        } else {
                                                            f97927 = (f97928 + 41) % 128;
                                                            if (strM92497.equals(m92493((char) (Process.getGidForName("") + 1), 5 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), 11 - (ViewConfiguration.getWindowTouchSlop() >> 8)).intern())) {
                                                                bVar = C13097dt.b.f97976;
                                                            } else if (!(!f97937.contains(strM92497))) {
                                                                int i7 = f97927 + 9;
                                                                f97928 = i7 % 128;
                                                                if (i7 % 2 != 0) {
                                                                    C13097dt.b bVar2 = C13097dt.b.f97982;
                                                                    throw null;
                                                                }
                                                                bVar = C13097dt.b.f97982;
                                                            }
                                                        }
                                                    }
                                                }
                                                if (TextUtils.isEmpty(strM92497)) {
                                                    f97928 = (f97927 + BuildConfig.API_LEVEL) % 128;
                                                    bVar = C13097dt.b.f97978;
                                                    strM92497 = m92497(f97941, str3.substring(i3));
                                                }
                                                if (TextUtils.isEmpty(strM92497)) {
                                                    f97928 = (f97927 + 63) % 128;
                                                    bVar = C13097dt.b.f97981;
                                                    strM92497 = m92497(f97939, str3.substring(i3));
                                                }
                                                if (TextUtils.isEmpty(strM92497)) {
                                                    bVar = C13097dt.b.f97980;
                                                    strM92497 = m92497(f97935, str3.substring(i3));
                                                }
                                                if (TextUtils.isEmpty(strM92497)) {
                                                    bVar = C13097dt.b.f97980;
                                                    strM92497 = m92497(f97938, str3.substring(i3));
                                                }
                                                if (!TextUtils.isEmpty(strM92497)) {
                                                    arrayList.add(new C13097dt(bVar, strM92497, i4));
                                                    length2 = strM92497.length();
                                                    i3 += length2;
                                                } else {
                                                    StringBuilder sb = new StringBuilder();
                                                    sb.append(m92493((char) Color.green(0), 6 - (ViewConfiguration.getPressedStateDuration() >> 16), 6 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))).intern());
                                                    sb.append(str);
                                                    String string = sb.toString();
                                                    StringBuilder sb2 = new StringBuilder();
                                                    sb2.append(m92494(null, null, TextUtils.getOffsetBefore("", 0) + 127, "\u0084\u0082\u0086\u0092\u008f\u0084\u0091\u008d\u0090\u0088\u0089\u008a\u0083\u008f\u008d\u0082\u0089\u008e").intern());
                                                    sb2.append(str3.charAt(i3));
                                                    sb2.append(m92493((char) (TextUtils.indexOf("", "", 0, 0) + 9192), TextUtils.getTrimmedLength("") + 13, View.MeasureSpec.getMode(0) + 16).intern());
                                                    sb2.append(i3);
                                                    sb2.append(m92494(null, null, MotionEvent.axisFromString("") + 128, "\u0084\u0089\u0088\u0084").intern());
                                                    sb2.append(str2);
                                                    C13066cp.m92184(string, sb2.toString(), null);
                                                }
                                            } else {
                                                f97927 = (f97928 + 25) % 128;
                                            }
                                            break;
                                    }
                                    break;
                            }
                        } else {
                            String strM92498 = m92497(f97943, str3.substring(i3));
                            if (strM92498 == null) {
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append(m92493((char) (ViewConfiguration.getPressedStateDuration() >> 16), TextUtils.indexOf("", "") + 6, 5 - (KeyEvent.getMaxKeyCode() >> 16)).intern());
                                sb3.append(str);
                                String string2 = sb3.toString();
                                StringBuilder sb4 = new StringBuilder();
                                sb4.append(m92494(null, null, TextUtils.lastIndexOf("", '0', 0, 0) + 128, "\u0084\u0089\u0083\u0088\u008b\u0088\u0087\u0083\u0085\u0084\u008b\u0086\u0084\u008a\u0089\u0088\u0082\u008b\u0087\u0084\u008a\u0089\u0088\u0087\u0082\u0086\u0085\u0084\u0082\u0083\u0082\u0082\u0081").intern());
                                sb4.append(i3);
                                sb4.append(m92494(null, null, 127 - TextUtils.indexOf("", "", 0, 0), "\u0084\u0089\u0088\u0084").intern());
                                sb4.append(str2);
                                C13066cp.m92184(string2, sb4.toString(), null);
                            } else {
                                String strM92499 = m92496(strM92498);
                                arrayList.add(new C13097dt(C13097dt.b.f97983, strM92499, i4));
                                length = strM92499.length();
                                length2 = length + 2;
                                i3 += length2;
                            }
                        }
                    }
                    if (cCharAt == '=') {
                        C13097dt.b bVar3 = C13097dt.b.f97980;
                        StringBuilder sb5 = new StringBuilder();
                        sb5.append(str3.charAt(i3));
                        sb5.append(m92493((char) (TextUtils.lastIndexOf("", '0', 0, 0) + 1), KeyEvent.normalizeMetaState(0) + 1, (-1) - ImageFormat.getBitsPerPixel(0)).intern());
                        arrayList.add(new C13097dt(bVar3, sb5.toString(), i4));
                    } else if (cCharAt == '+') {
                        arrayList.add(new C13097dt(C13097dt.b.f97980, m92493((char) ((ViewConfiguration.getPressedStateDuration() >> 16) + 55383), TextUtils.indexOf("", "", 0, 0) + 2, 1 - (KeyEvent.getMaxKeyCode() >> 16)).intern(), i4));
                    } else if (cCharAt == '-') {
                        arrayList.add(new C13097dt(C13097dt.b.f97980, m92493((char) TextUtils.getOffsetBefore("", 0), (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 2, (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 4).intern(), i4));
                    }
                    i3 += 2;
                }
                C13097dt.b bVar4 = C13097dt.b.f97980;
                StringBuilder sb6 = new StringBuilder();
                sb6.append(str3.charAt(i3));
                arrayList.add(new C13097dt(bVar4, sb6.toString(), i4));
            } else {
                i4++;
            }
            i3 = i5;
        }
        return arrayList;
    }
}
