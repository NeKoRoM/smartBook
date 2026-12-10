package com.facebook.ads.redexgen.core;

import android.os.Build;
import android.os.Bundle;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.3u */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C73093u {
    public static final InterfaceC73083t A01;
    public final Object A00;

    static {
        if (Build.VERSION.SDK_INT >= 19) {
            A01 = new C7988FV();
        } else if (Build.VERSION.SDK_INT >= 16) {
            A01 = new C7989FW();
        } else {
            A01 = new C9303ax();
        }
    }

    public C73093u() {
        this.A00 = A01.AAw(this);
    }

    public C73093u(Object obj) {
        this.A00 = obj;
    }

    public final C73073s A00(int i3) {
        return null;
    }

    public final C73073s A01(int i3) {
        return null;
    }

    public final Object A02() {
        return this.A00;
    }

    public final List<C73073s> A03(String str, int i3) {
        return null;
    }

    public final boolean A04(int i3, int i4, Bundle bundle) {
        return false;
    }
}
