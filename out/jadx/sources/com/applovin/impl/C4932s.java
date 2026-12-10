package com.applovin.impl;

import java.util.Map;

/* JADX INFO: renamed from: com.applovin.impl.s */
/* JADX INFO: loaded from: classes3.dex */
public class C4932s {

    /* JADX INFO: renamed from: a */
    private final String f57900a;

    /* JADX INFO: renamed from: b */
    private final String f57901b;

    /* JADX INFO: renamed from: c */
    private final Map f57902c;

    /* JADX INFO: renamed from: d */
    private final boolean f57903d;

    public C4932s(String str, String str2) {
        this(str, str2, null, false);
    }

    public C4932s(String str, String str2, Map map, boolean z2) {
        this.f57900a = str;
        this.f57901b = str2;
        this.f57902c = map;
        this.f57903d = z2;
    }

    /* JADX INFO: renamed from: a */
    public String m51325a() {
        return this.f57901b;
    }

    /* JADX INFO: renamed from: b */
    public Map m51326b() {
        return this.f57902c;
    }

    /* JADX INFO: renamed from: c */
    public String m51327c() {
        return this.f57900a;
    }

    /* JADX INFO: renamed from: d */
    public boolean m51328d() {
        return this.f57903d;
    }

    public String toString() {
        return "AdEventPostback{url='" + this.f57900a + "', backupUrl='" + this.f57901b + "', headers='" + this.f57902c + "', shouldFireInWebView='" + this.f57903d + "'}";
    }
}
