package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.widget.ExpandableListView;
import com.json.mediationsdk.IronSource;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.gl */
/* JADX INFO: loaded from: classes9.dex */
public final class C13170gl implements InterfaceC13162gd {

    /* JADX INFO: renamed from: ｋ */
    private static int f98278 = 0;

    /* JADX INFO: renamed from: ﾇ */
    private static long f98279 = 6506438670616270755L;

    /* JADX INFO: renamed from: ﾒ */
    private static int f98280 = 1;

    /* JADX INFO: renamed from: ﻐ */
    private static String m92633(String str, int i3) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13212i.f98522) {
            try {
                char[] cArrM92874 = C13212i.m92874(f98279, cArr, i3);
                C13212i.f98521 = 4;
                while (true) {
                    int i4 = C13212i.f98521;
                    if (i4 < cArrM92874.length) {
                        C13212i.f98520 = i4 - 4;
                        int i5 = C13212i.f98521;
                        cArrM92874[i5] = (char) (((long) (cArrM92874[i5] ^ cArrM92874[i5 % 4])) ^ (((long) C13212i.f98520) * f98279));
                        C13212i.f98521++;
                    } else {
                        str2 = new String(cArrM92874, 4, cArrM92874.length - 4);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﻐ */
    public final String mo92608() {
        f98280 = (f98278 + 13) % 128;
        String strIntern = m92633("ᘃ\uf1c2ᙠ明돊鳡⇴\ue733䣦ޟᅜ숨ꭨꔖ烊捀හ䋠혥ד汖\ue075㗾ꙋ컋致钌磸ℸ㽍宅\u192c莞\udcc7妔믠\ue230綮뼲專䒌ᬨ", -TextUtils.indexOf((CharSequence) "", '0')).intern();
        f98280 = (f98278 + 71) % 128;
        return strIntern;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﻛ */
    public final C13238iz.b mo92609() {
        C13238iz.b bVar = new C13238iz.b(m92633("囷澗嚔\uf85b\ud9e3\uf6cb횏ဈࠞ駛筭㔒\ueb9d㭟᪺鑠䴡\udcbf뱏\uf2f6Ⲩ縱忏兲踮", (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 1).intern(), m92633("機ඞ橨験鴴뉂턻", 1 - Color.argb(0, 0, 0, 0)).intern());
        int i3 = f98278 + 83;
        f98280 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 51 / 0;
        }
        return bVar;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ｋ */
    public final Class mo92610() {
        int i3 = f98280 + 13;
        int i4 = i3 % 128;
        f98278 = i4;
        if (i3 % 2 != 0) {
            throw null;
        }
        int i5 = i4 + 25;
        f98280 = i5 % 128;
        if (i5 % 2 != 0) {
            return IronSource.class;
        }
        throw null;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﾇ */
    public final String mo92611() {
        f98280 = (f98278 + 89) % 128;
        String strIntern = m92633("驭檾騄ﵯ\uf8cdퟤ惑Ꙗ쒒鳾婃荑✖㹠", (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 1).intern();
        int i3 = f98278 + 79;
        f98280 = i3 % 128;
        if (i3 % 2 != 0) {
            return strIntern;
        }
        throw null;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﾒ */
    public final AbstractC13025bb mo92612() {
        C13040bq c13040bq = new C13040bq(m92633("驭檾騄ﵯ\uf8cdퟤ惑Ꙗ쒒鳾婃荑✖㹠", -MotionEvent.axisFromString("")).intern());
        f98280 = (f98278 + 17) % 128;
        return c13040bq;
    }
}
