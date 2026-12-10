package com.json.adqualitysdk.sdk.p209i;

import android.graphics.drawable.Drawable;
import android.os.Process;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.json.InterfaceC13347c3;
import java.util.Arrays;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ah */
/* JADX INFO: loaded from: classes2.dex */
public final class C13004ah implements Comparable<C13004ah> {

    /* JADX INFO: renamed from: ﻐ */
    private static int f96424 = 0;

    /* JADX INFO: renamed from: ﾇ */
    private static int f96425 = 1;

    /* JADX INFO: renamed from: ﾒ */
    private static int f96426 = 66;

    /* JADX INFO: renamed from: ｋ */
    private C13234iv f96427;

    public C13004ah(C13234iv c13234iv) {
        this.f96427 = c13234iv;
    }

    /* JADX INFO: renamed from: ﱟ */
    private long m90899() {
        f96424 = (f96425 + 11) % 128;
        long jOptInt = m90906().optInt(m90904(false, "\u0005￼", 172 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), 1 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 2).intern());
        int i3 = f96424 + 21;
        f96425 = i3 % 128;
        if (i3 % 2 != 0) {
            return jOptInt;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﱡ */
    private String m90900() {
        f96425 = (f96424 + 51) % 128;
        String strM92951 = this.f96427.m92951();
        f96425 = (f96424 + 53) % 128;
        return strM92951;
    }

    /* JADX INFO: renamed from: ﺙ */
    private long m90901() {
        f96425 = (f96424 + 21) % 128;
        long jOptLong = m90906().optLong(m90904(false, "\u0001\u0000", (ViewConfiguration.getWindowTouchSlop() >> 8) + 181, 2 - (KeyEvent.getMaxKeyCode() >> 16), 2 - TextUtils.indexOf("", "", 0, 0)).intern());
        f96425 = (f96424 + 41) % 128;
        return jOptLong;
    }

    /* JADX INFO: renamed from: ﻐ */
    private int m90902(C13004ah c13004ah) {
        long jM90901;
        long jM90902;
        int i3 = f96424 + 99;
        f96425 = i3 % 128;
        if (i3 % 2 == 0) {
            jM90901 = m90901();
            jM90902 = c13004ah.m90901();
            int i4 = 7 / 0;
            if (jM90901 < jM90902) {
                return -1;
            }
        } else {
            jM90901 = m90901();
            jM90902 = c13004ah.m90901();
            if (jM90901 < jM90902) {
                return -1;
            }
        }
        if (jM90901 != jM90902) {
            return 1;
        }
        int i5 = f96424 + 35;
        f96425 = i5 % 128;
        if (i5 % 2 != 0) {
            return m90903(c13004ah);
        }
        m90903(c13004ah);
        throw null;
    }

    /* JADX INFO: renamed from: ｋ */
    private int m90903(C13004ah c13004ah) {
        f96425 = (f96424 + 15) % 128;
        long jM90899 = m90899();
        long jM908910 = c13004ah.m90899();
        if (jM90899 < jM908910) {
            f96425 = (f96424 + 93) % 128;
            return -1;
        }
        if (jM90899 != jM908910) {
            return 1;
        }
        f96425 = (f96424 + 25) % 128;
        return 0;
    }

    /* JADX INFO: renamed from: ｋ */
    private static String m90904(boolean z2, String str, int i3, int i4, int i5) {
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
                    cArr2[i7] = (char) (cArr2[i7] - f96426);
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
    private static List<String> m90905() {
        int i3 = f96425 + InterfaceC13347c3.d.b.f99513d;
        f96424 = i3 % 128;
        if (i3 % 2 == 0) {
            return Arrays.asList(C13223ik.f98600);
        }
        String[] strArr = new String[0];
        strArr[0] = C13223ik.f98600;
        return Arrays.asList(strArr);
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(C13004ah c13004ah) {
        int i3 = f96424 + 17;
        f96425 = i3 % 128;
        C13004ah c13004ah2 = c13004ah;
        if (i3 % 2 == 0) {
            m90902(c13004ah2);
            throw null;
        }
        int iM90902 = m90902(c13004ah2);
        int i4 = f96424 + 63;
        f96425 = i4 % 128;
        if (i4 % 2 != 0) {
            return iM90902;
        }
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            int i3 = f96424 + 79;
            f96425 = i3 % 128;
            if (i3 % 2 == 0) {
                obj.getClass();
                throw null;
            }
            if (C13004ah.class == obj.getClass()) {
                return m90900().equals(((C13004ah) obj).m90900());
            }
        }
        int i4 = f96425 + 95;
        f96424 = i4 % 128;
        if (i4 % 2 == 0) {
            return false;
        }
        throw null;
    }

    public final int hashCode() {
        if (m90906() == null) {
            f96424 = (f96425 + 11) % 128;
            return 0;
        }
        int iHashCode = m90906().hashCode();
        int i3 = f96425 + 67;
        f96424 = i3 % 128;
        if (i3 % 2 == 0) {
            return iHashCode;
        }
        throw null;
    }

    public final String toString() {
        f96425 = (f96424 + 81) % 128;
        String string = m90906().toString();
        int i3 = f96424 + 23;
        f96425 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 5 / 0;
        }
        return string;
    }

    /* JADX INFO: renamed from: ﻐ */
    public final synchronized JSONObject m90906() {
        JSONObject jSONObjectM92949;
        f96424 = (f96425 + 99) % 128;
        jSONObjectM92949 = this.f96427.m92949();
        f96424 = (f96425 + 33) % 128;
        return jSONObjectM92949;
    }

    /* JADX INFO: renamed from: ﻐ */
    public final void m90907(String str) {
        f96424 = (f96425 + 5) % 128;
        try {
            m90906().put(m90904(false, "\ufffe\ufff9\n", Drawable.resolveOpacity(0, 0) + 173, 1 - MotionEvent.axisFromString(""), (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 4).intern(), str);
            f96424 = (f96425 + 65) % 128;
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: ﻛ */
    public final String m90908() {
        JSONObject jSONObjectM90906;
        String strM90904;
        int i3 = f96425 + 43;
        f96424 = i3 % 128;
        if (i3 % 2 != 0) {
            jSONObjectM90906 = m90906();
            strM90904 = m90904(false, "\ufffe\ufff9\n", 1091 << (KeyEvent.getMaxKeyCode() % 87), 2 / (ViewConfiguration.getScrollDefaultDelay() >> 12), 5 >> TextUtils.indexOf((CharSequence) "", 'F'));
        } else {
            jSONObjectM90906 = m90906();
            strM90904 = m90904(false, "\ufffe\ufff9\n", 173 - (KeyEvent.getMaxKeyCode() >> 16), (ViewConfiguration.getScrollDefaultDelay() >> 16) + 2, 2 - TextUtils.indexOf((CharSequence) "", '0'));
        }
        return jSONObjectM90906.optString(strM90904.intern(), null);
    }

    /* JADX INFO: renamed from: ｋ */
    public final String m90909() {
        JSONObject jSONObjectM90906;
        String strM90904;
        int i3 = f96424 + 37;
        f96425 = i3 % 128;
        if (i3 % 2 == 0) {
            jSONObjectM90906 = m90906();
            strM90904 = m90904(false, "\ufffb\u0002\u0004\u0000", 24451 / View.getDefaultSize(0, 1), 5 >> TextUtils.indexOf((CharSequence) "", (char) 23), 2 - (Process.myTid() * 33));
        } else {
            jSONObjectM90906 = m90906();
            strM90904 = m90904(false, "\ufffb\u0002\u0004\u0000", 174 - View.getDefaultSize(0, 0), TextUtils.indexOf((CharSequence) "", '0') + 3, (Process.myTid() >> 22) + 4);
        }
        String strOptString = jSONObjectM90906.optString(strM90904.intern());
        f96424 = (f96425 + 27) % 128;
        return strOptString;
    }

    /* JADX INFO: renamed from: ﾇ */
    public final synchronized void m90910(int i3) {
        try {
            f96424 = (f96425 + 23) % 128;
            if (this.f96427.m92949() != null) {
                int i4 = f96424 + 3;
                f96425 = i4 % 128;
                if (i4 % 2 == 0) {
                    C13263jx.m93202(this.f96427.m92949(), i3, m90905());
                    throw null;
                }
                C13263jx.m93202(this.f96427.m92949(), i3, m90905());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: ﾒ */
    public final C13234iv m90911() {
        int i3 = (f96424 + 95) % 128;
        f96425 = i3;
        C13234iv c13234iv = this.f96427;
        f96424 = (i3 + InterfaceC13347c3.d.b.f99513d) % 128;
        return c13234iv;
    }
}
