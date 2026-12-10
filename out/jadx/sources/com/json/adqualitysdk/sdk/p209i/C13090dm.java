package com.json.adqualitysdk.sdk.p209i;

import android.util.TypedValue;
import com.json.InterfaceC13347c3;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.dm */
/* JADX INFO: loaded from: classes11.dex */
public final class C13090dm {

    /* JADX INFO: renamed from: ﻐ */
    private static int f97911 = 1;

    /* JADX INFO: renamed from: ﻛ */
    private static int f97912 = 0;

    /* JADX INFO: renamed from: ﾇ */
    private static long f97913 = 8580539187526122618L;

    /* JADX INFO: renamed from: ｋ */
    private int f97914;

    /* JADX INFO: renamed from: ﾒ */
    private String f97915;

    private C13090dm(String str, int i3) {
        this.f97915 = str;
        this.f97914 = i3;
    }

    /* JADX INFO: renamed from: ﻛ */
    private static String m92484(String str, int i3) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13212i.f98522) {
            try {
                char[] cArrM92874 = C13212i.m92874(f97913, cArr, i3);
                C13212i.f98521 = 4;
                while (true) {
                    int i4 = C13212i.f98521;
                    if (i4 < cArrM92874.length) {
                        C13212i.f98520 = i4 - 4;
                        int i5 = C13212i.f98521;
                        cArrM92874[i5] = (char) (((long) (cArrM92874[i5] ^ cArrM92874[i5 % 4])) ^ (((long) C13212i.f98520) * f97913));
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

    /* JADX INFO: renamed from: ﾒ */
    public static C13090dm m92485(String str, int i3) {
        if (!C13276r.m93362().m93369()) {
            f97911 = (f97912 + 79) % 128;
            return null;
        }
        C13090dm c13090dm = new C13090dm(str, i3);
        f97911 = (f97912 + 113) % 128;
        return c13090dm;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f97915);
        sb.append(m92484("㕌㕶♢〧Ｃ", (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))).intern());
        sb.append(this.f97914);
        String string = sb.toString();
        int i3 = f97912 + InterfaceC13347c3.d.b.f99516g;
        f97911 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 69 / 0;
        }
        return string;
    }

    /* JADX INFO: renamed from: ﻐ */
    public final int m92486() {
        int i3;
        int i4 = f97911;
        int i5 = i4 + 123;
        f97912 = i5 % 128;
        if (i5 % 2 != 0) {
            i3 = this.f97914;
            int i6 = 75 / 0;
        } else {
            i3 = this.f97914;
        }
        f97912 = (i4 + 23) % 128;
        return i3;
    }
}
