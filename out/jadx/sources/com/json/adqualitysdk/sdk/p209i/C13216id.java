package com.json.adqualitysdk.sdk.p209i;

import android.content.Context;
import android.text.TextUtils;
import java.util.HashMap;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.id */
/* JADX INFO: loaded from: classes11.dex */
public final class C13216id {

    /* JADX INFO: renamed from: ﻐ */
    private C13211hz f98537;

    /* JADX INFO: renamed from: ﻛ */
    private String f98538;

    /* JADX INFO: renamed from: ﾇ */
    private C13214ib f98539;

    /* JADX INFO: renamed from: ﾒ */
    private Context f98540;

    public C13216id(Context context, String str, String str2) {
        this.f98540 = context.getApplicationContext();
        this.f98538 = str2;
        this.f98539 = new C13214ib(this.f98540, str);
        this.f98537 = new C13211hz(C13218if.f98567, this.f98540.getPackageName(), C13215ic.m92884(this.f98540), this.f98538);
    }

    /* JADX INFO: renamed from: ﻛ */
    public final void m92888(String str) {
        try {
            this.f98539.m92877(str);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: ｋ */
    public final HashMap<String, String> m92889(String str, int i3) {
        try {
            HashMap<String, String> mapM92879 = this.f98539.m92879(str, i3);
            HashMap<String, String> map = new HashMap<>();
            for (String str2 : mapM92879.keySet()) {
                String str3 = mapM92879.get(str2);
                if (str3 != null && !TextUtils.isEmpty(str3)) {
                    try {
                        map.put(str2, this.f98537.m92872(str3));
                    } catch (C13211hz.e unused) {
                    }
                }
            }
            return map;
        } catch (Throwable unused2) {
            return null;
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    public final int m92890(String str) {
        try {
            return this.f98539.m92880(str);
        } catch (Throwable unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: ﾒ */
    public final String m92891(String str) {
        try {
            String strM92878 = this.f98539.m92878(str);
            if (strM92878 == null || TextUtils.isEmpty(strM92878)) {
                return strM92878;
            }
            try {
                return this.f98537.m92872(strM92878);
            } catch (C13211hz.e unused) {
                return "";
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    /* JADX INFO: renamed from: ﾒ */
    public final void m92892(String str, String str2) {
        try {
            this.f98539.m92881(str, this.f98537.m92873(str2));
        } catch (Throwable unused) {
        }
    }
}
