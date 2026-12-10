package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Mm */
/* JADX INFO: loaded from: classes9.dex */
public final class C23644Mm {

    /* JADX INFO: renamed from: a */
    public final C23402Cm f163586a;

    /* JADX INFO: renamed from: b */
    public final C23788T f163587b;

    /* JADX INFO: renamed from: c */
    public final List f163588c;

    /* JADX INFO: renamed from: d */
    public final String f163589d;

    /* JADX INFO: renamed from: e */
    public final String f163590e;

    /* JADX INFO: renamed from: f */
    public final Map f163591f;

    /* JADX INFO: renamed from: g */
    public final String f163592g;

    /* JADX INFO: renamed from: h */
    public final Boolean f163593h;

    public C23644Mm(C23402Cm c23402Cm, C23788T c23788t, ArrayList arrayList, String str, String str2, Map map, String str3, Boolean bool) {
        this.f163586a = c23402Cm;
        this.f163587b = c23788t;
        this.f163588c = arrayList;
        this.f163589d = str;
        this.f163590e = str2;
        this.f163591f = map;
        this.f163592g = str3;
        this.f163593h = bool;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        C23402Cm c23402Cm = this.f163586a;
        if (c23402Cm != null) {
            for (C23450Ek c23450Ek : c23402Cm.f163073c) {
                sb.append("at " + c23450Ek.f163202a + "." + c23450Ek.f163206e + "(" + c23450Ek.f163203b + StringUtils.PROCESS_POSTFIX_DELIMITER + c23450Ek.f163204c + StringUtils.PROCESS_POSTFIX_DELIMITER + c23450Ek.f163205d + ")\n");
            }
        }
        return "UnhandledException{exception=" + this.f163586a + "\n" + sb.toString() + '}';
    }
}
