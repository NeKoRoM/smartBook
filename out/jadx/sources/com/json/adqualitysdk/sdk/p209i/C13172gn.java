package com.json.adqualitysdk.sdk.p209i;

import android.graphics.drawable.Drawable;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.json.InterfaceC13347c3;
import io.presage.Presage;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.gn */
/* JADX INFO: loaded from: classes6.dex */
public final class C13172gn implements InterfaceC13162gd {

    /* JADX INFO: renamed from: ﻐ */
    private static int f98284 = 1;

    /* JADX INFO: renamed from: ｋ */
    private static int f98285 = 0;

    /* JADX INFO: renamed from: ﾒ */
    private static int f98286 = 162;

    /* JADX INFO: renamed from: ﻛ */
    private static String m92635(boolean z2, String str, int i3, int i4, int i5) {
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
                    cArr2[i7] = (char) (cArr2[i7] - f98286);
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
        int pressedStateDuration;
        boolean z2;
        int i3;
        int iNormalizeMetaState;
        int i4 = f98284 + 35;
        f98285 = i4 % 128;
        if (i4 % 2 != 0) {
            pressedStateDuration = 5488 - (ViewConfiguration.getPressedStateDuration() * 42);
            z2 = true;
            i3 = InterfaceC13347c3.d.b.f99518i >> (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1));
            iNormalizeMetaState = 70 >>> KeyEvent.normalizeMetaState(1);
        } else {
            pressedStateDuration = 259 - (ViewConfiguration.getPressedStateDuration() >> 16);
            z2 = false;
            i3 = 19 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1));
            iNormalizeMetaState = 7 - KeyEvent.normalizeMetaState(0);
        }
        return m92635(z2, "\uffef\u0011\u0004\u0012\u0000\u0006\u0004\b\u000eￍ\u000f\u0011\u0004\u0012\u0000\u0006\u0004ￍ", pressedStateDuration, i3, iNormalizeMetaState).intern();
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﻛ */
    public final C13238iz.b mo92609() {
        C13238iz.b bVar = new C13238iz.b(m92635(true, "\t\b\u0005\n\ufff9\ufffb\u0004\u0004\u0005\ufff9\u000f\b\u000b�\u0005ￅ", 269 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), Drawable.resolveOpacity(0, 0) + 16, ExpandableListView.getPackedPositionGroup(0L) + 10).intern(), m92635(false, "\u0006�\uffff", Process.getGidForName("") + 212, 3 - (ViewConfiguration.getWindowTouchSlop() >> 8), 3 - ExpandableListView.getPackedPositionType(0L)).intern());
        f98285 = (f98284 + 95) % 128;
        return bVar;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ｋ */
    public final Class mo92610() {
        int i3 = (f98284 + 45) % 128;
        f98285 = i3;
        int i4 = i3 + 75;
        f98284 = i4 % 128;
        if (i4 % 2 != 0) {
            return Presage.class;
        }
        throw null;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﾇ */
    public final String mo92611() {
        f98284 = (f98285 + 41) % 128;
        String strIntern = m92635(false, "\ufff6\u0004\u0001\b\ufffe", 274 - TextUtils.lastIndexOf("", '0'), 4 - ExpandableListView.getPackedPositionChild(0L), 4 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))).intern();
        int i3 = f98284 + 95;
        f98285 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 67 / 0;
        }
        return strIntern;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﾒ */
    public final AbstractC13025bb mo92612() {
        C13046bw c13046bw = new C13046bw(m92635(false, "\ufff6\u0004\u0001\b\ufffe", 275 - ExpandableListView.getPackedPositionType(0L), 5 - TextUtils.getOffsetAfter("", 0), 4 - (ViewConfiguration.getWindowTouchSlop() >> 8)).intern());
        f98285 = (f98284 + 97) % 128;
        return c13046bw;
    }
}
