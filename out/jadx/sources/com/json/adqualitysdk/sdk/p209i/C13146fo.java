package com.json.adqualitysdk.sdk.p209i;

import android.graphics.PointF;
import android.text.TextUtils;
import android.view.ViewConfiguration;
import io.appmetrica.analytics.BuildConfig;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.fo */
/* JADX INFO: loaded from: classes8.dex */
public final class C13146fo extends AbstractC13149fr {

    /* JADX INFO: renamed from: ﻛ */
    private static int f98169 = 0;

    /* JADX INFO: renamed from: ｋ */
    private static long f98170 = -3756498506528606000L;

    /* JADX INFO: renamed from: ﾒ */
    private static int f98171 = 1;

    /* JADX INFO: renamed from: ﻐ */
    private List<AbstractC13103dz> f98172;

    public C13146fo(List<AbstractC13103dz> list) {
        this.f98172 = list;
    }

    /* JADX INFO: renamed from: ﻐ */
    private static String m92603(String str, int i3) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13212i.f98522) {
            try {
                char[] cArrM92874 = C13212i.m92874(f98170, cArr, i3);
                C13212i.f98521 = 4;
                while (true) {
                    int i4 = C13212i.f98521;
                    if (i4 < cArrM92874.length) {
                        C13212i.f98520 = i4 - 4;
                        int i5 = C13212i.f98521;
                        cArrM92874[i5] = (char) (((long) (cArrM92874[i5] ^ cArrM92874[i5 % 4])) ^ (((long) C13212i.f98520) * f98170));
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

    public final String toString() {
        f98171 = (f98169 + 99) % 128;
        if (this.f98172 == null) {
            return m92603("쳥ᠠ햊辵첓ꂑꑘꗥ⾞", ViewConfiguration.getTouchSlop() >> 8).intern();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(m92603("\uf517\udcd2\uefca䇹\uf561摣鸘殩", 1 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))).intern());
        sb.append(TextUtils.join(m92603("ᓲ\udce5銵뱖ᓞ搕", (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))).intern(), this.f98172));
        sb.append(m92603("罏밝㈿慚罴", TextUtils.getTrimmedLength("")).intern());
        String string = sb.toString();
        f98171 = (f98169 + 81) % 128;
        return string;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13149fr
    /* JADX INFO: renamed from: ﻛ */
    public final C13098du mo92596(C13094dq c13094dq, C13059ci c13059ci) {
        Iterator<AbstractC13103dz> it = this.f98172.iterator();
        while (true) {
            C13110ef c13110efM92547 = null;
            if (!it.hasNext()) {
                break;
            }
            f98171 = (f98169 + 39) % 128;
            AbstractC13103dz next = it.next();
            if (next instanceof C13110ef) {
                c13110efM92547 = (C13110ef) next;
            } else if (next instanceof C13102dy) {
                f98169 = (f98171 + 85) % 128;
                c13110efM92547 = ((C13102dy) next).m92547();
            }
            if (c13110efM92547 != null) {
                f98171 = (f98169 + 93) % 128;
                c13094dq.m92505(Arrays.asList(c13110efM92547.m92568()));
            }
            next.mo92511(c13094dq, c13059ci);
        }
        C13098du c13098du = new C13098du(null);
        int i3 = f98171 + BuildConfig.API_LEVEL;
        f98169 = i3 % 128;
        if (i3 % 2 == 0) {
            return c13098du;
        }
        throw null;
    }
}
