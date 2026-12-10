package com.yandex.mobile.ads.impl;

import android.os.Bundle;
import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes12.dex */
public final class ua1 extends zg1 {

    /* JADX INFO: renamed from: d */
    public static final InterfaceC21614fk.a<ua1> f159163d = new InterfaceC21614fk.a() { // from class: com.yandex.mobile.ads.impl.mu2
        @Override // com.yandex.mobile.ads.impl.InterfaceC21614fk.a
        public final InterfaceC21614fk fromBundle(Bundle bundle) {
            return ua1.m141380b(bundle);
        }
    };

    /* JADX INFO: renamed from: c */
    private final float f159164c;

    public ua1() {
        this.f159164c = -1.0f;
    }

    public ua1(@FloatRange float f3) {
        C21988le.m138530a("percent must be in the range of [0, 100]", f3 >= 0.0f && f3 <= 100.0f);
        this.f159164c = f3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static ua1 m141380b(Bundle bundle) {
        if (bundle.getInt(Integer.toString(0, 36), -1) != 1) {
            throw new IllegalArgumentException();
        }
        float f3 = bundle.getFloat(Integer.toString(1, 36), -1.0f);
        return f3 == -1.0f ? new ua1() : new ua1(f3);
    }

    public final boolean equals(@Nullable Object obj) {
        return (obj instanceof ua1) && this.f159164c == ((ua1) obj).f159164c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f159164c)});
    }
}
