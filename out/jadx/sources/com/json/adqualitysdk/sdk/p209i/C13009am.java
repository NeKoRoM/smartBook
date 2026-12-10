package com.json.adqualitysdk.sdk.p209i;

import android.graphics.PointF;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import com.json.adqualitysdk.sdk.ISAdQualitySegment;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.am */
/* JADX INFO: loaded from: classes4.dex */
public final class C13009am {

    /* JADX INFO: renamed from: ﱡ */
    private static int f96475 = 1;

    /* JADX INFO: renamed from: ﻏ */
    private static int f96476 = 0;

    /* JADX INFO: renamed from: ﻐ */
    private static char f96477 = 64990;

    /* JADX INFO: renamed from: ｋ */
    private static char f96478 = 46087;

    /* JADX INFO: renamed from: ﾇ */
    private static char f96479 = 48975;

    /* JADX INFO: renamed from: ﾒ */
    private static char f96480 = 12774;

    /* JADX INFO: renamed from: ﻛ */
    private final C13002af f96481;

    public C13009am(C13002af c13002af) {
        this.f96481 = c13002af;
    }

    /* JADX INFO: renamed from: ﻐ */
    private static String m90951(String str, int i3) {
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
                            char c5 = (char) (c3 - (((c4 + i5) ^ ((c4 << 4) + f96479)) ^ ((c4 >>> 5) + f96480)));
                            cArr3[1] = c5;
                            cArr3[0] = (char) (c4 - (((c5 >>> 5) + f96478) ^ ((c5 + i5) ^ ((c5 << 4) + f96477))));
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

    /* JADX INFO: renamed from: ﻛ */
    private static JSONObject m90952(ISAdQualitySegment iSAdQualitySegment) {
        JSONObject jSONObject = new JSONObject(iSAdQualitySegment.getCustomData());
        try {
            if (!TextUtils.isEmpty(iSAdQualitySegment.getName())) {
                int i3 = f96476 + 101;
                f96475 = i3 % 128;
                jSONObject.put(i3 % 2 == 0 ? m90951("鯱徆Ჾ呖", 5 - TextUtils.indexOf((CharSequence) "", ']', 0, 0)).intern() : m90951("鯱徆Ჾ呖", TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 5).intern(), iSAdQualitySegment.getName());
            }
            if (iSAdQualitySegment.getAge() != -1) {
                jSONObject.put(m90951("ꅩ\udb99\uedc0뉧", (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 4).intern(), iSAdQualitySegment.getAge());
            }
            if (!TextUtils.isEmpty(iSAdQualitySegment.getGender())) {
                int i4 = f96475 + 37;
                f96476 = i4 % 128;
                jSONObject.put(i4 % 2 != 0 ? m90951("鯱徆\u2e6e퇘", 5 << (SystemClock.elapsedRealtime() > 1L ? 1 : (SystemClock.elapsedRealtime() == 1L ? 0 : -1))).intern() : m90951("鯱徆\u2e6e퇘", (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 3).intern(), iSAdQualitySegment.getGender());
            }
            if (iSAdQualitySegment.getLevel() != -1) {
                f96475 = (f96476 + 89) % 128;
                jSONObject.put(m90951("엔趰兓\u2455", (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 4).intern(), iSAdQualitySegment.getLevel());
            }
            if (iSAdQualitySegment.getIsPaying() != null) {
                jSONObject.put(m90951("㲟쿊ꬱ昍", (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 3).intern(), iSAdQualitySegment.getIsPaying().get());
            }
            if (iSAdQualitySegment.getInAppPurchasesTotal() != -1.0d) {
                f96475 = (f96476 + 119) % 128;
                jSONObject.put(m90951("蝹缣\u1bf6ᷱ៦⛚", 6 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))).intern(), iSAdQualitySegment.getInAppPurchasesTotal());
            }
            if (iSAdQualitySegment.getUserCreationDate() != 0) {
                jSONObject.put(m90951("薮\ue43e衭팮", (KeyEvent.getMaxKeyCode() >> 16) + 4).intern(), iSAdQualitySegment.getUserCreationDate());
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: ｋ */
    public final void m90953(ISAdQualitySegment iSAdQualitySegment) {
        f96476 = (f96475 + 59) % 128;
        this.f96481.m90857(m90951("퉒紭뛵勚퉒紭\ue62f戡\u2e6e퇘៦⛚", (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 11).intern(), m90952(iSAdQualitySegment));
        int i3 = f96475 + 41;
        f96476 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 85 / 0;
        }
    }
}
