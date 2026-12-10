package com.yandex.mobile.ads.impl;

import android.os.Bundle;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.gk */
/* JADX INFO: loaded from: classes4.dex */
public final class C21677gk {
    private C21677gk() {
    }

    /* JADX INFO: renamed from: a */
    public static yf0 m136727a(InterfaceC21614fk.a aVar, ArrayList arrayList) {
        int i3 = yf0.f161414d;
        yf0.C22831a c22831a = new yf0.C22831a();
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            Bundle bundle = (Bundle) arrayList.get(i4);
            bundle.getClass();
            c22831a.m142412b(aVar.fromBundle(bundle));
        }
        return c22831a.m143227a();
    }
}
