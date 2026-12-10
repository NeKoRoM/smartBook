package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.os.Process;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.dk */
/* JADX INFO: loaded from: classes12.dex */
public final class C13088dk {

    /* JADX INFO: renamed from: ﺙ */
    private static int f97880 = 1;

    /* JADX INFO: renamed from: ｋ */
    private static int f97881 = 40;

    /* JADX INFO: renamed from: ﾇ */
    private static int f97882;

    /* JADX INFO: renamed from: ﻐ */
    private boolean f97883;

    /* JADX INFO: renamed from: ﻛ */
    private boolean f97884;

    /* JADX INFO: renamed from: ﾒ */
    private String f97885;

    public C13088dk(JSONObject jSONObject) {
        this.f97884 = jSONObject.optBoolean(m92431(true, "\ufffb\u0007\ufffe\ufffb\uffff\f\u0002￮\b\u0003", (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 142, 10 - (ViewConfiguration.getFadingEdgeLength() >> 16), 3 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))).intern());
        this.f97883 = jSONObject.optBoolean(m92431(true, "\ufffb\uffe7\f\uffff\u000e\u0000\ufffb\b\u0003", KeyEvent.keyCodeFromString("") + 142, 8 - TextUtils.indexOf((CharSequence) "", '0'), View.combineMeasuredStates(0, 0) + 7).intern());
        this.f97885 = C13096ds.m92512(jSONObject.optString(m92431(false, "\ufffe\u0005\ufffa\u0003\ufffb\n", (ViewConfiguration.getWindowTouchSlop() >> 8) + 146, Color.rgb(0, 0, 0) + 16777222, '3' - AndroidCharacter.getMirror('0')).intern()));
    }

    /* JADX INFO: renamed from: ﻐ */
    private static String m92431(boolean z2, String str, int i3, int i4, int i5) {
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
                    cArr2[i7] = (char) (cArr2[i7] - f97881);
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

    /* JADX INFO: renamed from: ﻐ */
    public final boolean m92432() {
        int i3 = f97880 + 81;
        f97882 = i3 % 128;
        if (i3 % 2 == 0) {
            return this.f97884;
        }
        int i4 = 79 / 0;
        return this.f97884;
    }

    /* JADX INFO: renamed from: ｋ */
    public final boolean m92433() {
        int i3 = (f97882 + 95) % 128;
        f97880 = i3;
        boolean z2 = this.f97883;
        f97882 = (i3 + 17) % 128;
        return z2;
    }

    /* JADX INFO: renamed from: ﾇ */
    public final String m92434() {
        int i3 = f97880;
        String str = this.f97885;
        int i4 = i3 + 15;
        f97882 = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }
}
