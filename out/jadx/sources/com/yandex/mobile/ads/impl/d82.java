package com.yandex.mobile.ads.impl;

import android.os.Bundle;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes11.dex */
public final class d82 implements InterfaceC21614fk {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ int f151329f = 0;

    /* JADX INFO: renamed from: b */
    @IntRange
    public final int f151330b;

    /* JADX INFO: renamed from: c */
    @IntRange
    public final int f151331c;

    /* JADX INFO: renamed from: d */
    @IntRange
    public final int f151332d;

    /* JADX INFO: renamed from: e */
    @FloatRange
    public final float f151333e;

    static {
        new InterfaceC21614fk.a() { // from class: com.yandex.mobile.ads.impl.lj2
            @Override // com.yandex.mobile.ads.impl.InterfaceC21614fk.a
            public final InterfaceC21614fk fromBundle(Bundle bundle) {
                return d82.m135287a(bundle);
            }
        };
    }

    public d82(@IntRange int i3, @IntRange int i4, @IntRange int i5, @FloatRange float f3) {
        this.f151330b = i3;
        this.f151331c = i4;
        this.f151332d = i5;
        this.f151333e = f3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static d82 m135287a(Bundle bundle) {
        return new d82(bundle.getInt(Integer.toString(0, 36), 0), bundle.getInt(Integer.toString(1, 36), 0), bundle.getInt(Integer.toString(2, 36), 0), bundle.getFloat(Integer.toString(3, 36), 1.0f));
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d82)) {
            return false;
        }
        d82 d82Var = (d82) obj;
        return this.f151330b == d82Var.f151330b && this.f151331c == d82Var.f151331c && this.f151332d == d82Var.f151332d && this.f151333e == d82Var.f151333e;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.f151333e) + ((((((this.f151330b + 217) * 31) + this.f151331c) * 31) + this.f151332d) * 31);
    }
}
