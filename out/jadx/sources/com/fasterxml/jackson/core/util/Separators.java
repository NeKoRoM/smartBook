package com.fasterxml.jackson.core.util;

import java.io.Serializable;

/* JADX INFO: loaded from: classes11.dex */
public class Separators implements Serializable {

    /* JADX INFO: renamed from: b */
    private final char f69957b;

    /* JADX INFO: renamed from: c */
    private final char f69958c;

    /* JADX INFO: renamed from: d */
    private final char f69959d;

    public Separators() {
        this(':', ',', ',');
    }

    public Separators(char c3, char c4, char c5) {
        this.f69957b = c3;
        this.f69958c = c4;
        this.f69959d = c5;
    }

    /* JADX INFO: renamed from: a */
    public static Separators m62813a() {
        return new Separators();
    }

    /* JADX INFO: renamed from: b */
    public char m62814b() {
        return this.f69959d;
    }

    /* JADX INFO: renamed from: c */
    public char m62815c() {
        return this.f69958c;
    }

    /* JADX INFO: renamed from: d */
    public char m62816d() {
        return this.f69957b;
    }
}
