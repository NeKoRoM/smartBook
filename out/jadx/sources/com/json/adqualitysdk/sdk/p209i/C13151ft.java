package com.json.adqualitysdk.sdk.p209i;

import android.graphics.drawable.Drawable;
import android.os.Process;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.json.adqualitysdk.sdk.IronSourceAdQuality;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ft */
/* JADX INFO: loaded from: classes9.dex */
public final class C13151ft implements InterfaceC13162gd {

    /* JADX INFO: renamed from: ﻐ */
    private static int f98187 = 1;

    /* JADX INFO: renamed from: ﻛ */
    private static int f98188 = 0;

    /* JADX INFO: renamed from: ﾒ */
    private static int f98189 = 50;

    /* JADX INFO: renamed from: ﻛ */
    private static String m92607(boolean z2, String str, int i3, int i4, int i5) {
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
                    cArr2[i7] = (char) (cArr2[i7] - f98189);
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

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﻐ */
    public final String mo92608() {
        f98187 = (f98188 + 1) % 128;
        String strIntern = m92607(false, "\uffff\f\u0010￼\u0007\u0004\u000f\u0014\u000e\uffff\u0006\uffc9\u000e\uffff\u0006\uffc9￤\r\n\t￮\n\u0010\r\ufffe\u0000ￜ\uffff￬\u0010￼\u0007\u0004\u000f\u0014\ufffe\n\b\uffc9\u0004\r\n\t\u000e\n\u0010\r\ufffe\u0000\uffc9￼", (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 151, 51 - (ViewConfiguration.getScrollDefaultDelay() >> 16), 35 - (ViewConfiguration.getScrollDefaultDelay() >> 16)).intern();
        int i3 = f98188 + 77;
        f98187 = i3 % 128;
        if (i3 % 2 != 0) {
            return strIntern;
        }
        throw null;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﻛ */
    public final C13238iz.b mo92609() {
        C13238iz.b bVar = new C13238iz.b(m92607(true, "\ufffb￼\t\ufff8\uffff\n\u0010\u000b\u0000\u0003\ufff8\f\b\ufffb\ufff8ￆ\n\t\u0006\u000b\ufffa￼\u0005\u0005\u0006\ufffa", 154 - Process.getGidForName(""), 25 - MotionEvent.axisFromString(""), 26 - Drawable.resolveOpacity(0, 0)).intern(), m92607(false, "\u0006�\uffff", 99 - View.resolveSize(0, 0), View.resolveSizeAndState(0, 0, 0) + 3, (KeyEvent.getMaxKeyCode() >> 16) + 3).intern());
        int i3 = f98188 + 53;
        f98187 = i3 % 128;
        if (i3 % 2 != 0) {
            return bVar;
        }
        throw null;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ｋ */
    public final Class mo92610() {
        int i3 = f98187 + 81;
        int i4 = i3 % 128;
        f98188 = i4;
        if (i3 % 2 != 0) {
            throw null;
        }
        int i5 = i4 + 93;
        f98187 = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 3 / 0;
        }
        return IronSourceAdQuality.class;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﾇ */
    public final String mo92611() {
        f98188 = (f98187 + 5) % 128;
        String strIntern = m92607(true, "\n\u0006\ufff9\ufff6\ufff9\ufffa\u0007\ufff6�\b\u000e\t\ufffe\u0001\ufff6", (ViewConfiguration.getWindowTouchSlop() >> 8) + 157, View.getDefaultSize(0, 0) + 15, MotionEvent.axisFromString("") + 5).intern();
        f98188 = (f98187 + 29) % 128;
        return strIntern;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﾒ */
    public final AbstractC13025bb mo92612() {
        C13028be c13028be = new C13028be(m92607(true, "\n\u0006\ufff9\ufff6\ufff9\ufffa\u0007\ufff6�\b\u000e\t\ufffe\u0001\ufff6", 157 - KeyEvent.normalizeMetaState(0), View.resolveSizeAndState(0, 0, 0) + 15, (KeyEvent.getMaxKeyCode() >> 16) + 4).intern());
        int i3 = f98188 + 31;
        f98187 = i3 % 128;
        if (i3 % 2 != 0) {
            return c13028be;
        }
        throw null;
    }
}
