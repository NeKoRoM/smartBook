package com.yandex.mobile.ads.impl;

import android.os.Bundle;
import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes10.dex */
public final class pb0 extends zg1 {

    /* JADX INFO: renamed from: e */
    public static final InterfaceC21614fk.a<pb0> f156660e = new InterfaceC21614fk.a() { // from class: com.yandex.mobile.ads.impl.jr2
        @Override // com.yandex.mobile.ads.impl.InterfaceC21614fk.a
        public final InterfaceC21614fk fromBundle(Bundle bundle) {
            return pb0.m139763b(bundle);
        }
    };

    /* JADX INFO: renamed from: c */
    private final boolean f156661c;

    /* JADX INFO: renamed from: d */
    private final boolean f156662d;

    public pb0() {
        this.f156661c = false;
        this.f156662d = false;
    }

    public pb0(boolean z2) {
        this.f156661c = true;
        this.f156662d = z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static pb0 m139763b(Bundle bundle) {
        if (bundle.getInt(Integer.toString(0, 36), -1) == 0) {
            return bundle.getBoolean(Integer.toString(1, 36), false) ? new pb0(bundle.getBoolean(Integer.toString(2, 36), false)) : new pb0();
        }
        throw new IllegalArgumentException();
    }

    public final boolean equals(@Nullable Object obj) {
        if (!(obj instanceof pb0)) {
            return false;
        }
        pb0 pb0Var = (pb0) obj;
        return this.f156662d == pb0Var.f156662d && this.f156661c == pb0Var.f156661c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f156661c), Boolean.valueOf(this.f156662d)});
    }
}
