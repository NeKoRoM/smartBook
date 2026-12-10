package com.yandex.mobile.ads.impl;

import android.os.Bundle;

/* JADX INFO: loaded from: classes14.dex */
public abstract class zg1 implements InterfaceC21614fk {

    /* JADX INFO: renamed from: b */
    public static final InterfaceC21614fk.a<zg1> f161913b = new InterfaceC21614fk.a() { // from class: com.yandex.mobile.ads.impl.tz2
        @Override // com.yandex.mobile.ads.impl.InterfaceC21614fk.a
        public final InterfaceC21614fk fromBundle(Bundle bundle) {
            return zg1.m143558a(bundle);
        }
    };

    zg1() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static zg1 m143558a(Bundle bundle) {
        int i3 = bundle.getInt(Integer.toString(0, 36), -1);
        if (i3 == 0) {
            return (zg1) pb0.f156660e.fromBundle(bundle);
        }
        if (i3 == 1) {
            return (zg1) ua1.f159163d.fromBundle(bundle);
        }
        if (i3 == 2) {
            return (zg1) mv1.f155722e.fromBundle(bundle);
        }
        if (i3 == 3) {
            return (zg1) vx1.f160353e.fromBundle(bundle);
        }
        throw new IllegalArgumentException(C22550uc.m141386a("Unknown RatingType: ", i3));
    }
}
