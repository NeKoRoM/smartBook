package com.yandex.mobile.ads.impl;

import android.os.Bundle;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public final class mv1 extends zg1 {

    /* JADX INFO: renamed from: e */
    public static final InterfaceC21614fk.a<mv1> f155722e = new InterfaceC21614fk.a() { // from class: com.yandex.mobile.ads.impl.co2
        @Override // com.yandex.mobile.ads.impl.InterfaceC21614fk.a
        public final InterfaceC21614fk fromBundle(Bundle bundle) {
            return mv1.m138992b(bundle);
        }
    };

    /* JADX INFO: renamed from: c */
    @IntRange
    private final int f155723c;

    /* JADX INFO: renamed from: d */
    private final float f155724d;

    public mv1(@IntRange int i3) {
        C21988le.m138530a("maxStars must be a positive integer", i3 > 0);
        this.f155723c = i3;
        this.f155724d = -1.0f;
    }

    public mv1(@IntRange int i3, @FloatRange float f3) {
        boolean z2 = false;
        C21988le.m138530a("maxStars must be a positive integer", i3 > 0);
        if (f3 >= 0.0f && f3 <= i3) {
            z2 = true;
        }
        C21988le.m138530a("starRating is out of range [0, maxStars]", z2);
        this.f155723c = i3;
        this.f155724d = f3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static mv1 m138992b(Bundle bundle) {
        if (bundle.getInt(Integer.toString(0, 36), -1) != 2) {
            throw new IllegalArgumentException();
        }
        int i3 = bundle.getInt(Integer.toString(1, 36), 5);
        float f3 = bundle.getFloat(Integer.toString(2, 36), -1.0f);
        return f3 == -1.0f ? new mv1(i3) : new mv1(i3, f3);
    }

    public final boolean equals(@Nullable Object obj) {
        if (!(obj instanceof mv1)) {
            return false;
        }
        mv1 mv1Var = (mv1) obj;
        return this.f155723c == mv1Var.f155723c && this.f155724d == mv1Var.f155724d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f155723c), Float.valueOf(this.f155724d)});
    }
}
