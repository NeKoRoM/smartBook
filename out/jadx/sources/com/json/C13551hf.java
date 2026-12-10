package com.json;

/* JADX INFO: renamed from: com.ironsource.hf */
/* JADX INFO: loaded from: classes8.dex */
public class C13551hf {

    /* JADX INFO: renamed from: a */
    private int f100564a;

    /* JADX INFO: renamed from: b */
    private int f100565b;

    /* JADX INFO: renamed from: c */
    private String f100566c;

    public C13551hf() {
        this.f100564a = 0;
        this.f100565b = 0;
        this.f100566c = "";
    }

    public C13551hf(int i3, int i4, String str) {
        this.f100564a = i3;
        this.f100565b = i4;
        this.f100566c = str;
    }

    /* JADX INFO: renamed from: a */
    public int m95160a() {
        return this.f100565b;
    }

    /* JADX INFO: renamed from: b */
    public String m95161b() {
        return this.f100566c;
    }

    /* JADX INFO: renamed from: c */
    public int m95162c() {
        return this.f100564a;
    }

    /* JADX INFO: renamed from: d */
    public boolean m95163d() {
        return this.f100565b > 0 && this.f100564a > 0;
    }

    /* JADX INFO: renamed from: e */
    public boolean m95164e() {
        return this.f100565b == 0 && this.f100564a == 0;
    }

    public String toString() {
        return this.f100566c;
    }
}
