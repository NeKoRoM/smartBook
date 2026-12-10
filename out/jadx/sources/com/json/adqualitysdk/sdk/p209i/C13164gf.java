package com.json.adqualitysdk.sdk.p209i;

import android.os.Process;
import android.text.TextUtils;
import android.view.ViewConfiguration;
import com.five_corp.ad.FiveAd;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.gf */
/* JADX INFO: loaded from: classes11.dex */
public final class C13164gf implements InterfaceC13162gd {

    /* JADX INFO: renamed from: ﱟ */
    private static int f98249 = 1;

    /* JADX INFO: renamed from: ﻐ */
    private static char f98250 = 37739;

    /* JADX INFO: renamed from: ﻛ */
    private static char f98251 = 29926;

    /* JADX INFO: renamed from: ｋ */
    private static int f98252 = 0;

    /* JADX INFO: renamed from: ﾇ */
    private static char f98253 = 16150;

    /* JADX INFO: renamed from: ﾒ */
    private static char f98254 = 64249;

    /* JADX INFO: renamed from: ﾒ */
    private static String m92626(String str, int i3) {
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
                            char c5 = (char) (c3 - (((c4 + i5) ^ ((c4 << 4) + f98253)) ^ ((c4 >>> 5) + f98251)));
                            cArr3[1] = c5;
                            cArr3[0] = (char) (c4 - (((c5 >>> 5) + f98254) ^ ((c5 + i5) ^ ((c5 << 4) + f98250))));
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

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﻐ */
    public final String mo92608() {
        f98249 = (f98252 + 97) % 128;
        String strIntern = m92626("郺\ud97b✺ꑁ콆传∾魢ᢊ㾷疰薱\ueeab嫮\u0bbb嘗⛂ჶ㟋難뷷\ue149龼뒨", 23 - (Process.myTid() >> 22)).intern();
        int i3 = f98249 + 41;
        f98252 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 49 / 0;
        }
        return strIntern;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﻛ */
    public final C13238iz.b mo92609() {
        C13238iz.b bVar = new C13238iz.b(m92626("郺\ud97b藶퇶⚧\uaafcＮ㊑䐣ᔽ蔵䃃㟋難牕ࠋ龼뒨", 16 - TextUtils.indexOf((CharSequence) "", '0', 0)).intern(), m92626("黨傻惭ാ", 3 - (ViewConfiguration.getScrollDefaultDelay() >> 16)).intern());
        f98252 = (f98249 + 41) % 128;
        return bVar;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ｋ */
    public final Class mo92610() {
        Class<FiveAd> cls;
        int i3 = f98252 + 69;
        int i4 = i3 % 128;
        f98249 = i4;
        if (i3 % 2 == 0) {
            cls = FiveAd.class;
            int i5 = 98 / 0;
        } else {
            cls = FiveAd.class;
        }
        f98252 = (i4 + 53) % 128;
        return cls;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﾇ */
    public final String mo92611() {
        f98249 = (f98252 + 49) % 128;
        String strIntern = m92626("콆传∾魢\u0bbb嘗", 6 - (ViewConfiguration.getTapTimeout() >> 16)).intern();
        f98249 = (f98252 + 9) % 128;
        return strIntern;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﾒ */
    public final AbstractC13025bb mo92612() {
        C13039bp c13039bp = new C13039bp(m92626("콆传∾魢\u0bbb嘗", 5 - Process.getGidForName("")).intern());
        f98249 = (f98252 + 35) % 128;
        return c13039bp;
    }
}
