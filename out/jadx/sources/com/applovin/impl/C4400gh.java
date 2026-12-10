package com.applovin.impl;

import android.content.Context;

/* JADX INFO: renamed from: com.applovin.impl.gh */
/* JADX INFO: loaded from: classes14.dex */
public class C4400gh {

    /* JADX INFO: renamed from: a */
    private final String f54727a;

    /* JADX INFO: renamed from: b */
    private final String f54728b;

    /* JADX INFO: renamed from: c */
    private final boolean f54729c;

    C4400gh(String str, String str2, Context context) {
        this.f54727a = str.replace("android.permission.", "");
        this.f54728b = str2;
        this.f54729c = AbstractC5340z3.m54345a(str, context);
    }

    /* JADX INFO: renamed from: a */
    public String m48286a() {
        return this.f54728b;
    }

    /* JADX INFO: renamed from: b */
    public String m48287b() {
        return this.f54727a;
    }

    /* JADX INFO: renamed from: c */
    public boolean m48288c() {
        return this.f54729c;
    }
}
