package com.airbnb.lottie;

import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
public final class LottieResult<V> {

    /* JADX INFO: renamed from: a */
    private final Object f51022a;

    /* JADX INFO: renamed from: b */
    private final Throwable f51023b;

    public LottieResult(Object obj) {
        this.f51022a = obj;
        this.f51023b = null;
    }

    public LottieResult(Throwable th) {
        this.f51023b = th;
        this.f51022a = null;
    }

    /* JADX INFO: renamed from: a */
    public Throwable m43772a() {
        return this.f51023b;
    }

    /* JADX INFO: renamed from: b */
    public Object m43773b() {
        return this.f51022a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LottieResult)) {
            return false;
        }
        LottieResult lottieResult = (LottieResult) obj;
        if (m43773b() != null && m43773b().equals(lottieResult.m43773b())) {
            return true;
        }
        if (m43772a() == null || lottieResult.m43772a() == null) {
            return false;
        }
        return m43772a().toString().equals(m43772a().toString());
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{m43773b(), m43772a()});
    }
}
