package com.airbnb.lottie;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes11.dex */
public class LottieImageAsset {

    /* JADX INFO: renamed from: a */
    private final int f50975a;

    /* JADX INFO: renamed from: b */
    private final int f50976b;

    /* JADX INFO: renamed from: c */
    private final String f50977c;

    /* JADX INFO: renamed from: d */
    private final String f50978d;

    /* JADX INFO: renamed from: e */
    private final String f50979e;

    /* JADX INFO: renamed from: f */
    private Bitmap f50980f;

    public LottieImageAsset(int i3, int i4, String str, String str2, String str3) {
        this.f50975a = i3;
        this.f50976b = i4;
        this.f50977c = str;
        this.f50978d = str2;
        this.f50979e = str3;
    }

    /* JADX INFO: renamed from: a */
    public Bitmap m43761a() {
        return this.f50980f;
    }

    /* JADX INFO: renamed from: b */
    public String m43762b() {
        return this.f50978d;
    }

    /* JADX INFO: renamed from: c */
    public int m43763c() {
        return this.f50976b;
    }

    /* JADX INFO: renamed from: d */
    public String m43764d() {
        return this.f50977c;
    }

    /* JADX INFO: renamed from: e */
    public int m43765e() {
        return this.f50975a;
    }

    /* JADX INFO: renamed from: f */
    public void m43766f(Bitmap bitmap) {
        this.f50980f = bitmap;
    }
}
