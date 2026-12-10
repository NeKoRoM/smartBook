package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.C19817i;
import com.yandex.metrica.CounterConfiguration;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.u1 */
/* JADX INFO: loaded from: classes14.dex */
class C21037u1 extends AbstractC20068J {
    C21037u1(Context context, C20346U3 c20346u3, @NonNull C19817i c19817i, C20849n2 c20849n2) {
        this(context, c20346u3, c19817i, c20849n2, new C20094K0(context));
    }

    private C21037u1(@NonNull Context context, @NonNull C20346U3 c20346u3, @NonNull C19817i c19817i, @NonNull C20849n2 c20849n2, @NonNull C20094K0 c20094k0) {
        this(context, c20849n2, c19817i, new C20768k2(c20346u3, new CounterConfiguration(c19817i), c19817i.userProfileID), c20094k0, C20442Y.m131616g().m131625j(), new C21134xh(), new C21107wh(null, null), new C19976F7(), new C19851A7(), new C21043u7(), new C20989s7(), new C20500a7(c20094k0));
    }

    @VisibleForTesting
    C21037u1(Context context, C20849n2 c20849n2, @NonNull C19817i c19817i, C20768k2 c20768k2, @NonNull C20094K0 c20094k0, @NonNull InterfaceC20041Hm interfaceC20041Hm, @NonNull C21134xh c21134xh, @NonNull C21107wh c21107wh, @NonNull C19976F7 c19976f7, @NonNull C19851A7 c19851a7, @NonNull C21043u7 c21043u7, @NonNull C20989s7 c20989s7, @NonNull C20500a7 c20500a7) {
        super(context, c20849n2, c20768k2, c20094k0, interfaceC20041Hm, c21134xh.m133384a(c20849n2.m132652b(), c19817i.apiKey, false), c21107wh, c19976f7, c19851a7, c21043u7, c20989s7, c20500a7);
    }
}
