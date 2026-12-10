package com.json.adqualitysdk.sdk.p209i;

import android.content.Context;
import android.graphics.ImageFormat;
import android.graphics.drawable.Drawable;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ix */
/* JADX INFO: loaded from: classes10.dex */
public final class C13236ix {

    /* JADX INFO: renamed from: ﱟ */
    private static long f98702 = 0;

    /* JADX INFO: renamed from: ﺙ */
    private static int f98703 = 0;

    /* JADX INFO: renamed from: ﻏ */
    private static int f98704 = 1;

    /* JADX INFO: renamed from: ｋ */
    private static String f98705;

    /* JADX INFO: renamed from: ﻐ */
    private C13244je f98706;

    /* JADX INFO: renamed from: ﻛ */
    private C13231is f98707;

    /* JADX INFO: renamed from: ﾇ */
    private String f98708;

    /* JADX INFO: renamed from: ﾒ */
    private List<Runnable> f98709 = new ArrayList();

    static {
        m92976();
        f98705 = m92975("ᔂ윛녳捬嵾ན累ꬎ蔢眜⇊᎐췱뾹槩寑㖴\ue79e퇻菦籇⹅᠋쩣ꑽ阑䀍㈉\uec3e\ude6e袐竛咫ۛ\uf0eeꋑ鲄件㢬\ueab8윛녍捰嵡ཿ懶ꬕ蔶眢℥᎙췔뿡槢寪㖄\ue7aa톺莽綗\u2e5eᡷ쩥ꑂ阉䀙㈐\uec25\ude79袊", View.resolveSize(0, 0) + 53773).intern();
        int i3 = f98703 + 51;
        f98704 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 15 / 0;
        }
    }

    public C13236ix(Context context, C13231is c13231is, String str) {
        this.f98706 = new C13244je(context, m92975("ᕒ鶛ә輨㙿륏↝꣬匵\uda4f䵛\uf5b5粼\ue7c1渖ᄩ馤ü诅㈔ꕾⶸ품忝", Drawable.resolveOpacity(0, 0) + 35023).intern(), m92975("ᕕ\uea12\uebff\ueb5a\ue826\ue980\ue929\uee28\uef9b\uef76\uecda\uedaa\ued16\ue294\ue3e8\ue317\ue0f4", KeyEvent.getDeadChar(0, 0) + 65371).intern());
        this.f98707 = c13231is;
        this.f98708 = str;
        AbstractC13011ao.m90959().mo90980(new InterfaceC13014ar() { // from class: com.ironsource.adqualitysdk.sdk.i.ix.2
            @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13014ar
            /* JADX INFO: renamed from: ﻛ */
            public final void mo90864() {
                ArrayList arrayList;
                synchronized (this) {
                    arrayList = new ArrayList(C13236ix.m92969(C13236ix.this));
                    C13236ix.m92969(C13236ix.this).clear();
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
            }
        });
    }

    /* JADX INFO: renamed from: ﻐ */
    static /* synthetic */ String m92968() {
        int i3 = (f98703 + 37) % 128;
        f98704 = i3;
        String str = f98705;
        int i4 = i3 + 79;
        f98703 = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ */
    static /* synthetic */ List m92969(C13236ix c13236ix) {
        int i3 = (f98704 + 75) % 128;
        f98703 = i3;
        List<Runnable> list = c13236ix.f98709;
        int i4 = i3 + 55;
        f98704 = i4 % 128;
        if (i4 % 2 != 0) {
            return list;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ */
    static /* synthetic */ void m92970(C13236ix c13236ix, C13238iz c13238iz, InterfaceC13226in interfaceC13226in) {
        f98704 = (f98703 + 57) % 128;
        c13236ix.m92973(c13238iz, interfaceC13226in);
        f98704 = (f98703 + 9) % 128;
    }

    /* JADX INFO: renamed from: ﻛ */
    static /* synthetic */ C13231is m92971(C13236ix c13236ix) {
        int i3 = (f98704 + 55) % 128;
        f98703 = i3;
        C13231is c13231is = c13236ix.f98707;
        int i4 = i3 + 79;
        f98704 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 50 / 0;
        }
        return c13231is;
    }

    /* JADX INFO: renamed from: ｋ */
    static /* synthetic */ C13244je m92972(C13236ix c13236ix) {
        int i3 = f98703 + 19;
        int i4 = i3 % 128;
        f98704 = i4;
        int i5 = i3 % 2;
        C13244je c13244je = c13236ix.f98706;
        if (i5 == 0) {
            throw null;
        }
        f98703 = (i4 + InterfaceC13347c3.d.b.f99518i) % 128;
        return c13244je;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0069  */
    /* JADX INFO: renamed from: ｋ */
    private void m92973(final C13238iz c13238iz, final InterfaceC13226in interfaceC13226in) {
        String strM93003 = c13238iz.m93003();
        StringBuilder sb = new StringBuilder();
        sb.append(m92974());
        sb.append(m92975("ᔉ", (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 38500).intern());
        sb.append(strM93003);
        final String string = sb.toString();
        final String strM93005 = c13238iz.m93005();
        if (AbstractC13011ao.m90959().mo90987()) {
            if (AbstractC13011ao.m90959().mo90985()) {
                C13255jp.m93127(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.ix.1

                    /* JADX INFO: renamed from: ﮐ */
                    private static int f98710 = 0;

                    /* JADX INFO: renamed from: ﱟ */
                    private static int f98711 = 44;

                    /* JADX INFO: renamed from: ﻏ */
                    private static int f98712 = 1;

                    /* JADX INFO: renamed from: ﻛ */
                    private static String m92979(String str) throws JSONException {
                        JSONObject jSONObject = new JSONObject(str);
                        String strOptString = jSONObject.optString(m92982(true, "\u0007\ufffe￼", 148 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 3, 2 - (ViewConfiguration.getFadingEdgeLength() >> 16)).intern());
                        if (TextUtils.isEmpty(strOptString)) {
                            int i3 = f98710 + 7;
                            f98712 = i3 % 128;
                            if (i3 % 2 != 0) {
                                return str;
                            }
                            throw null;
                        }
                        String strM93132 = C13255jp.m93132(strOptString, C13236ix.m92968(), jSONObject.optString(m92982(true, "\u0007\ufffa", TextUtils.getOffsetAfter("", 0) + 155, 1 - ImageFormat.getBitsPerPixel(0), 2 - ExpandableListView.getPackedPositionType(0L)).intern()), jSONObject.optString(m92982(true, "\u0007\uffff\ufff4\u0006", View.MeasureSpec.makeMeasureSpec(0, 0) + 153, (ViewConfiguration.getKeyRepeatDelay() >> 16) + 4, 3 - ExpandableListView.getPackedPositionChild(0L)).intern()));
                        f98710 = (f98712 + 29) % 128;
                        return strM93132;
                    }

                    /* JADX INFO: renamed from: ﻛ */
                    private void m92980(final C13238iz c13238iz2, final InterfaceC13226in interfaceC13226in2) {
                        C13236ix.m92971(C13236ix.this).m92941().m92963(new InterfaceC13232it() { // from class: com.ironsource.adqualitysdk.sdk.i.ix.1.5
                            @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13232it
                            /* JADX INFO: renamed from: ﾒ */
                            public final void mo90873() {
                                C13236ix.m92971(C13236ix.this).m92941().m92965(this);
                                C13236ix.m92970(C13236ix.this, c13238iz2, interfaceC13226in2);
                            }
                        });
                        int i3 = f98710 + 45;
                        f98712 = i3 % 128;
                        if (i3 % 2 == 0) {
                            throw null;
                        }
                    }

                    /* JADX INFO: renamed from: ﻛ */
                    private void m92981(String str, C13238iz c13238iz2, String str2, InterfaceC13226in interfaceC13226in2) {
                        if (!C13236ix.m92971(C13236ix.this).m92941().m92961()) {
                            m92980(c13238iz2, interfaceC13226in2);
                            return;
                        }
                        try {
                            C13229iq c13229iqM92927 = C13230ir.m92927(str);
                            if (c13229iqM92927 != null) {
                                f98712 = (f98710 + 77) % 128;
                                if (c13229iqM92927.m92919().m92920() == 200) {
                                    f98712 = (f98710 + 79) % 128;
                                    String strM92979 = m92979(C13230ir.m92923(c13229iqM92927));
                                    if (Charset.forName(m92982(false, "\u000e\f￦\ufffa\f￼\u0002\u0002", 115 - (Process.myPid() >> 22), View.getDefaultSize(0, 0) + 8, 8 - (ViewConfiguration.getJumpTapTimeout() >> 16)).intern()).newEncoder().canEncode(strM92979)) {
                                        if (!TextUtils.isEmpty(strM92979)) {
                                            C13236ix.m92972(C13236ix.this).m93075(str2, strM92979);
                                            C13278t.m93386(new AbstractRunnableC13227io(str2, strM92979) { // from class: com.ironsource.adqualitysdk.sdk.i.ix.1.3

                                                /* JADX INFO: renamed from: ﻛ */
                                                private /* synthetic */ String f98718;

                                                {
                                                    this.f98718 = strM92979;
                                                }

                                                @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
                                                /* JADX INFO: renamed from: ｋ */
                                                public final void mo90808() {
                                                    this.f98719.mo91033(this.f98718);
                                                }
                                            });
                                        }
                                        f98710 = (f98712 + 45) % 128;
                                        return;
                                    }
                                    String strIntern = m92982(false, "\u0007￦￤\ufff4\u0007\u000f\u0011\u0016", 137 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), (ViewConfiguration.getScrollDefaultDelay() >> 16) + 8, Gravity.getAbsoluteGravity(0, 0) + 3).intern();
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append(m92982(true, "\u0005\u0014\u0010\u0019\u0012\u0003\u0005￤\uffc0\r\u000f\u0012\u0006\uffc0\u0007\u000e\t\u0012\u0014\u0013\uffc0\u0004", 140 - (ViewConfiguration.getLongPressTimeout() >> 16), 22 - (Process.myPid() >> 22), ((byte) KeyEvent.getModifierMetaStateMask()) + 9).intern());
                                    sb2.append(str);
                                    sb2.append(m92982(false, "\u0000\u000b\b\u0003\uffbf\u0002\u0007\u0000\u0011\u0012\uffbf\u0002\u000e\r\u0013\u0000\b\r\u0012\uffbf\b\r\u0015", 141 - (Process.myPid() >> 22), (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 22, 10 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)).intern());
                                    C13262jw.m93190(strIntern, sb2.toString(), (Throwable) null, false);
                                    return;
                                }
                            }
                            if (!C13236ix.m92971(C13236ix.this).m92941().m92961()) {
                                int i3 = f98712 + 123;
                                f98710 = i3 % 128;
                                if (i3 % 2 == 0) {
                                    m92980(c13238iz2, interfaceC13226in2);
                                    return;
                                }
                                m92980(c13238iz2, interfaceC13226in2);
                                try {
                                    throw null;
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            if ((c13229iqM92927.m92919().m92920() == 403 || c13229iqM92927.m92919().m92920() == 404) && str.contains(m92982(true, "\u0007\uffd1\u0018\u0010", 137 - TextUtils.lastIndexOf("", '0', 0), (ViewConfiguration.getPressedStateDuration() >> 16) + 4, (ViewConfiguration.getWindowTouchSlop() >> 8) + 1).intern())) {
                                int i4 = f98712 + 5;
                                f98710 = i4 % 128;
                                if (i4 % 2 == 0) {
                                    c13238iz2.m93006();
                                    C13236ix.this.m92978(c13238iz2, interfaceC13226in2);
                                } else {
                                    c13238iz2.m93006();
                                    C13236ix.this.m92978(c13238iz2, interfaceC13226in2);
                                    int i5 = 87 / 0;
                                }
                            }
                        } catch (Exception e3) {
                            if (!C13236ix.m92971(C13236ix.this).m92941().m92961()) {
                                m92980(c13238iz2, interfaceC13226in2);
                                return;
                            }
                            String strIntern2 = m92982(false, "\u0007￦￤\ufff4\u0007\u000f\u0011\u0016", (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + TsExtractor.TS_STREAM_TYPE_DTS, TextUtils.getCapsMode("", 0, 0) + 8, TextUtils.getCapsMode("", 0, 0) + 3).intern();
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append(m92982(true, "\u000f\n\u0013\u0015\ufff4\uffc1\u0006\u0015\u0010\u000e\u0006\u0013\uffc1\b\u000f\n\u0015\u0015\u0006\b\uffc1\u0013\u0010\u0013\u0013￦\uffc1\u000e\u0010\u0013\u0007\uffc1\b", 139 - TextUtils.getOffsetBefore("", 0), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 33, (KeyEvent.getMaxKeyCode() >> 16) + 26).intern());
                            sb3.append(str);
                            C13262jw.m93190(strIntern2, sb3.toString(), (Throwable) e3, false);
                        }
                    }

                    /* JADX INFO: renamed from: ﾒ */
                    private static String m92982(boolean z2, String str, int i3, int i4, int i5) {
                        String str2;
                        Object charArray = str;
                        if (str != null) {
                            charArray = str.toCharArray();
                        }
                        char[] cArr = (char[]) charArray;
                        synchronized (C12995a.f96254) {
                            try {
                                char[] cArr2 = new char[i4];
                                C12995a.f96253 = 0;
                                while (true) {
                                    int i6 = C12995a.f96253;
                                    if (i6 >= i4) {
                                        break;
                                    }
                                    C12995a.f96251 = cArr[i6];
                                    cArr2[C12995a.f96253] = (char) (C12995a.f96251 + i3);
                                    int i7 = C12995a.f96253;
                                    cArr2[i7] = (char) (cArr2[i7] - f98711);
                                    C12995a.f96253 = i7 + 1;
                                }
                                if (i5 > 0) {
                                    C12995a.f96252 = i5;
                                    char[] cArr3 = new char[i4];
                                    System.arraycopy(cArr2, 0, cArr3, 0, i4);
                                    int i8 = C12995a.f96252;
                                    System.arraycopy(cArr3, 0, cArr2, i4 - i8, i8);
                                    int i9 = C12995a.f96252;
                                    System.arraycopy(cArr3, i9, cArr2, 0, i4 - i9);
                                }
                                if (z2) {
                                    char[] cArr4 = new char[i4];
                                    C12995a.f96253 = 0;
                                    while (true) {
                                        int i10 = C12995a.f96253;
                                        if (i10 >= i4) {
                                            break;
                                        }
                                        cArr4[i10] = cArr2[(i4 - i10) - 1];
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

                    @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
                    /* JADX INFO: renamed from: ｋ */
                    public final void mo90808() {
                        int i3 = f98710 + 35;
                        f98712 = i3 % 128;
                        if (i3 % 2 != 0) {
                            m92981(string, c13238iz, strM93005, interfaceC13226in);
                        } else {
                            m92981(string, c13238iz, strM93005, interfaceC13226in);
                            throw null;
                        }
                    }
                });
            } else {
                int i3 = f98703 + 99;
                f98704 = i3 % 128;
                if (i3 % 2 == 0) {
                    int i4 = 42 / 0;
                    if (this.f98706.m93074(strM93005) == null) {
                        C13255jp.m93127(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.ix.1

                            /* JADX INFO: renamed from: ﮐ */
                            private static int f98710 = 0;

                            /* JADX INFO: renamed from: ﱟ */
                            private static int f98711 = 44;

                            /* JADX INFO: renamed from: ﻏ */
                            private static int f98712 = 1;

                            /* JADX INFO: renamed from: ﻛ */
                            private static String m92979(String str) throws JSONException {
                                JSONObject jSONObject = new JSONObject(str);
                                String strOptString = jSONObject.optString(m92982(true, "\u0007\ufffe￼", 148 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 3, 2 - (ViewConfiguration.getFadingEdgeLength() >> 16)).intern());
                                if (TextUtils.isEmpty(strOptString)) {
                                    int i5 = f98710 + 7;
                                    f98712 = i5 % 128;
                                    if (i5 % 2 != 0) {
                                        return str;
                                    }
                                    throw null;
                                }
                                String strM93132 = C13255jp.m93132(strOptString, C13236ix.m92968(), jSONObject.optString(m92982(true, "\u0007\ufffa", TextUtils.getOffsetAfter("", 0) + 155, 1 - ImageFormat.getBitsPerPixel(0), 2 - ExpandableListView.getPackedPositionType(0L)).intern()), jSONObject.optString(m92982(true, "\u0007\uffff\ufff4\u0006", View.MeasureSpec.makeMeasureSpec(0, 0) + 153, (ViewConfiguration.getKeyRepeatDelay() >> 16) + 4, 3 - ExpandableListView.getPackedPositionChild(0L)).intern()));
                                f98710 = (f98712 + 29) % 128;
                                return strM93132;
                            }

                            /* JADX INFO: renamed from: ﻛ */
                            private void m92980(final C13238iz c13238iz2, final InterfaceC13226in interfaceC13226in2) {
                                C13236ix.m92971(C13236ix.this).m92941().m92963(new InterfaceC13232it() { // from class: com.ironsource.adqualitysdk.sdk.i.ix.1.5
                                    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13232it
                                    /* JADX INFO: renamed from: ﾒ */
                                    public final void mo90873() {
                                        C13236ix.m92971(C13236ix.this).m92941().m92965(this);
                                        C13236ix.m92970(C13236ix.this, c13238iz2, interfaceC13226in2);
                                    }
                                });
                                int i5 = f98710 + 45;
                                f98712 = i5 % 128;
                                if (i5 % 2 == 0) {
                                    throw null;
                                }
                            }

                            /* JADX INFO: renamed from: ﻛ */
                            private void m92981(String str, C13238iz c13238iz2, String str2, InterfaceC13226in interfaceC13226in2) {
                                if (!C13236ix.m92971(C13236ix.this).m92941().m92961()) {
                                    m92980(c13238iz2, interfaceC13226in2);
                                    return;
                                }
                                try {
                                    C13229iq c13229iqM92927 = C13230ir.m92927(str);
                                    if (c13229iqM92927 != null) {
                                        f98712 = (f98710 + 77) % 128;
                                        if (c13229iqM92927.m92919().m92920() == 200) {
                                            f98712 = (f98710 + 79) % 128;
                                            String strM92979 = m92979(C13230ir.m92923(c13229iqM92927));
                                            if (Charset.forName(m92982(false, "\u000e\f￦\ufffa\f￼\u0002\u0002", 115 - (Process.myPid() >> 22), View.getDefaultSize(0, 0) + 8, 8 - (ViewConfiguration.getJumpTapTimeout() >> 16)).intern()).newEncoder().canEncode(strM92979)) {
                                                if (!TextUtils.isEmpty(strM92979)) {
                                                    C13236ix.m92972(C13236ix.this).m93075(str2, strM92979);
                                                    C13278t.m93386(new AbstractRunnableC13227io(str2, strM92979) { // from class: com.ironsource.adqualitysdk.sdk.i.ix.1.3

                                                        /* JADX INFO: renamed from: ﻛ */
                                                        private /* synthetic */ String f98718;

                                                        {
                                                            this.f98718 = strM92979;
                                                        }

                                                        @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
                                                        /* JADX INFO: renamed from: ｋ */
                                                        public final void mo90808() {
                                                            this.f98719.mo91033(this.f98718);
                                                        }
                                                    });
                                                }
                                                f98710 = (f98712 + 45) % 128;
                                                return;
                                            }
                                            String strIntern = m92982(false, "\u0007￦￤\ufff4\u0007\u000f\u0011\u0016", 137 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), (ViewConfiguration.getScrollDefaultDelay() >> 16) + 8, Gravity.getAbsoluteGravity(0, 0) + 3).intern();
                                            StringBuilder sb2 = new StringBuilder();
                                            sb2.append(m92982(true, "\u0005\u0014\u0010\u0019\u0012\u0003\u0005￤\uffc0\r\u000f\u0012\u0006\uffc0\u0007\u000e\t\u0012\u0014\u0013\uffc0\u0004", 140 - (ViewConfiguration.getLongPressTimeout() >> 16), 22 - (Process.myPid() >> 22), ((byte) KeyEvent.getModifierMetaStateMask()) + 9).intern());
                                            sb2.append(str);
                                            sb2.append(m92982(false, "\u0000\u000b\b\u0003\uffbf\u0002\u0007\u0000\u0011\u0012\uffbf\u0002\u000e\r\u0013\u0000\b\r\u0012\uffbf\b\r\u0015", 141 - (Process.myPid() >> 22), (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 22, 10 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)).intern());
                                            C13262jw.m93190(strIntern, sb2.toString(), (Throwable) null, false);
                                            return;
                                        }
                                    }
                                    if (!C13236ix.m92971(C13236ix.this).m92941().m92961()) {
                                        int i5 = f98712 + 123;
                                        f98710 = i5 % 128;
                                        if (i5 % 2 == 0) {
                                            m92980(c13238iz2, interfaceC13226in2);
                                            return;
                                        }
                                        m92980(c13238iz2, interfaceC13226in2);
                                        try {
                                            throw null;
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                    if ((c13229iqM92927.m92919().m92920() == 403 || c13229iqM92927.m92919().m92920() == 404) && str.contains(m92982(true, "\u0007\uffd1\u0018\u0010", 137 - TextUtils.lastIndexOf("", '0', 0), (ViewConfiguration.getPressedStateDuration() >> 16) + 4, (ViewConfiguration.getWindowTouchSlop() >> 8) + 1).intern())) {
                                        int i6 = f98712 + 5;
                                        f98710 = i6 % 128;
                                        if (i6 % 2 == 0) {
                                            c13238iz2.m93006();
                                            C13236ix.this.m92978(c13238iz2, interfaceC13226in2);
                                        } else {
                                            c13238iz2.m93006();
                                            C13236ix.this.m92978(c13238iz2, interfaceC13226in2);
                                            int i7 = 87 / 0;
                                        }
                                    }
                                } catch (Exception e3) {
                                    if (!C13236ix.m92971(C13236ix.this).m92941().m92961()) {
                                        m92980(c13238iz2, interfaceC13226in2);
                                        return;
                                    }
                                    String strIntern2 = m92982(false, "\u0007￦￤\ufff4\u0007\u000f\u0011\u0016", (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + TsExtractor.TS_STREAM_TYPE_DTS, TextUtils.getCapsMode("", 0, 0) + 8, TextUtils.getCapsMode("", 0, 0) + 3).intern();
                                    StringBuilder sb3 = new StringBuilder();
                                    sb3.append(m92982(true, "\u000f\n\u0013\u0015\ufff4\uffc1\u0006\u0015\u0010\u000e\u0006\u0013\uffc1\b\u000f\n\u0015\u0015\u0006\b\uffc1\u0013\u0010\u0013\u0013￦\uffc1\u000e\u0010\u0013\u0007\uffc1\b", 139 - TextUtils.getOffsetBefore("", 0), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 33, (KeyEvent.getMaxKeyCode() >> 16) + 26).intern());
                                    sb3.append(str);
                                    C13262jw.m93190(strIntern2, sb3.toString(), (Throwable) e3, false);
                                }
                            }

                            /* JADX INFO: renamed from: ﾒ */
                            private static String m92982(boolean z2, String str, int i5, int i6, int i7) {
                                String str2;
                                Object charArray = str;
                                if (str != null) {
                                    charArray = str.toCharArray();
                                }
                                char[] cArr = (char[]) charArray;
                                synchronized (C12995a.f96254) {
                                    try {
                                        char[] cArr2 = new char[i6];
                                        C12995a.f96253 = 0;
                                        while (true) {
                                            int i8 = C12995a.f96253;
                                            if (i8 >= i6) {
                                                break;
                                            }
                                            C12995a.f96251 = cArr[i8];
                                            cArr2[C12995a.f96253] = (char) (C12995a.f96251 + i5);
                                            int i9 = C12995a.f96253;
                                            cArr2[i9] = (char) (cArr2[i9] - f98711);
                                            C12995a.f96253 = i9 + 1;
                                        }
                                        if (i7 > 0) {
                                            C12995a.f96252 = i7;
                                            char[] cArr3 = new char[i6];
                                            System.arraycopy(cArr2, 0, cArr3, 0, i6);
                                            int i10 = C12995a.f96252;
                                            System.arraycopy(cArr3, 0, cArr2, i6 - i10, i10);
                                            int i11 = C12995a.f96252;
                                            System.arraycopy(cArr3, i11, cArr2, 0, i6 - i11);
                                        }
                                        if (z2) {
                                            char[] cArr4 = new char[i6];
                                            C12995a.f96253 = 0;
                                            while (true) {
                                                int i12 = C12995a.f96253;
                                                if (i12 >= i6) {
                                                    break;
                                                }
                                                cArr4[i12] = cArr2[(i6 - i12) - 1];
                                                C12995a.f96253 = i12 + 1;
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

                            @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
                            /* JADX INFO: renamed from: ｋ */
                            public final void mo90808() {
                                int i5 = f98710 + 35;
                                f98712 = i5 % 128;
                                if (i5 % 2 != 0) {
                                    m92981(string, c13238iz, strM93005, interfaceC13226in);
                                } else {
                                    m92981(string, c13238iz, strM93005, interfaceC13226in);
                                    throw null;
                                }
                            }
                        });
                    }
                } else if (this.f98706.m93074(strM93005) == null) {
                    C13255jp.m93127(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.ix.1

                        /* JADX INFO: renamed from: ﮐ */
                        private static int f98710 = 0;

                        /* JADX INFO: renamed from: ﱟ */
                        private static int f98711 = 44;

                        /* JADX INFO: renamed from: ﻏ */
                        private static int f98712 = 1;

                        /* JADX INFO: renamed from: ﻛ */
                        private static String m92979(String str) throws JSONException {
                            JSONObject jSONObject = new JSONObject(str);
                            String strOptString = jSONObject.optString(m92982(true, "\u0007\ufffe￼", 148 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 3, 2 - (ViewConfiguration.getFadingEdgeLength() >> 16)).intern());
                            if (TextUtils.isEmpty(strOptString)) {
                                int i5 = f98710 + 7;
                                f98712 = i5 % 128;
                                if (i5 % 2 != 0) {
                                    return str;
                                }
                                throw null;
                            }
                            String strM93132 = C13255jp.m93132(strOptString, C13236ix.m92968(), jSONObject.optString(m92982(true, "\u0007\ufffa", TextUtils.getOffsetAfter("", 0) + 155, 1 - ImageFormat.getBitsPerPixel(0), 2 - ExpandableListView.getPackedPositionType(0L)).intern()), jSONObject.optString(m92982(true, "\u0007\uffff\ufff4\u0006", View.MeasureSpec.makeMeasureSpec(0, 0) + 153, (ViewConfiguration.getKeyRepeatDelay() >> 16) + 4, 3 - ExpandableListView.getPackedPositionChild(0L)).intern()));
                            f98710 = (f98712 + 29) % 128;
                            return strM93132;
                        }

                        /* JADX INFO: renamed from: ﻛ */
                        private void m92980(final C13238iz c13238iz2, final InterfaceC13226in interfaceC13226in2) {
                            C13236ix.m92971(C13236ix.this).m92941().m92963(new InterfaceC13232it() { // from class: com.ironsource.adqualitysdk.sdk.i.ix.1.5
                                @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13232it
                                /* JADX INFO: renamed from: ﾒ */
                                public final void mo90873() {
                                    C13236ix.m92971(C13236ix.this).m92941().m92965(this);
                                    C13236ix.m92970(C13236ix.this, c13238iz2, interfaceC13226in2);
                                }
                            });
                            int i5 = f98710 + 45;
                            f98712 = i5 % 128;
                            if (i5 % 2 == 0) {
                                throw null;
                            }
                        }

                        /* JADX INFO: renamed from: ﻛ */
                        private void m92981(String str, C13238iz c13238iz2, String str2, InterfaceC13226in interfaceC13226in2) {
                            if (!C13236ix.m92971(C13236ix.this).m92941().m92961()) {
                                m92980(c13238iz2, interfaceC13226in2);
                                return;
                            }
                            try {
                                C13229iq c13229iqM92927 = C13230ir.m92927(str);
                                if (c13229iqM92927 != null) {
                                    f98712 = (f98710 + 77) % 128;
                                    if (c13229iqM92927.m92919().m92920() == 200) {
                                        f98712 = (f98710 + 79) % 128;
                                        String strM92979 = m92979(C13230ir.m92923(c13229iqM92927));
                                        if (Charset.forName(m92982(false, "\u000e\f￦\ufffa\f￼\u0002\u0002", 115 - (Process.myPid() >> 22), View.getDefaultSize(0, 0) + 8, 8 - (ViewConfiguration.getJumpTapTimeout() >> 16)).intern()).newEncoder().canEncode(strM92979)) {
                                            if (!TextUtils.isEmpty(strM92979)) {
                                                C13236ix.m92972(C13236ix.this).m93075(str2, strM92979);
                                                C13278t.m93386(new AbstractRunnableC13227io(str2, strM92979) { // from class: com.ironsource.adqualitysdk.sdk.i.ix.1.3

                                                    /* JADX INFO: renamed from: ﻛ */
                                                    private /* synthetic */ String f98718;

                                                    {
                                                        this.f98718 = strM92979;
                                                    }

                                                    @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
                                                    /* JADX INFO: renamed from: ｋ */
                                                    public final void mo90808() {
                                                        this.f98719.mo91033(this.f98718);
                                                    }
                                                });
                                            }
                                            f98710 = (f98712 + 45) % 128;
                                            return;
                                        }
                                        String strIntern = m92982(false, "\u0007￦￤\ufff4\u0007\u000f\u0011\u0016", 137 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), (ViewConfiguration.getScrollDefaultDelay() >> 16) + 8, Gravity.getAbsoluteGravity(0, 0) + 3).intern();
                                        StringBuilder sb2 = new StringBuilder();
                                        sb2.append(m92982(true, "\u0005\u0014\u0010\u0019\u0012\u0003\u0005￤\uffc0\r\u000f\u0012\u0006\uffc0\u0007\u000e\t\u0012\u0014\u0013\uffc0\u0004", 140 - (ViewConfiguration.getLongPressTimeout() >> 16), 22 - (Process.myPid() >> 22), ((byte) KeyEvent.getModifierMetaStateMask()) + 9).intern());
                                        sb2.append(str);
                                        sb2.append(m92982(false, "\u0000\u000b\b\u0003\uffbf\u0002\u0007\u0000\u0011\u0012\uffbf\u0002\u000e\r\u0013\u0000\b\r\u0012\uffbf\b\r\u0015", 141 - (Process.myPid() >> 22), (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 22, 10 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)).intern());
                                        C13262jw.m93190(strIntern, sb2.toString(), (Throwable) null, false);
                                        return;
                                    }
                                }
                                if (!C13236ix.m92971(C13236ix.this).m92941().m92961()) {
                                    int i5 = f98712 + 123;
                                    f98710 = i5 % 128;
                                    if (i5 % 2 == 0) {
                                        m92980(c13238iz2, interfaceC13226in2);
                                        return;
                                    }
                                    m92980(c13238iz2, interfaceC13226in2);
                                    try {
                                        throw null;
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                                if ((c13229iqM92927.m92919().m92920() == 403 || c13229iqM92927.m92919().m92920() == 404) && str.contains(m92982(true, "\u0007\uffd1\u0018\u0010", 137 - TextUtils.lastIndexOf("", '0', 0), (ViewConfiguration.getPressedStateDuration() >> 16) + 4, (ViewConfiguration.getWindowTouchSlop() >> 8) + 1).intern())) {
                                    int i6 = f98712 + 5;
                                    f98710 = i6 % 128;
                                    if (i6 % 2 == 0) {
                                        c13238iz2.m93006();
                                        C13236ix.this.m92978(c13238iz2, interfaceC13226in2);
                                    } else {
                                        c13238iz2.m93006();
                                        C13236ix.this.m92978(c13238iz2, interfaceC13226in2);
                                        int i7 = 87 / 0;
                                    }
                                }
                            } catch (Exception e3) {
                                if (!C13236ix.m92971(C13236ix.this).m92941().m92961()) {
                                    m92980(c13238iz2, interfaceC13226in2);
                                    return;
                                }
                                String strIntern2 = m92982(false, "\u0007￦￤\ufff4\u0007\u000f\u0011\u0016", (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + TsExtractor.TS_STREAM_TYPE_DTS, TextUtils.getCapsMode("", 0, 0) + 8, TextUtils.getCapsMode("", 0, 0) + 3).intern();
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append(m92982(true, "\u000f\n\u0013\u0015\ufff4\uffc1\u0006\u0015\u0010\u000e\u0006\u0013\uffc1\b\u000f\n\u0015\u0015\u0006\b\uffc1\u0013\u0010\u0013\u0013￦\uffc1\u000e\u0010\u0013\u0007\uffc1\b", 139 - TextUtils.getOffsetBefore("", 0), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 33, (KeyEvent.getMaxKeyCode() >> 16) + 26).intern());
                                sb3.append(str);
                                C13262jw.m93190(strIntern2, sb3.toString(), (Throwable) e3, false);
                            }
                        }

                        /* JADX INFO: renamed from: ﾒ */
                        private static String m92982(boolean z2, String str, int i5, int i6, int i7) {
                            String str2;
                            Object charArray = str;
                            if (str != null) {
                                charArray = str.toCharArray();
                            }
                            char[] cArr = (char[]) charArray;
                            synchronized (C12995a.f96254) {
                                try {
                                    char[] cArr2 = new char[i6];
                                    C12995a.f96253 = 0;
                                    while (true) {
                                        int i8 = C12995a.f96253;
                                        if (i8 >= i6) {
                                            break;
                                        }
                                        C12995a.f96251 = cArr[i8];
                                        cArr2[C12995a.f96253] = (char) (C12995a.f96251 + i5);
                                        int i9 = C12995a.f96253;
                                        cArr2[i9] = (char) (cArr2[i9] - f98711);
                                        C12995a.f96253 = i9 + 1;
                                    }
                                    if (i7 > 0) {
                                        C12995a.f96252 = i7;
                                        char[] cArr3 = new char[i6];
                                        System.arraycopy(cArr2, 0, cArr3, 0, i6);
                                        int i10 = C12995a.f96252;
                                        System.arraycopy(cArr3, 0, cArr2, i6 - i10, i10);
                                        int i11 = C12995a.f96252;
                                        System.arraycopy(cArr3, i11, cArr2, 0, i6 - i11);
                                    }
                                    if (z2) {
                                        char[] cArr4 = new char[i6];
                                        C12995a.f96253 = 0;
                                        while (true) {
                                            int i12 = C12995a.f96253;
                                            if (i12 >= i6) {
                                                break;
                                            }
                                            cArr4[i12] = cArr2[(i6 - i12) - 1];
                                            C12995a.f96253 = i12 + 1;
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

                        @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
                        /* JADX INFO: renamed from: ｋ */
                        public final void mo90808() {
                            int i5 = f98710 + 35;
                            f98712 = i5 % 128;
                            if (i5 % 2 != 0) {
                                m92981(string, c13238iz, strM93005, interfaceC13226in);
                            } else {
                                m92981(string, c13238iz, strM93005, interfaceC13226in);
                                throw null;
                            }
                        }
                    });
                }
            }
        }
        f98704 = (f98703 + 43) % 128;
    }

    /* JADX INFO: renamed from: ﾇ */
    private synchronized String m92974() {
        String str;
        int i3 = f98704;
        str = this.f98708;
        f98703 = (i3 + 121) % 128;
        return str;
    }

    /* JADX INFO: renamed from: ﾒ */
    private static String m92975(String str, int i3) {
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
                        cArr2[i4] = (char) (((long) (cArr[i4] ^ (C13131f.f98116 * i4))) ^ f98702);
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

    /* JADX INFO: renamed from: ﾒ */
    static void m92976() {
        f98702 = -8373729417546230490L;
    }

    /* JADX INFO: renamed from: ﻐ */
    public final String m92977(String str, String str2, InterfaceC13226in interfaceC13226in) {
        String strM92978 = m92978(new C13238iz.c(str, str2), interfaceC13226in);
        int i3 = f98704 + 91;
        f98703 = i3 % 128;
        if (i3 % 2 == 0) {
            return strM92978;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ */
    public final String m92978(final C13238iz c13238iz, final InterfaceC13226in interfaceC13226in) {
        boolean z2;
        if (TextUtils.isEmpty(c13238iz.m93002()) || TextUtils.isEmpty(c13238iz.m93004())) {
            return null;
        }
        String strM93005 = c13238iz.m93005();
        synchronized (this) {
            try {
                if (AbstractC13011ao.m90959().mo90974()) {
                    z2 = true;
                } else {
                    this.f98709.add(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.ix.4
                        @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
                        /* JADX INFO: renamed from: ｋ */
                        public final void mo90808() {
                            C13236ix.m92970(C13236ix.this, c13238iz, interfaceC13226in);
                        }
                    });
                    z2 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z2) {
            m92973(c13238iz, interfaceC13226in);
        }
        return this.f98706.m93074(strM93005);
    }
}
