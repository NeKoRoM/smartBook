package com.airbnb.lottie.model;

import androidx.annotation.RestrictTo;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo
public class FontCharacter {

    /* JADX INFO: renamed from: a */
    private final List f51378a;

    /* JADX INFO: renamed from: b */
    private final char f51379b;

    /* JADX INFO: renamed from: c */
    private final double f51380c;

    /* JADX INFO: renamed from: d */
    private final double f51381d;

    /* JADX INFO: renamed from: e */
    private final String f51382e;

    /* JADX INFO: renamed from: f */
    private final String f51383f;

    public FontCharacter(List list, char c3, double d3, double d4, String str, String str2) {
        this.f51378a = list;
        this.f51379b = c3;
        this.f51380c = d3;
        this.f51381d = d4;
        this.f51382e = str;
        this.f51383f = str2;
    }

    /* JADX INFO: renamed from: c */
    public static int m43925c(char c3, String str, String str2) {
        return (((c3 * 31) + str.hashCode()) * 31) + str2.hashCode();
    }

    /* JADX INFO: renamed from: a */
    public List m43926a() {
        return this.f51378a;
    }

    /* JADX INFO: renamed from: b */
    public double m43927b() {
        return this.f51381d;
    }

    public int hashCode() {
        return m43925c(this.f51379b, this.f51383f, this.f51382e);
    }
}
