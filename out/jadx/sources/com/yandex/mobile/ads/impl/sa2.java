package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: classes12.dex */
public class sa2 extends Exception {

    /* JADX INFO: renamed from: b */
    public final d71 f158277b;

    public sa2() {
        this.f158277b = null;
    }

    public sa2(d71 d71Var) {
        this.f158277b = d71Var;
    }

    public sa2(Exception exc) {
        super("Failed to parse response", exc);
        this.f158277b = null;
    }

    public sa2(String str) {
        super(str);
        this.f158277b = null;
    }

    public sa2(Throwable th) {
        super(th);
        this.f158277b = null;
    }
}
