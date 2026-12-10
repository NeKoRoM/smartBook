package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import com.json.InterfaceC13347c3;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.aw */
/* JADX INFO: loaded from: classes8.dex */
public final class C13019aw extends AbstractC13011ao.AnonymousClass1 {

    /* JADX INFO: renamed from: ﻛ */
    private static int f96731 = 183;

    /* JADX INFO: renamed from: ｋ */
    private static int f96732 = 0;

    /* JADX INFO: renamed from: ﾒ */
    private static int f96733 = 1;

    public C13019aw(C13012ap c13012ap) {
        m90992(c13012ap);
    }

    /* JADX INFO: renamed from: ﾇ */
    private static String m91140(boolean z2, String str, int i3, int i4, int i5) {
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
                    cArr2[i7] = (char) (cArr2[i7] - f96731);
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

    /* JADX INFO: renamed from: ﮐ */
    public final boolean m91141() {
        JSONObject jSONObjectM90990;
        String strM91140;
        int i3 = f96733 + InterfaceC13347c3.d.b.f99518i;
        f96732 = i3 % 128;
        if (i3 % 2 != 0) {
            jSONObjectM90990 = m90990();
            strM91140 = m91140(true, "\ufffa\ufffa\u000e\ufffe", (ViewConfiguration.getKeyRepeatTimeout() / 59) * 426, 4 >>> View.combineMeasuredStates(0, 1), 4 >> TextUtils.indexOf((CharSequence) "", ';'));
        } else {
            jSONObjectM90990 = m90990();
            strM91140 = m91140(true, "\ufffa\ufffa\u000e\ufffe", 288 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), 4 - View.combineMeasuredStates(0, 0), 3 - TextUtils.indexOf((CharSequence) "", '0'));
        }
        return jSONObjectM90990.optBoolean(strM91140.intern(), true);
    }

    /* JADX INFO: renamed from: ﻐ */
    public final List<String> m91142() {
        int i3 = f96732 + 85;
        f96733 = i3 % 128;
        if (i3 % 2 != 0) {
            return m90989().m91029();
        }
        m90989().m91029();
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ */
    public final List<String> m91143() {
        List<String> listM91028;
        int i3 = f96733 + 105;
        f96732 = i3 % 128;
        if (i3 % 2 != 0) {
            listM91028 = m90989().m91028();
            int i4 = 21 / 0;
        } else {
            listM91028 = m90989().m91028();
        }
        f96732 = (f96733 + 29) % 128;
        return listM91028;
    }

    /* JADX INFO: renamed from: ｋ */
    public final int m91144() {
        int i3 = f96733 + 121;
        f96732 = i3 % 128;
        if (i3 % 2 != 0) {
            m90989().m91031();
            throw null;
        }
        int iM91031 = m90989().m91031();
        f96732 = (f96733 + 23) % 128;
        return iM91031;
    }

    /* JADX INFO: renamed from: ﾇ */
    public final int m91145() {
        int i3 = f96732 + 107;
        f96733 = i3 % 128;
        if (i3 % 2 != 0) {
            return m90989().m91027();
        }
        m90989().m91027();
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ */
    public final boolean m91146() {
        f96733 = (f96732 + 13) % 128;
        boolean zOptBoolean = m90990().optBoolean(m91140(true, "\n\ufffa\ufff6\t", Color.alpha(0) + 292, (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 3, AndroidCharacter.getMirror('0') - '.').intern(), true);
        f96733 = (f96732 + 93) % 128;
        return zOptBoolean;
    }
}
