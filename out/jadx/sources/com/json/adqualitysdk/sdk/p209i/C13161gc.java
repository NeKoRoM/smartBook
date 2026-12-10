package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.applovin.sdk.AppLovinSdk;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.gc */
/* JADX INFO: loaded from: classes10.dex */
public final class C13161gc implements InterfaceC13162gd {

    /* JADX INFO: renamed from: ﻐ */
    private static int f98242 = 0;

    /* JADX INFO: renamed from: ﻛ */
    private static int f98243 = 151;

    /* JADX INFO: renamed from: ﾒ */
    private static int f98244 = 1;

    /* JADX INFO: renamed from: ｋ */
    private static String m92624(boolean z2, String str, int i3, int i4, int i5) {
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
                    cArr2[i7] = (char) (cArr2[i7] - f98243);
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
        int i3 = f98244 + 91;
        f98242 = i3 % 128;
        String strIntern = (i3 % 2 != 0 ? m92624(true, "\u0011\u0002\tￌ\uffdf\u000e\u000e￪\r\u0014\u0007\f\ufff1\u0002\t\u0001\r\u000bￌ\uffff\u000e\u000e\n\r\u0014\u0007\fￌ", 4917 >>> Color.red(1), 89 >>> ((Process.getThreadPriority(0) * 75) >> 98), 10 >>> (ViewConfiguration.getFadingEdgeLength() >> 54)) : m92624(false, "\u0011\u0002\tￌ\uffdf\u000e\u000e￪\r\u0014\u0007\f\ufff1\u0002\t\u0001\r\u000bￌ\uffff\u000e\u000e\n\r\u0014\u0007\fￌ", Color.red(0) + 249, ((Process.getThreadPriority(0) + 20) >> 6) + 28, 15 - (ViewConfiguration.getFadingEdgeLength() >> 16))).intern();
        int i4 = f98242 + 15;
        f98244 = i4 % 128;
        if (i4 % 2 != 0) {
            return strIntern;
        }
        throw null;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﻛ */
    public final C13238iz.b mo92609() {
        C13238iz.b bVar = new C13238iz.b(m92624(false, "\r\u0000\u0005\ufffa\u0006\u0005\u0005￼\ufffa\u000b\u0006\t\nￆ\ufff8\u0007\u0007\u0003\u0006", TextUtils.indexOf("", "", 0, 0) + 256, 19 - Drawable.resolveOpacity(0, 0), 2 - Process.getGidForName("")).intern(), m92624(false, "�\uffff\u0006", 200 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), View.getDefaultSize(0, 0) + 3, KeyEvent.normalizeMetaState(0) + 2).intern());
        f98242 = (f98244 + 59) % 128;
        return bVar;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ｋ */
    public final Class mo92610() {
        f98244 = (f98242 + 85) % 128;
        return AppLovinSdk.class;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﾇ */
    public final String mo92611() {
        f98244 = (f98242 + 55) % 128;
        String strIntern = m92624(true, "\u0003\ufff4\u0001￼\t\u0002\uffff\u0003", (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 260, 8 - TextUtils.indexOf("", ""), 1 - TextUtils.lastIndexOf("", '0', 0, 0)).intern();
        f98244 = (f98242 + 121) % 128;
        return strIntern;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﾒ */
    public final AbstractC13025bb mo92612() {
        C13031bh c13031bh = new C13031bh(m92624(true, "\u0003\ufff4\u0001￼\t\u0002\uffff\u0003", 260 - View.resolveSize(0, 0), ExpandableListView.getPackedPositionGroup(0L) + 8, (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 2).intern());
        int i3 = f98242 + 121;
        f98244 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 88 / 0;
        }
        return c13031bh;
    }
}
