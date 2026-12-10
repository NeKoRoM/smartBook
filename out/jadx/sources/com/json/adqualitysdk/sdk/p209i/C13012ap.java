package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.media.AudioTrack;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import io.appmetrica.analytics.BuildConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ap */
/* JADX INFO: loaded from: classes8.dex */
public final class C13012ap {

    /* JADX INFO: renamed from: ﭴ */
    private static int f96539 = 1;

    /* JADX INFO: renamed from: ﮌ */
    private static int f96540 = 0;

    /* JADX INFO: renamed from: ﮐ */
    private static char f96541 = 43344;

    /* JADX INFO: renamed from: ﱟ */
    private static char f96542 = 63712;

    /* JADX INFO: renamed from: ﱡ */
    private static char f96543 = 11220;

    /* JADX INFO: renamed from: ﺙ */
    private static char f96544 = 34664;

    /* JADX INFO: renamed from: ﻏ */
    private static int[] f96545 = {-844513814, -313718617, 23065764, 614345291, 364712638, -1741319442, -727558737, 1477788180, 1386387079, 1759751369, 3464670, -2110795327, -2107235644, -652814712, 224721279, -1018681781, 1193277100, -845170400};

    /* JADX INFO: renamed from: ﻐ */
    private JSONObject f96546;

    /* JADX INFO: renamed from: ﻛ */
    private final List<String> f96547;

    /* JADX INFO: renamed from: ｋ */
    private JSONObject f96548;

    /* JADX INFO: renamed from: ﾇ */
    private final List<String> f96549 = Arrays.asList(m91021("뇠엟鸃裫ﴸ穥\uf497턙ϯ᪕鶙ᜯ\ued8a빾緑剈爤뜓戢\u0c76", 19 - TextUtils.lastIndexOf("", '0')).intern(), m91021("ﴸ穥\uf497턙ϯ᪕鶙ᜯ\ued8a빾㖮擱쟡䑆汲\uf5f6", (ViewConfiguration.getEdgeSlop() >> 16) + 15).intern(), "");

    /* JADX INFO: renamed from: ﾒ */
    private final List<String> f96550 = new ArrayList();

    C13012ap() {
        List<String> listAsList = Arrays.asList(m91021("뇠엟鸃裫\ue803ԭ儆䩍圌䞳띰戞ᚯ䀻꒥氐줍鳩龄뙊䙆\u13f7瀛\ue8b3樫꛶㮥\ue0afᭇረ\uefc1柳欛ﱉ쟡䑆郖唪", KeyEvent.normalizeMetaState(0) + 37).intern(), m91021("뇠엟鸃裫\ue803ԭ儆䩍圌䞳橤곉ဪ\uf884띰戞ᚯ䀻꒥氐줍鳩龄뙊䙆\u13f7瀛\ue8b3樫꛶㮥\ue0afᭇረ\uefc1柳欛ﱉ쟡䑆郖唪", 41 - TextUtils.getCapsMode("", 0, 0)).intern(), m91022(new int[]{-576630018, -195477706, -1262167508, 1204285044, 808718001, -880348144, 1898290234, -2140879621, 1214472512, -2038053182, -1468849349, 2095530877, -1900799776, 1258547947, 1952771497, 1821184154, 618924234, 139815414, -910235492, -1275363730, 723779274, 898768931}, 44 - View.getDefaultSize(0, 0)).intern(), m91021("㝚䟡⳧\uec40\uf71b鴻䖜堫퍘\uf295ꨶ泽꿭ᅬ拎\ud916\uf6c3怘쟡䑆潉ꉏ⽌燠濛蟒䙆\u13f7꿭ᅬ拎\ud916\uf6c3怘쟡䑆潉ꉏ\uebed璒\uefc1柳欛ﱉ쟡䑆郖唪", 47 - TextUtils.indexOf("", "", 0, 0)).intern());
        this.f96547 = listAsList;
        m91021("\ue1cf坩蒥⦾", 3 - KeyEvent.normalizeMetaState(0)).intern();
        m91021("\ue1cf坩ﱟ釧", 4 - (ViewConfiguration.getDoubleTapTimeout() >> 16)).intern();
        m91022(new int[]{-1291279382, 1879286855}, 2 - TextUtils.lastIndexOf("", '0', 0, 0)).intern();
        m91021("涝\uf519ﱟ釧", 4 - TextUtils.getCapsMode("", 0, 0)).intern();
        m91022(new int[]{-1493264864, -832106849}, (ViewConfiguration.getTapTimeout() >> 16) + 3).intern();
        m91022(new int[]{-1566583150, 778600949}, ExpandableListView.getPackedPositionGroup(0L) + 3).intern();
        m91022(new int[]{1919248646, -1299252823}, (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 3).intern();
        this.f96546 = new JSONObject();
        this.f96548 = new JSONObject();
        try {
            Iterator<String> it = listAsList.iterator();
            while (it.hasNext()) {
                this.f96548.put(it.next(), m91021("\uee4aꊭ", (ViewConfiguration.getTouchSlop() >> 8) + 2).intern());
            }
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: ｋ */
    static /* synthetic */ void m91019(C13012ap c13012ap, String str) {
        f96540 = (f96539 + 21) % 128;
        c13012ap.m91020(str);
        f96539 = (f96540 + 31) % 128;
    }

    /* JADX INFO: renamed from: ｋ */
    private void m91020(String str) {
        f96540 = (f96539 + 63) % 128;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            this.f96546 = new JSONObject(str);
            f96539 = (f96540 + 63) % 128;
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: ﾒ */
    private static String m91021(String str, int i3) {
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
                            char c5 = (char) (c3 - (((c4 + i5) ^ ((c4 << 4) + f96541)) ^ ((c4 >>> 5) + f96543)));
                            cArr3[1] = c5;
                            cArr3[0] = (char) (c4 - (((c5 >>> 5) + f96542) ^ ((c5 + i5) ^ ((c5 << 4) + f96544))));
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
    private static String m91022(int[] iArr, int i3) {
        String str;
        synchronized (C13104e.f98024) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[iArr.length << 1];
                int[] iArr2 = (int[]) f96545.clone();
                C13104e.f98023 = 0;
                while (true) {
                    int i4 = C13104e.f98023;
                    if (i4 < iArr.length) {
                        int i5 = iArr[i4];
                        char c3 = (char) (i5 >> 16);
                        cArr[0] = c3;
                        char c4 = (char) i5;
                        cArr[1] = c4;
                        char c5 = (char) (iArr[i4 + 1] >> 16);
                        cArr[2] = c5;
                        char c6 = (char) iArr[i4 + 1];
                        cArr[3] = c6;
                        C13104e.f98022 = (c3 << 16) + c4;
                        C13104e.f98025 = (c5 << 16) + c6;
                        C13104e.m92554(iArr2);
                        for (int i6 = 0; i6 < 16; i6++) {
                            int i7 = C13104e.f98022 ^ iArr2[i6];
                            C13104e.f98022 = i7;
                            C13104e.f98025 = C13104e.m92553(i7) ^ C13104e.f98025;
                            int i8 = C13104e.f98022;
                            C13104e.f98022 = C13104e.f98025;
                            C13104e.f98025 = i8;
                        }
                        int i9 = C13104e.f98022;
                        C13104e.f98022 = C13104e.f98025;
                        C13104e.f98025 = i9;
                        C13104e.f98025 = i9 ^ iArr2[16];
                        C13104e.f98022 ^= iArr2[17];
                        int i10 = C13104e.f98023;
                        int i11 = C13104e.f98022;
                        cArr[0] = (char) (i11 >>> 16);
                        cArr[1] = (char) i11;
                        int i12 = C13104e.f98025;
                        cArr[2] = (char) (i12 >>> 16);
                        cArr[3] = (char) i12;
                        C13104e.m92554(iArr2);
                        int i13 = C13104e.f98023;
                        cArr2[i13 << 1] = cArr[0];
                        cArr2[(i13 << 1) + 1] = cArr[1];
                        cArr2[(i13 << 1) + 2] = cArr[2];
                        cArr2[(i13 << 1) + 3] = cArr[3];
                        C13104e.f98023 = i13 + 2;
                    } else {
                        str = new String(cArr2, 0, i3);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: ﮐ */
    public final List<String> m91023() {
        List<String> listM93206 = C13263jx.m93206(this.f96546, m91022(new int[]{-1566583150, 778600949}, 3 - (ViewConfiguration.getScrollDefaultDelay() >> 16)).intern(), new ArrayList());
        int i3 = f96540 + 65;
        f96539 = i3 % 128;
        if (i3 % 2 != 0) {
            return listM93206;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﱟ */
    final int m91024() {
        JSONObject jSONObject;
        String strIntern;
        int i3;
        int i4 = f96539 + 49;
        f96540 = i4 % 128;
        if (i4 % 2 != 0) {
            jSONObject = this.f96546;
            strIntern = m91022(new int[]{-2093296999, -752882466}, 5 / (ViewConfiguration.getMinimumFlingVelocity() >> 64)).intern();
            i3 = 20615;
        } else {
            jSONObject = this.f96546;
            strIntern = m91022(new int[]{-2093296999, -752882466}, (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 4).intern();
            i3 = 3000;
        }
        int iOptInt = jSONObject.optInt(strIntern, i3);
        int i5 = f96540 + 41;
        f96539 = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 90 / 0;
        }
        return iOptInt;
    }

    /* JADX INFO: renamed from: ﱡ */
    public final String m91025() {
        f96539 = (f96540 + 75) % 128;
        String strOptString = this.f96546.optString(m91022(new int[]{-1618382816, -1074618972}, 4 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))).intern(), m91022(new int[]{674028150, 1214353837}, (ViewConfiguration.getScrollDefaultDelay() >> 16) + 3).intern());
        int i3 = f96540 + 101;
        f96539 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 55 / 0;
        }
        return strOptString;
    }

    /* JADX INFO: renamed from: ﺙ */
    public final JSONObject m91026() {
        f96539 = (f96540 + 89) % 128;
        JSONObject jSONObjectOptJSONObject = this.f96546.optJSONObject(m91022(new int[]{-1154622647, -1265977335}, (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 4).intern());
        if (jSONObjectOptJSONObject != null) {
            return jSONObjectOptJSONObject;
        }
        f96540 = (f96539 + 19) % 128;
        return this.f96548;
    }

    /* JADX INFO: renamed from: ﻐ */
    final int m91027() {
        int i3 = f96540 + 39;
        f96539 = i3 % 128;
        int iOptInt = i3 % 2 == 0 ? this.f96546.optInt(m91021("涝\uf519ﱟ釧", 5 / View.resolveSizeAndState(1, 0, 0)).intern(), 4) : this.f96546.optInt(m91021("涝\uf519ﱟ釧", View.resolveSizeAndState(0, 0, 0) + 4).intern(), 2);
        f96539 = (f96540 + 61) % 128;
        return iOptInt;
    }

    /* JADX INFO: renamed from: ﻛ */
    final List<String> m91028() {
        JSONObject jSONObject;
        String strM91021;
        int i3 = f96540 + 23;
        f96539 = i3 % 128;
        if (i3 % 2 == 0) {
            jSONObject = this.f96546;
            strM91021 = m91021("\ue1cf坩蒥⦾", 4 % (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)));
        } else {
            jSONObject = this.f96546;
            strM91021 = m91021("\ue1cf坩蒥⦾", (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 2);
        }
        List<String> listM93206 = C13263jx.m93206(jSONObject, strM91021.intern(), this.f96549);
        f96539 = (f96540 + 63) % 128;
        return listM93206;
    }

    /* JADX INFO: renamed from: ｋ */
    final List<String> m91029() {
        f96540 = (f96539 + 125) % 128;
        List<String> listM93206 = C13263jx.m93206(this.f96546, m91022(new int[]{-1291279382, 1879286855}, (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 3).intern(), this.f96550);
        f96539 = (f96540 + 23) % 128;
        return listM93206;
    }

    /* JADX INFO: renamed from: ｋ */
    final void m91030(C13236ix c13236ix) {
        m91020(c13236ix.m92977(m91021("ꤺԝ夹랧䃡㯿夹랧༗妁", Color.rgb(0, 0, 0) + 16777225).intern(), m91022(new int[]{-2022485710, 1757774088}, ((byte) KeyEvent.getModifierMetaStateMask()) + 4).intern(), new InterfaceC13226in() { // from class: com.ironsource.adqualitysdk.sdk.i.ap.5
            @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13226in
            /* JADX INFO: renamed from: ﻛ */
            public final void mo91033(String str) {
                C13012ap.m91019(C13012ap.this, str);
            }
        }));
        f96540 = (f96539 + 35) % 128;
    }

    /* JADX INFO: renamed from: ﾇ */
    final int m91031() {
        JSONObject jSONObject;
        String strIntern;
        int i3;
        int i4 = f96539 + BuildConfig.API_LEVEL;
        f96540 = i4 % 128;
        if (i4 % 2 != 0) {
            jSONObject = this.f96546;
            strIntern = m91021("\ue1cf坩ﱟ釧", 2 << (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))).intern();
            i3 = 32;
        } else {
            jSONObject = this.f96546;
            strIntern = m91021("\ue1cf坩ﱟ釧", (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 3).intern();
            i3 = 7;
        }
        return jSONObject.optInt(strIntern, i3);
    }

    /* JADX INFO: renamed from: ﾒ */
    public final List<String> m91032() {
        List<String> listM93206 = C13263jx.m93206(this.f96546, m91022(new int[]{-1493264864, -832106849}, (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 3).intern(), new ArrayList());
        f96540 = (f96539 + 29) % 128;
        return listM93206;
    }
}
