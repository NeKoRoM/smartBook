package com.json.adqualitysdk.sdk.p209i;

import android.media.AudioTrack;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.widget.ExpandableListView;
import com.tapjoy.Tapjoy;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.gw */
/* JADX INFO: loaded from: classes6.dex */
public final class C13181gw implements InterfaceC13162gd {

    /* JADX INFO: renamed from: ﻛ */
    private static int f98337 = 0;

    /* JADX INFO: renamed from: ｋ */
    private static int f98338 = 1;

    /* JADX INFO: renamed from: ﾇ */
    private static long f98339 = -8273567292824022264L;

    /* JADX INFO: renamed from: ﾒ */
    private static String m92648(String str, int i3) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13212i.f98522) {
            try {
                char[] cArrM92874 = C13212i.m92874(f98339, cArr, i3);
                C13212i.f98521 = 4;
                while (true) {
                    int i4 = C13212i.f98521;
                    if (i4 < cArrM92874.length) {
                        C13212i.f98520 = i4 - 4;
                        int i5 = C13212i.f98521;
                        cArrM92874[i5] = (char) (((long) (cArrM92874[i5] ^ cArrM92874[i5 % 4])) ^ (((long) C13212i.f98520) * f98339));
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
        f98338 = (f98337 + 29) % 128;
        String strIntern = m92648("ڏꌐ扗۬责끷䐪됕䫛ﱙဗࡱ麠ࠡ\udc29尯\ue28e合桍逴㙶", KeyEvent.getDeadChar(0, 0)).intern();
        f98337 = (f98338 + 87) % 128;
        return strIntern;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﻛ */
    public final C13238iz.b mo92609() {
        C13238iz.b bVar = new C13238iz.b(m92648("胛ᮦḣ肸豈ࣁ㡝쁶첞䓭汧籗ᣩ낝ꁜ⠬據\uecbeᐹ\ue417뀢", (-1) - TextUtils.lastIndexOf("", '0', 0, 0)).intern(), m92648("ꉩ㌀蝥ꉞ\ue925…ꅅ", ExpandableListView.getPackedPositionChild(0L) + 1).intern());
        f98338 = (f98337 + 65) % 128;
        return bVar;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ｋ */
    public final Class mo92610() {
        int i3 = f98337;
        int i4 = i3 + 13;
        f98338 = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
        f98338 = (i3 + 95) % 128;
        return Tapjoy.class;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﾇ */
    public final String mo92611() {
        int i3 = f98338 + 99;
        f98337 = i3 % 128;
        int i4 = i3 % 2;
        String strIntern = m92648("\uf147\u1cbbﭓ\uf133쳴࿒\udd33\uf586봈䏪", TextUtils.getOffsetBefore("", 0)).intern();
        f98337 = (f98338 + 61) % 128;
        return strIntern;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﾒ */
    public final AbstractC13025bb mo92612() {
        C13051ca c13051ca = new C13051ca(m92648("\uf147\u1cbbﭓ\uf133쳴࿒\udd33\uf586봈䏪", (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))).intern());
        int i3 = f98338 + 59;
        f98337 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 9 / 0;
        }
        return c13051ca;
    }
}
