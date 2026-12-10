package com.yandex.mobile.ads.impl;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.us */
/* JADX INFO: loaded from: classes3.dex */
public final class C22580us implements InterfaceC21614fk {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f159563b = 0;

    static {
        new C22580us(yf0.m143224h());
        new InterfaceC21614fk.a() { // from class: com.yandex.mobile.ads.impl.tu2
            @Override // com.yandex.mobile.ads.impl.InterfaceC21614fk.a
            public final InterfaceC21614fk fromBundle(Bundle bundle) {
                return C22580us.m141758a(bundle);
            }
        };
    }

    public C22580us(List<C22460ss> list) {
        yf0.m143219a((Collection) list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final C22580us m141758a(Bundle bundle) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(Integer.toString(0, 36));
        return new C22580us(parcelableArrayList == null ? yf0.m143224h() : C21677gk.m136727a(C22460ss.f158449t, parcelableArrayList));
    }
}
