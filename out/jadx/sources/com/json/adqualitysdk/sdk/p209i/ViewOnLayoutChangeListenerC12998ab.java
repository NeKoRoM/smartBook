package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ExpandableListView;
import io.appmetrica.analytics.BuildConfig;
import java.util.Arrays;
import java.util.List;
import java.util.WeakHashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnLayoutChangeListenerC12998ab extends AbstractC13283y<View> implements View.OnLayoutChangeListener, InterfaceC13246jg {

    /* JADX INFO: renamed from: ﺙ */
    private static int f96255 = 1;

    /* JADX INFO: renamed from: ｋ */
    private static int[] f96256 = {-215326079, -1976733113, 2017579623, 1873253967, 503324275, -1041779390, 767592704, -1232476207, -273531672, 1237316139, -1496689953, 1826014459, -1529096542, 476366169, -1264851751, 63967044, -144413137, 605072113};

    /* JADX INFO: renamed from: ﾇ */
    private static int f96257;

    /* JADX INFO: renamed from: ﻐ */
    private WeakHashMap<View, Boolean> f96258;

    /* JADX INFO: renamed from: ﻛ */
    private Class f96259;

    /* JADX INFO: renamed from: ﾒ */
    private d f96260;

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ab$d */
    /* JADX INFO: loaded from: classes6.dex */
    public class d extends AbstractC13283y.a {

        /* JADX INFO: renamed from: ﱟ */
        private static int f96262 = 1;

        /* JADX INFO: renamed from: ﻏ */
        private static int f96264 = 0;

        /* JADX INFO: renamed from: ｋ */
        private static int f96265 = 22;

        /* JADX INFO: renamed from: ﻐ */
        private String f96266;

        /* JADX INFO: renamed from: ﻛ */
        private String f96267;

        /* JADX INFO: renamed from: ﾒ */
        private String f96268;

        /* JADX INFO: renamed from: ﱡ */
        private static char[] f96263 = {25528, 31767, 23755, 15529, 7501, 64978, 56719, 48749, 40509, 32432, 24399, 16179, 8171, 65289, 57512, 49259, 40972, 33239, 24957, 16655, 8896, 668, 57918, 50121, 41883, 33628, 25839, 17584, 9297, 28940, 28325, 20050, 11801, 4079, 61304, 53036, 44243, 35973, 27682, 'u', 8131, 16133, 24391, 32421, 40466, 48739, 56760, 65010, 7519, 15501, 23797, 31747, 39836, 48073, 56117, 64366, 6852, 38909, 34891, 43149, 51421, 59696, 2444, 10714, 19001, 27202, 35531, 'u', 8131, 16133, 24410, 32417, 40454, 48705, 56739, 64995, 7490, 15497, 23776, 31796, 34388, 39392, 47405, 55650, 63635, 6173, 14450, 23454, 31689};

        /* JADX INFO: renamed from: ﮐ */
        private static long f96261 = -4052958863730466896L;

        public d(ViewOnLayoutChangeListenerC12998ab viewOnLayoutChangeListenerC12998ab) {
        }

        public d(ViewOnLayoutChangeListenerC12998ab viewOnLayoutChangeListenerC12998ab, JSONObject jSONObject) {
            m90759(jSONObject.optString(m90763(true, ExpandableListView.getPackedPositionType(0L) + 123, 4 - (ViewConfiguration.getFadingEdgeLength() >> 16), 22 - (ViewConfiguration.getWindowTouchSlop() >> 8), "\ufff1�\u0000\u0012\u0013\u0004\u0001\u0000\r￫\u0000\b￼￩\u000e\u000e￼\u0007\uffde\u0012\u0000\u0004").intern()));
            m90764(jSONObject.optString(m90765((char) (25550 - View.MeasureSpec.makeMeasureSpec(0, 0)), Process.myPid() >> 22, (ViewConfiguration.getScrollDefaultDelay() >> 16) + 13).intern()));
            m90761(jSONObject.optString(m90765((char) (65401 - TextUtils.getOffsetBefore("", 0)), 14 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), 16 - View.resolveSize(0, 0)).intern()));
            m93479(jSONObject.optString(m90765((char) (Gravity.getAbsoluteGravity(0, 0) + 29030), ImageFormat.getBitsPerPixel(0) + 30, KeyEvent.normalizeMetaState(0) + 10).intern()));
            m93476(false);
            m93473(!TextUtils.isEmpty(jSONObject.optString(m90765((char) (29029 - TextUtils.lastIndexOf("", '0', 0, 0)), 29 - View.resolveSize(0, 0), 9 - TextUtils.indexOf((CharSequence) "", '0', 0, 0)).intern())) || jSONObject.optBoolean(m90763(false, 124 - TextUtils.indexOf("", ""), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 8, 16 - Gravity.getAbsoluteGravity(0, 0), "\uffff\u0011\uffdd\u0006\u0003\uffff\b\u000e\u000f\r\uffff\ufff1\uffff￼\ufff0\u0003").intern()) || jSONObject.optBoolean(m90765((char) ((-1) - ((byte) KeyEvent.getModifierMetaStateMask())), 39 - KeyEvent.normalizeMetaState(0), 18 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))).intern()));
            m93480(jSONObject.optBoolean(m90763(false, 124 - (Process.myPid() >> 22), 8 - TextUtils.indexOf("", ""), Color.green(0) + 16, "\uffff\u0011\uffdd\u0006\u0003\uffff\b\u000e\u000f\r\uffff\ufff1\uffff￼\ufff0\u0003").intern()));
            m93472(jSONObject.optBoolean(m90765((char) ((ViewConfiguration.getLongPressTimeout() >> 16) + 38792), 57 - View.getDefaultSize(0, 0), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 10).intern()));
            m93474(TextUtils.isEmpty(jSONObject.optString(m90763(true, 127 - TextUtils.indexOf((CharSequence) "", '0'), 6 - ExpandableListView.getPackedPositionGroup(0L), ((byte) KeyEvent.getModifierMetaStateMask()) + 10, "\ufffb\b￦\u0002\b\u000b\u000e\uffff￼").intern())) ? null : Arrays.asList(jSONObject.optString(m90763(true, (ViewConfiguration.getScrollDefaultDelay() >> 16) + 128, View.getDefaultSize(0, 0) + 6, (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 9, "\ufffb\b￦\u0002\b\u000b\u000e\uffff￼").intern()).split(m90763(true, 66 - TextUtils.getOffsetAfter("", 0), -TextUtils.lastIndexOf("", '0', 0), TextUtils.getOffsetAfter("", 0) + 1, "\u0000").intern())));
            m93475(jSONObject.optBoolean(m90765((char) ((Process.getThreadPriority(0) + 20) >> 6), (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 67, (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 13).intern(), true));
            m93478(false);
            m93470(jSONObject.optBoolean(m90763(true, 129 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), ((byte) KeyEvent.getModifierMetaStateMask()) + 8, TextUtils.indexOf("", "", 0, 0) + 17, "\u0002\u0006\uffff\n\u0002\u000b\u0003\t\ufffb\ufff9\u0004\ufff7\n\t\u0004\uffdf\ufffb").intern()));
            m93471(jSONObject.optBoolean(m90765((char) (34365 - (ViewConfiguration.getFadingEdgeLength() >> 16)), 81 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), KeyEvent.getDeadChar(0, 0) + 9).intern()));
            m93477(C13263jx.m93205(jSONObject.optJSONArray(m90763(true, 127 - Gravity.getAbsoluteGravity(0, 0), 11 - Process.getGidForName(""), ((Process.getThreadPriority(0) + 20) >> 6) + 13, "\t\u0006\u0005\ufffe￠\u0006￫\n\u000e￼\u0000\r￼").intern())));
        }

        /* JADX INFO: renamed from: ﻐ */
        private d m90759(String str) {
            int i3 = (f96262 + 107) % 128;
            f96264 = i3;
            this.f96268 = str;
            f96262 = (i3 + 95) % 128;
            return this;
        }

        /* JADX INFO: renamed from: ﻐ */
        static /* synthetic */ String m90760(d dVar) {
            int i3 = f96264;
            f96262 = (i3 + 39) % 128;
            String str = dVar.f96267;
            int i4 = i3 + 31;
            f96262 = i4 % 128;
            if (i4 % 2 != 0) {
                return str;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ﻛ */
        private d m90761(String str) {
            int i3 = f96264;
            this.f96266 = str;
            f96262 = (i3 + 119) % 128;
            return this;
        }

        /* JADX INFO: renamed from: ｋ */
        static /* synthetic */ String m90762(d dVar) {
            int i3 = (f96262 + 29) % 128;
            f96264 = i3;
            String str = dVar.f96268;
            int i4 = i3 + 53;
            f96262 = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 48 / 0;
            }
            return str;
        }

        /* JADX INFO: renamed from: ｋ */
        private static String m90763(boolean z2, int i3, int i4, int i5, String str) {
            String str2;
            Object charArray = str;
            if (str != null) {
                charArray = str.toCharArray();
            }
            char[] cArr = (char[]) charArray;
            synchronized (C12995a.f96254) {
                try {
                    char[] cArr2 = new char[i5];
                    C12995a.f96253 = 0;
                    while (true) {
                        int i6 = C12995a.f96253;
                        if (i6 >= i5) {
                            break;
                        }
                        C12995a.f96251 = cArr[i6];
                        cArr2[C12995a.f96253] = (char) (C12995a.f96251 + i3);
                        int i7 = C12995a.f96253;
                        cArr2[i7] = (char) (cArr2[i7] - f96265);
                        C12995a.f96253 = i7 + 1;
                    }
                    if (i4 > 0) {
                        C12995a.f96252 = i4;
                        char[] cArr3 = new char[i5];
                        System.arraycopy(cArr2, 0, cArr3, 0, i5);
                        int i8 = C12995a.f96252;
                        System.arraycopy(cArr3, 0, cArr2, i5 - i8, i8);
                        int i9 = C12995a.f96252;
                        System.arraycopy(cArr3, i9, cArr2, 0, i5 - i9);
                    }
                    if (z2) {
                        char[] cArr4 = new char[i5];
                        C12995a.f96253 = 0;
                        while (true) {
                            int i10 = C12995a.f96253;
                            if (i10 >= i5) {
                                break;
                            }
                            cArr4[i10] = cArr2[(i5 - i10) - 1];
                            C12995a.f96253 = i10 + 1;
                        }
                        cArr2 = cArr4;
                    }
                    str2 = new String(cArr2);
                } catch (Throwable th) {
                    throw th;
                }
            }
            return str2;
        }

        /* JADX INFO: renamed from: ﾇ */
        private d m90764(String str) {
            int i3 = (f96262 + 11) % 128;
            f96264 = i3;
            this.f96267 = str;
            int i4 = i3 + 57;
            f96262 = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 38 / 0;
            }
            return this;
        }

        /* JADX INFO: renamed from: ﾒ */
        private static String m90765(char c3, int i3, int i4) {
            String str;
            synchronized (C13077d.f97765) {
                try {
                    char[] cArr = new char[i4];
                    C13077d.f97764 = 0;
                    while (true) {
                        int i5 = C13077d.f97764;
                        if (i5 < i4) {
                            cArr[i5] = (char) ((((long) f96263[i3 + i5]) ^ (((long) i5) * f96261)) ^ ((long) c3));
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

        /* JADX INFO: renamed from: ﾒ */
        static /* synthetic */ String m90766(d dVar) {
            int i3 = f96262 + BuildConfig.API_LEVEL;
            int i4 = i3 % 128;
            f96264 = i4;
            int i5 = i3 % 2;
            String str = dVar.f96266;
            if (i5 != 0) {
                int i6 = 18 / 0;
            }
            f96262 = (i4 + 73) % 128;
            return str;
        }
    }

    ViewOnLayoutChangeListenerC12998ab(JSONObject jSONObject) {
        super(null);
        this.f96258 = new WeakHashMap<>();
        this.f96260 = new d(this);
        m90755(jSONObject);
    }

    /* JADX INFO: renamed from: ﻐ */
    private View m90745(View view, String str) {
        ViewGroup viewGroup;
        int i3;
        int i4 = f96257;
        f96255 = (i4 + 17) % 128;
        if (view instanceof ViewGroup) {
            int i5 = i4 + 47;
            f96255 = i5 % 128;
            if (i5 % 2 == 0) {
                viewGroup = (ViewGroup) view;
                i3 = 1;
            } else {
                viewGroup = (ViewGroup) view;
                i3 = 0;
            }
            while (i3 < viewGroup.getChildCount()) {
                View childAt = viewGroup.getChildAt(i3);
                if (childAt.getClass().getName().startsWith(str)) {
                    int i6 = f96257 + 41;
                    f96255 = i6 % 128;
                    if (i6 % 2 != 0) {
                        return childAt;
                    }
                    throw null;
                }
                View viewM90745 = m90745(childAt, str);
                if (viewM90745 != null) {
                    return viewM90745;
                }
                i3++;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ﻐ */
    private static String m90746(int[] iArr, int i3) {
        String str;
        synchronized (C13104e.f98024) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[iArr.length << 1];
                int[] iArr2 = (int[]) f96256.clone();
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

    /* JADX INFO: renamed from: ﻐ */
    private void m90747() {
        int i3 = f96257 + 11;
        f96255 = i3 % 128;
        if (i3 % 2 != 0) {
            C13241jb.m93026().m93028(this);
        } else {
            C13241jb.m93026().m93028(this);
            int i4 = 73 / 0;
        }
    }

    /* JADX INFO: renamed from: ｋ */
    private void m90748(View view) {
        int i3 = f96255 + 77;
        f96257 = i3 % 128;
        if (i3 % 2 != 0) {
            this.f96258.containsKey(view);
            throw null;
        }
        if (this.f96258.containsKey(view)) {
            return;
        }
        int i4 = f96255 + 15;
        f96257 = i4 % 128;
        if (i4 % 2 == 0) {
            this.f96258.put(view, Boolean.TRUE);
            mo93438(view, Integer.toHexString(view.hashCode()));
        } else {
            this.f96258.put(view, Boolean.TRUE);
            mo93438(view, Integer.toHexString(view.hashCode()));
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: avoid collision after fix types in other method and contains not printable characters */
    private static View m168392(View view) {
        int i3 = (f96255 + BuildConfig.API_LEVEL) % 128;
        f96257 = i3;
        f96255 = (i3 + 119) % 128;
        return view;
    }

    /* JADX INFO: renamed from: ﾒ */
    private View m90749(View view, Class cls) {
        int i3 = f96257;
        f96255 = (i3 + 13) % 128;
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        f96255 = (i3 + 19) % 128;
        ViewGroup viewGroup = (ViewGroup) view;
        f96255 = (i3 + 77) % 128;
        for (int i4 = 0; i4 < viewGroup.getChildCount(); i4++) {
            View childAt = viewGroup.getChildAt(i4);
            if (!(!cls.isAssignableFrom(childAt.getClass()))) {
                return childAt;
            }
            View viewM90749 = m90749(childAt, cls);
            if (viewM90749 != null) {
                return viewM90749;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ﾒ */
    private void m90750(View view, List<WebView> list) {
        String strM90762;
        List<String> list2;
        Class<WebView> cls;
        boolean z2;
        boolean z3;
        int i3 = f96255 + 113;
        f96257 = i3 % 128;
        if (i3 % 2 != 0) {
            strM90762 = d.m90762(this.f96260);
            list2 = this.f96260.f99231;
            cls = WebView.class;
            z2 = false;
            z3 = true;
        } else {
            strM90762 = d.m90762(this.f96260);
            list2 = this.f96260.f99231;
            cls = WebView.class;
            z2 = true;
            z3 = false;
        }
        C13269kd.m93278(view, cls, strM90762, z2, z3, null, list2, list);
        f96255 = (f96257 + 91) % 128;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        f96255 = (f96257 + 47) % 128;
        try {
            View viewM90749 = m90749(view, this.f96259);
            if (viewM90749 != null) {
                int i11 = f96257 + 1;
                f96255 = i11 % 128;
                if (i11 % 2 == 0) {
                    m90748(viewM90749);
                    view.removeOnLayoutChangeListener(this);
                    int i12 = 92 / 0;
                } else {
                    m90748(viewM90749);
                    view.removeOnLayoutChangeListener(this);
                }
                f96255 = (f96257 + 95) % 128;
            }
        } catch (Throwable th) {
            C13262jw.m93190(m90746(new int[]{-1136211115, -647185925, -947787588, 1476781752, 906775549, 581275050, -667245023, 1580810984, -746672725, -2145599540}, 18 - TextUtils.lastIndexOf("", '0', 0)).intern(), m90746(new int[]{-2017199686, -2119213670, 1798535630, -815022943, -1999699791, 63274993, 436695982, 1570013190, -964954265, 1151385303, -572376139, -1682600193}, (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 22).intern(), th, false);
        }
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13246jg
    /* JADX INFO: renamed from: ﻐ */
    public final void mo90751(View view) {
        View viewM90749 = m90749(view, this.f96259);
        if (viewM90749 != null) {
            m90748(viewM90749);
            f96257 = (f96255 + 55) % 128;
            return;
        }
        if (!TextUtils.isEmpty(d.m90766(this.f96260))) {
            f96255 = (f96257 + 123) % 128;
            View viewM90745 = m90745(view, d.m90766(this.f96260));
            if (viewM90745 != null) {
                viewM90745.addOnLayoutChangeListener(this);
            }
        }
        int i3 = f96255 + 95;
        f96257 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 19 / 0;
        }
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13283y
    /* JADX INFO: renamed from: ﻛ */
    final InterfaceC13275q<WebView, View> mo90752() {
        int i3 = f96255;
        int i4 = i3 + 97;
        f96257 = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
        f96257 = (i3 + 35) % 128;
        return this;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13246jg
    /* JADX INFO: renamed from: ﻛ */
    public final void mo90753(View view) {
        f96255 = (f96257 + 71) % 128;
        View viewM90749 = m90749(view, this.f96259);
        if (viewM90749 != null && this.f96258.remove(viewM90749) != null) {
            mo93434(view);
        }
        f96255 = (f96257 + 77) % 128;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13283y
    /* JADX INFO: renamed from: ﻛ */
    final /* synthetic */ void mo90754(View view, List list) {
        int i3 = f96255 + 49;
        f96257 = i3 % 128;
        int i4 = i3 % 2;
        m90750(view, (List<WebView>) list);
        if (i4 != 0) {
            throw null;
        }
        int i5 = f96255 + 43;
        f96257 = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 79 / 0;
        }
    }

    /* JADX INFO: renamed from: ﻛ */
    public final void m90755(JSONObject jSONObject) {
        d dVar = new d(this, jSONObject);
        m93458((AbstractC13283y.a) dVar);
        this.f96260 = dVar;
        try {
            this.f96259 = Class.forName(d.m90760(dVar));
            int i3 = f96257 + 43;
            f96255 = i3 % 128;
            int i4 = i3 % 2;
            m90747();
            if (i4 == 0) {
                throw null;
            }
        } catch (ClassNotFoundException e3) {
            String strIntern = m90746(new int[]{-1136211115, -647185925, -947787588, 1476781752, 906775549, 581275050, -667245023, 1580810984, -746672725, -2145599540}, (KeyEvent.getMaxKeyCode() >> 16) + 19).intern();
            StringBuilder sb = new StringBuilder();
            sb.append(m90746(new int[]{-2017199686, -2119213670, 135904772, -1014437805, -1297614487, -2079041287, -1948332703, -2053519708, 865931522, -1015219936, -1414390791, 1364126923, 2080149120, -1648347653, 178593511, 1064230949}, 31 - TextUtils.getCapsMode("", 0, 0)).intern());
            sb.append(d.m90760(dVar));
            sb.append(m90746(new int[]{-1862595027, -1090991796}, 1 - ImageFormat.getBitsPerPixel(0)).intern());
            sb.append(e3.getLocalizedMessage());
            C13270l.m93292(strIntern, sb.toString());
        }
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13283y
    /* JADX INFO: renamed from: ﾇ */
    final AbstractViewOnLayoutChangeListenerC12999ac mo90756() {
        C13000ad c13000ad = new C13000ad();
        int i3 = f96255 + 105;
        f96257 = i3 % 128;
        if (i3 % 2 == 0) {
            return c13000ad;
        }
        throw null;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13283y
    /* JADX INFO: renamed from: ﾒ */
    final /* bridge */ /* synthetic */ View mo90757(View view) {
        int i3 = f96255 + 107;
        f96257 = i3 % 128;
        View view2 = view;
        if (i3 % 2 != 0) {
            m168392(view2);
            throw null;
        }
        View viewM168392 = m168392(view2);
        f96255 = (f96257 + 93) % 128;
        return viewM168392;
    }

    /* JADX INFO: renamed from: ﾒ */
    public final void m90758() {
        f96257 = (f96255 + 113) % 128;
        m93396((InterfaceC13275q) null);
        C13241jb.m93026().m93029(this);
        f96255 = (f96257 + 61) % 128;
    }
}
