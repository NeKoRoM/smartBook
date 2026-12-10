package com.fasterxml.jackson.databind.cfg;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public class CoercionConfig implements Serializable {

    /* JADX INFO: renamed from: d */
    private static final int f70277d = CoercionInputShape.values().length;

    /* JADX INFO: renamed from: c */
    protected final CoercionAction[] f70279c = new CoercionAction[f70277d];

    /* JADX INFO: renamed from: b */
    protected Boolean f70278b = null;

    /* JADX INFO: renamed from: a */
    public CoercionAction m63433a(CoercionInputShape coercionInputShape) {
        return this.f70279c[coercionInputShape.ordinal()];
    }

    /* JADX INFO: renamed from: b */
    public Boolean m63434b() {
        return this.f70278b;
    }
}
