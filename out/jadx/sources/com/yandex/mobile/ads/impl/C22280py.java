package com.yandex.mobile.ads.impl;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.json.mediationsdk.logger.IronSourceError;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.py */
/* JADX INFO: loaded from: classes10.dex */
public final class C22280py implements InterfaceC21614fk {

    /* JADX INFO: renamed from: b */
    public final int f157011b;

    /* JADX INFO: renamed from: c */
    public final int f157012c;

    /* JADX INFO: renamed from: d */
    public final int f157013d;

    static {
        new InterfaceC21614fk.a() { // from class: com.yandex.mobile.ads.impl.nr2
            @Override // com.yandex.mobile.ads.impl.InterfaceC21614fk.a
            public final InterfaceC21614fk fromBundle(Bundle bundle) {
                return C22280py.m139917a(bundle);
            }
        };
    }

    public C22280py(int i3, int i4, int i5) {
        this.f157011b = i3;
        this.f157012c = i4;
        this.f157013d = i5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static C22280py m139917a(Bundle bundle) {
        return new C22280py(bundle.getInt(Integer.toString(0, 36), 0), bundle.getInt(Integer.toString(1, 36), 0), bundle.getInt(Integer.toString(2, 36), 0));
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22280py)) {
            return false;
        }
        C22280py c22280py = (C22280py) obj;
        return this.f157011b == c22280py.f157011b && this.f157012c == c22280py.f157012c && this.f157013d == c22280py.f157013d;
    }

    public final int hashCode() {
        return ((((this.f157011b + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + this.f157012c) * 31) + this.f157013d;
    }
}
