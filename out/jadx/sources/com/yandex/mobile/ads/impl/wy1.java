package com.yandex.mobile.ads.impl;

import android.os.Bundle;
import androidx.annotation.Nullable;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class wy1 implements InterfaceC21614fk {

    /* JADX INFO: renamed from: d */
    public static final InterfaceC21614fk.a<wy1> f160696d = new InterfaceC21614fk.a() { // from class: com.yandex.mobile.ads.impl.qw2
        @Override // com.yandex.mobile.ads.impl.InterfaceC21614fk.a
        public final InterfaceC21614fk fromBundle(Bundle bundle) {
            return wy1.m142591a(bundle);
        }
    };

    /* JADX INFO: renamed from: b */
    public final ry1 f160697b;

    /* JADX INFO: renamed from: c */
    public final yf0<Integer> f160698c;

    public wy1(ry1 ry1Var, List<Integer> list) {
        if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= ry1Var.f158134b)) {
            throw new IndexOutOfBoundsException();
        }
        this.f160697b = ry1Var;
        this.f160698c = yf0.m143219a((Collection) list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static wy1 m142591a(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle(Integer.toString(0, 36));
        bundle2.getClass();
        ry1 ry1Var = (ry1) ry1.f158133g.fromBundle(bundle2);
        int[] intArray = bundle.getIntArray(Integer.toString(1, 36));
        intArray.getClass();
        return new wy1(ry1Var, sl0.m140781a(intArray));
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || wy1.class != obj.getClass()) {
            return false;
        }
        wy1 wy1Var = (wy1) obj;
        return this.f160697b.equals(wy1Var.f160697b) && this.f160698c.equals(wy1Var.f160698c);
    }

    public final int hashCode() {
        return (this.f160698c.hashCode() * 31) + this.f160697b.hashCode();
    }
}
