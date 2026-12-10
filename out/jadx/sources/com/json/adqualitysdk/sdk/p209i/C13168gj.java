package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.inmobi.sdk.InMobiSdk;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.gj */
/* JADX INFO: loaded from: classes7.dex */
public final class C13168gj implements InterfaceC13162gd {

    /* JADX INFO: renamed from: ﻐ */
    private static int f98271 = 1;

    /* JADX INFO: renamed from: ﾇ */
    private static long f98272 = -2830724977121250761L;

    /* JADX INFO: renamed from: ﾒ */
    private static int f98273;

    /* JADX INFO: renamed from: ﾒ */
    private static String m92631(String str, int i3) {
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
                        cArr2[i4] = (char) (((long) (cArr[i4] ^ (C13131f.f98116 * i4))) ^ f98272);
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

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﻐ */
    public final String mo92608() {
        int i3 = f98271 + 101;
        f98273 = i3 % 128;
        return m92631("뉔ｗ⡄唴虢㌒簀ꤱ\uda2dߙ낏\ufde1⻧実蓋㆟抩꾅\ud956ੈ띲\ue05fⴙ帅", i3 % 2 != 0 ? (ViewConfiguration.getScrollBarSize() >>> 68) * 12206 : 19727 - (ViewConfiguration.getScrollBarSize() >> 8)).intern();
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﻛ */
    public final C13238iz.b mo92609() {
        C13238iz.b bVar = new C13238iz.b(m92631("뉔\ud961搫\uf3f2Ặꩉㄕ峗\ueb8d睅舢⤭듵쎿潆拓ǎ", (-16749767) - Color.rgb(0, 0, 0)).intern(), m92631("눀呺绁", 58979 - Color.blue(0)).intern());
        f98271 = (f98273 + 77) % 128;
        return bVar;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ｋ */
    public final Class mo92610() {
        int i3 = f98273 + 59;
        f98271 = i3 % 128;
        if (i3 % 2 != 0) {
            return InMobiSdk.class;
        }
        int i4 = 21 / 0;
        return InMobiSdk.class;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﾇ */
    public final String mo92611() {
        f98273 = (f98271 + 29) % 128;
        String strIntern = m92631("뉞\ud898柘\uf21bᥑꞛ", (ViewConfiguration.getJumpTapTimeout() >> 16) + 27329).intern();
        f98271 = (f98273 + 63) % 128;
        return strIntern;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﾒ */
    public final AbstractC13025bb mo92612() {
        C13038bo c13038bo = new C13038bo(m92631("뉞\ud898柘\uf21bᥑꞛ", 27329 - ExpandableListView.getPackedPositionGroup(0L)).intern());
        int i3 = f98273 + 125;
        f98271 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 54 / 0;
        }
        return c13038bo;
    }
}
