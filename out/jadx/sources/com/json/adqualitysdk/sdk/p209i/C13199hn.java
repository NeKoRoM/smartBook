package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.json.InterfaceC13347c3;
import io.appmetrica.analytics.BuildConfig;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.hn */
/* JADX INFO: loaded from: classes4.dex */
public class C13199hn extends AbstractC13193hh {

    /* JADX INFO: renamed from: ﮐ */
    private int f98440;

    /* JADX INFO: renamed from: ﱟ */
    private boolean f98441;

    /* JADX INFO: renamed from: ﱡ */
    private List<Class> f98442;

    /* JADX INFO: renamed from: ﺙ */
    private List<Class> f98443 = new ArrayList();

    /* JADX INFO: renamed from: ﻏ */
    private Class f98444;

    /* JADX INFO: renamed from: ﾇ */
    private int f98445;

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.hn$e */
    /* JADX INFO: loaded from: classes10.dex */
    public static class e extends AbstractC13193hh.a implements InterfaceC13060cj {

        /* JADX INFO: renamed from: ﱟ */
        private static char f98446 = 56437;

        /* JADX INFO: renamed from: ﱡ */
        private static int f98447 = 1;

        /* JADX INFO: renamed from: ﺙ */
        private static int f98448 = 0;

        /* JADX INFO: renamed from: ﻛ */
        private static int f98449 = 144;

        /* JADX INFO: renamed from: ｋ */
        private static char f98450 = 23286;

        /* JADX INFO: renamed from: ﾇ */
        private static char f98451 = 15823;

        /* JADX INFO: renamed from: ﾒ */
        private static char f98452 = 3922;

        /* JADX INFO: renamed from: ﻐ */
        private C13199hn f98453 = new C13199hn();

        /* JADX INFO: renamed from: ﻐ */
        private e m92724(boolean z2) {
            f98447 = (f98448 + 57) % 128;
            this.f98453.f98441 = z2;
            f98447 = (f98448 + 91) % 128;
            return this;
        }

        /* JADX INFO: renamed from: ﻛ */
        private e m92725() {
            int i3 = f98447 + 91;
            f98448 = i3 % 128;
            if (i3 % 2 != 0) {
                this.f98453.mo92661();
                int i4 = 93 / 0;
            } else {
                this.f98453.mo92661();
            }
            f98447 = (f98448 + 21) % 128;
            return this;
        }

        /* JADX INFO: renamed from: ﻛ */
        private e m92726(int i3) {
            int i4 = f98448 + 99;
            f98447 = i4 % 128;
            int i5 = i4 % 2;
            C13199hn c13199hn = this.f98453;
            c13199hn.f98388 = i3 | c13199hn.f98388;
            return this;
        }

        /* JADX INFO: renamed from: ﻛ */
        private e m92727(boolean z2, int i3) {
            int i4 = f98448;
            f98447 = (i4 + 67) % 128;
            C13199hn c13199hn = this.f98453;
            c13199hn.f98390 = z2;
            c13199hn.f98391 = i3;
            int i5 = i4 + BuildConfig.API_LEVEL;
            f98447 = i5 % 128;
            if (i5 % 2 != 0) {
                return this;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ﻛ */
        private static String m92728(boolean z2, String str, int i3, int i4, int i5) {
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
                        cArr2[i7] = (char) (cArr2[i7] - f98449);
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

        /* JADX INFO: renamed from: ｋ */
        private e m92729(int i3) {
            int i4 = f98448;
            f98447 = (i4 + InterfaceC13347c3.d.b.f99513d) % 128;
            C13199hn c13199hn = this.f98453;
            c13199hn.f98389 = i3 | c13199hn.f98389;
            f98447 = (i4 + 123) % 128;
            return this;
        }

        /* JADX INFO: renamed from: ｋ */
        private e m92730(Class cls) {
            int i3 = f98447 + 101;
            f98448 = i3 % 128;
            if (i3 % 2 != 0) {
                this.f98453.f98443.add(cls);
                int i4 = 93 / 0;
            } else {
                this.f98453.f98443.add(cls);
            }
            return this;
        }

        /* JADX INFO: renamed from: ｋ */
        private e m92731(List<Class> list) {
            int i3 = f98448 + 63;
            f98447 = i3 % 128;
            if (i3 % 2 != 0) {
                this.f98453.f98442 = list;
                return this;
            }
            this.f98453.f98442 = list;
            throw null;
        }

        /* JADX INFO: renamed from: ﾇ */
        private e m92732(int i3) {
            f98448 = (f98447 + 113) % 128;
            this.f98453.f98440 = i3;
            f98448 = (f98447 + 63) % 128;
            return this;
        }

        /* JADX INFO: renamed from: ﾇ */
        private C13199hn m92733() {
            int i3 = (f98448 + 29) % 128;
            f98447 = i3;
            C13199hn c13199hn = this.f98453;
            int i4 = i3 + 1;
            f98448 = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 94 / 0;
            }
            return c13199hn;
        }

        /* JADX INFO: renamed from: ﾇ */
        private static String m92734(String str, int i3) {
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
                                char c5 = (char) (c3 - (((c4 + i5) ^ ((c4 << 4) + f98450)) ^ ((c4 >>> 5) + f98446)));
                                cArr3[1] = c5;
                                cArr3[0] = (char) (c4 - (((c5 >>> 5) + f98451) ^ ((c5 + i5) ^ ((c5 << 4) + f98452))));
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

        /* JADX INFO: renamed from: ﾒ */
        private e m92735(int i3) {
            int i4 = f98447 + 121;
            f98448 = i4 % 128;
            if (i4 % 2 == 0) {
                this.f98453.f98445 = i3;
                return this;
            }
            this.f98453.f98445 = i3;
            throw null;
        }

        /* JADX INFO: renamed from: ﾒ */
        private e m92736(Class cls) {
            int i3 = f98447 + 61;
            f98448 = i3 % 128;
            if (i3 % 2 != 0) {
                this.f98453.f98444 = cls;
                throw null;
            }
            this.f98453.f98444 = cls;
            int i4 = f98448 + 71;
            f98447 = i4 % 128;
            if (i4 % 2 != 0) {
                return this;
            }
            throw null;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:19:0x00b7  */
        /* JADX WARN: Code duplicated, block: B:20:0x00ba  */
        /* JADX WARN: Code duplicated, block: B:45:0x01bf  */
        @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13060cj
        /* JADX INFO: renamed from: ﻛ */
        public final Object mo91210(String str, List<Object> list, InterfaceC13058ch interfaceC13058ch) {
            while (true) {
                byte b3 = 4;
                switch (str.hashCode()) {
                    case -2020212392:
                        if (!str.equals(m92734("⻀栩\u0c52ॢ㏯弱뙟䡃ꭝ摠憐쪦㟳빘垏笠㑯狺蔧郚\uf093㺢", 20 - TextUtils.lastIndexOf("", '0', 0, 0)).intern())) {
                            b3 = -1;
                        } else {
                            b3 = 8;
                        }
                        break;
                    case -600792781:
                        if (!str.equals(m92734("踞덊ڵ\ue1f0俼痦\ueb41흥䀪Ὁ㰕㦋", (ViewConfiguration.getLongPressTimeout() >> 16) + 11).intern())) {
                            b3 = -1;
                        } else {
                            int i3 = f98448 + 107;
                            f98447 = i3 % 128;
                            if (i3 % 2 != 0) {
                                b3 = 3;
                            } else {
                                b3 = 5;
                            }
                        }
                        break;
                    case 94094958:
                        if (!str.equals(m92728(true, "\f\ufff9\ufffb\u0003\u0000", 249 - Drawable.resolveOpacity(0, 0), (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 4, View.resolveSizeAndState(0, 0, 0) + 2).intern())) {
                            b3 = -1;
                        } else {
                            f98447 = (f98448 + 87) % 128;
                            b3 = 10;
                        }
                        break;
                    case 108404047:
                        if (!str.equals(m92734("쫤袮ើ䡔ꫢ笎", 5 - (ViewConfiguration.getScrollBarFadeDuration() >> 16)).intern())) {
                            b3 = -1;
                        } else {
                            b3 = 9;
                        }
                        break;
                    case 132643084:
                        if (!str.equals(m92734("ើ䡔솜얾痎䍁톀\ue2cf៷퐧\uf48e돑璐㳮좮수㏯弱穯۴㰕㦋", 20 - ((byte) KeyEvent.getModifierMetaStateMask())).intern())) {
                            b3 = -1;
                        } else {
                            b3 = 2;
                        }
                        break;
                    case 200590504:
                        if (!str.equals(m92728(false, "\ufffe\f\ufffe\ufffa\u000b￼\u0001\uffdf\b\u000b\uffde\u0011\ufffa￼\r￫\ufffe\r\u000e\u000b\u0007￭\u0012\t", 247 - (ViewConfiguration.getLongPressTimeout() >> 16), 24 - ((Process.getThreadPriority(0) + 20) >> 6), View.MeasureSpec.getMode(0) + 1).intern())) {
                            b3 = -1;
                        } else {
                            f98448 = (f98447 + 11) % 128;
                        }
                        break;
                    case 387034026:
                        if (!str.equals(m92728(true, "\u000b\ufff9\u0004\ufffb\n�\b\r￫\u0006￡\u0000\ufffb\n\ufff9�\u000b\u000b", 248 - TextUtils.indexOf("", "", 0), (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 17, 17 - (ViewConfiguration.getMaximumFlingVelocity() >> 16)).intern())) {
                            b3 = -1;
                        } else {
                            f98448 = (f98447 + BuildConfig.API_LEVEL) % 128;
                            b3 = 7;
                        }
                        break;
                    case 391966482:
                        if (!str.equals(m92728(true, "\u0004\uffff\n￨\uffff\uffff￼\u0000\uffff\u0010\u0007\ufffe\t￤\n\uffef\u000e\r\u0000\u0004\u0001", ExpandableListView.getPackedPositionGroup(0L) + 245, 21 - (ViewConfiguration.getScrollBarSize() >> 8), 6 - MotionEvent.axisFromString("")).intern())) {
                            b3 = -1;
                        } else {
                            int i4 = f98447 + InterfaceC13347c3.d.b.f99513d;
                            f98448 = i4 % 128;
                            if (i4 % 2 == 0) {
                                b3 = 5;
                            } else {
                                b3 = 2;
                            }
                        }
                        break;
                    case 393987200:
                        if (!str.equals(m92728(false, "\r￫\ufffe\r\u000e\u000b\u0007￭\u0012\t\ufffe￭\b\uffdf\u0002\u0007�\f\ufffe", 246 - TextUtils.lastIndexOf("", '0'), Color.argb(0, 0, 0, 0) + 19, 17 - (ViewConfiguration.getTapTimeout() >> 16)).intern())) {
                            b3 = -1;
                        } else {
                            b3 = 0;
                        }
                        break;
                    case 1423210564:
                        if (!str.equals(m92734("⻀栩料ᒮ䀪Ὁ⻳\uf463譁Є潵ﺖ왂\uf76c䴛줛뵅䆏ﾦ㖠\uf093㺢", 21 - Gravity.getAbsoluteGravity(0, 0)).intern())) {
                            b3 = -1;
                        } else {
                            b3 = 6;
                        }
                        break;
                    case 1773646829:
                        if (!str.equals(m92728(false, "\n\ufffb\b\t￪\u000f\u0006\ufffb\t\t\ufffb\n￦\ufff7\b\ufff7\u0003\ufffb", 250 - (KeyEvent.getMaxKeyCode() >> 16), 18 - ((Process.getThreadPriority(0) + 20) >> 6), 9 - (ViewConfiguration.getMaximumFlingVelocity() >> 16)).intern())) {
                            b3 = -1;
                        } else {
                            b3 = 1;
                        }
                        break;
                    default:
                        b3 = -1;
                        break;
                }
                switch (b3) {
                    case 0:
                        return m92736((Class) C13078da.m92277(list, 0, Class.class));
                    case 1:
                        return m92731((List<Class>) C13078da.m92277(list, 0, List.class));
                    case 2:
                        return m92732(((Integer) C13078da.m92277(list, 0, Integer.class)).intValue());
                    case 3:
                        return m92735(((Integer) C13078da.m92277(list, 0, Integer.class)).intValue());
                    case 4:
                        return m92724(((Boolean) C13078da.m92277(list, 0, Boolean.class)).booleanValue());
                    case 5:
                        return m92726(((Integer) C13078da.m92277(list, 0, Integer.class)).intValue());
                    case 6:
                        e eVarM92729 = m92729(((Integer) C13078da.m92277(list, 0, Integer.class)).intValue());
                        f98447 = (f98448 + 41) % 128;
                        return eVarM92729;
                    case 7:
                        return m92727(((Boolean) C13078da.m92277(list, 0, Boolean.class)).booleanValue(), list.size() > 1 ? ((Integer) C13078da.m92277(list, 1, Integer.class)).intValue() : -1);
                    case 8:
                        e eVarM92730 = m92730((Class) C13078da.m92277(list, 0, Class.class));
                        int i5 = f98448 + 35;
                        f98447 = i5 % 128;
                        if (i5 % 2 != 0) {
                            return eVarM92730;
                        }
                        throw null;
                    case 9:
                        return m92725();
                    case 10:
                        return m92733();
                    default:
                        break;
                }
            }
        }
    }

    public C13199hn() {
        mo92661();
    }

    /* JADX INFO: renamed from: ﭸ */
    public final int m92718() {
        return this.f98440;
    }

    /* JADX INFO: renamed from: ﮐ */
    public final List<Class> m92719() {
        return this.f98442;
    }

    /* JADX INFO: renamed from: ﱟ */
    public final boolean m92720() {
        return this.f98441;
    }

    /* JADX INFO: renamed from: ﱡ */
    public final int m92721() {
        return this.f98445;
    }

    /* JADX INFO: renamed from: ﺙ */
    public final List<Class> m92722() {
        return this.f98443;
    }

    /* JADX INFO: renamed from: ﻏ */
    public final Class m92723() {
        return this.f98444;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13193hh
    /* JADX INFO: renamed from: ｋ */
    protected final void mo92661() {
        super.mo92661();
        this.f98444 = null;
        this.f98445 = 0;
        this.f98441 = true;
        this.f98443.clear();
        this.f98442 = null;
        this.f98440 = -1;
    }
}
