package com.yandex.mobile.ads.impl;

import android.os.Bundle;
import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
public final class vx1 extends zg1 {

    /* JADX INFO: renamed from: e */
    public static final InterfaceC21614fk.a<vx1> f160353e = new InterfaceC21614fk.a() { // from class: com.yandex.mobile.ads.impl.sv2
        @Override // com.yandex.mobile.ads.impl.InterfaceC21614fk.a
        public final InterfaceC21614fk fromBundle(Bundle bundle) {
            return vx1.m142265b(bundle);
        }
    };

    /* JADX INFO: renamed from: c */
    private final boolean f160354c;

    /* JADX INFO: renamed from: d */
    private final boolean f160355d;

    public vx1() {
        this.f160354c = false;
        this.f160355d = false;
    }

    public vx1(boolean z2) {
        this.f160354c = true;
        this.f160355d = z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static vx1 m142265b(Bundle bundle) {
        if (bundle.getInt(Integer.toString(0, 36), -1) == 3) {
            return bundle.getBoolean(Integer.toString(1, 36), false) ? new vx1(bundle.getBoolean(Integer.toString(2, 36), false)) : new vx1();
        }
        throw new IllegalArgumentException();
    }

    public final boolean equals(@Nullable Object obj) {
        if (!(obj instanceof vx1)) {
            return false;
        }
        vx1 vx1Var = (vx1) obj;
        return this.f160355d == vx1Var.f160355d && this.f160354c == vx1Var.f160354c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f160354c), Boolean.valueOf(this.f160355d)});
    }
}
