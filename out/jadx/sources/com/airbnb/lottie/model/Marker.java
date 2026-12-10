package com.airbnb.lottie.model;

/* JADX INFO: loaded from: classes13.dex */
public class Marker {

    /* JADX INFO: renamed from: a */
    private final String f51389a;

    /* JADX INFO: renamed from: b */
    public final float f51390b;

    /* JADX INFO: renamed from: c */
    public final float f51391c;

    public Marker(String str, float f3, float f4) {
        this.f51389a = str;
        this.f51391c = f4;
        this.f51390b = f3;
    }

    /* JADX INFO: renamed from: a */
    public boolean m43940a(String str) {
        if (this.f51389a.equalsIgnoreCase(str)) {
            return true;
        }
        if (this.f51389a.endsWith("\r")) {
            String str2 = this.f51389a;
            if (str2.substring(0, str2.length() - 1).equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }
}
