package com.applovin.impl;

import android.text.TextUtils;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.Locale;
import java.util.UUID;

/* JADX INFO: renamed from: com.applovin.impl.wp */
/* JADX INFO: loaded from: classes14.dex */
public final class C5251wp {

    /* JADX INFO: renamed from: a */
    private final C5018j f60146a;

    /* JADX INFO: renamed from: b */
    private String f60147b;

    /* JADX INFO: renamed from: c */
    private final String f60148c = m53600a(C5171uj.f59654i, (String) C5208vj.m53195a(C5171uj.f59653h, (Object) null, C5018j.m51984m()));

    /* JADX INFO: renamed from: d */
    private final String f60149d;

    public C5251wp(C5018j c5018j) {
        this.f60146a = c5018j;
        this.f60149d = m53600a(C5171uj.f59655j, (String) c5018j.m52027a(C5097sj.f58950g));
        m53603a(m53601d());
    }

    /* JADX INFO: renamed from: a */
    public static String m53599a(C5018j c5018j) {
        C5171uj c5171uj = C5171uj.f59656k;
        String str = (String) c5018j.m52028a(c5171uj);
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        String strValueOf = String.valueOf(((int) (Math.random() * 100.0d)) + 1);
        c5018j.m52047b(c5171uj, strValueOf);
        return strValueOf;
    }

    /* JADX INFO: renamed from: a */
    private String m53600a(C5171uj c5171uj, String str) {
        String str2 = (String) C5208vj.m53195a(c5171uj, (Object) null, C5018j.m51984m());
        if (StringUtils.isValidString(str2)) {
            return str2;
        }
        if (!StringUtils.isValidString(str)) {
            str = UUID.randomUUID().toString().toLowerCase(Locale.US);
        }
        C5208vj.m53201b(c5171uj, str, C5018j.m51984m());
        return str;
    }

    /* JADX INFO: renamed from: d */
    private String m53601d() {
        if (!((Boolean) this.f60146a.m52027a(C5097sj.f58790J3)).booleanValue()) {
            this.f60146a.m52051c(C5171uj.f59652g);
        }
        String str = (String) this.f60146a.m52028a(C5171uj.f59652g);
        if (!StringUtils.isValidString(str)) {
            return null;
        }
        this.f60146a.m52003I();
        if (C5030n.m52216a()) {
            this.f60146a.m52003I().m52227a("AppLovinSdk", "Using identifier (" + str + ") from previous session");
        }
        return str;
    }

    /* JADX INFO: renamed from: a */
    public String m53602a() {
        return this.f60149d;
    }

    /* JADX INFO: renamed from: a */
    public void m53603a(String str) {
        if (((Boolean) this.f60146a.m52027a(C5097sj.f58790J3)).booleanValue()) {
            this.f60146a.m52047b(C5171uj.f59652g, str);
        }
        this.f60147b = str;
        this.f60146a.m52079q().m51929b(str, m53602a());
    }

    /* JADX INFO: renamed from: b */
    public String m53604b() {
        return this.f60148c;
    }

    /* JADX INFO: renamed from: c */
    public String m53605c() {
        return this.f60147b;
    }
}
