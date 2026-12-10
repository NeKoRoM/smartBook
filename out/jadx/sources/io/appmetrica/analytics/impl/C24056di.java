package io.appmetrica.analytics.impl;

import androidx.annotation.Nullable;
import io.appmetrica.analytics.Revenue;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.di */
/* JADX INFO: loaded from: classes5.dex */
public final class C24056di implements InterfaceC24352on {

    /* JADX INFO: renamed from: a */
    public final C24326nn f164601a = new C24326nn();

    @Override // io.appmetrica.analytics.impl.InterfaceC24352on
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24300mn mo143960a(@Nullable Revenue revenue) {
        C24300mn c24300mn;
        C24326nn c24326nn = this.f164601a;
        C24160hf c24160hf = new C24160hf();
        Integer num = revenue.quantity;
        if (num == null || num.intValue() > 0) {
            c24300mn = new C24300mn(c24160hf, true, "");
        } else {
            c24300mn = new C24300mn(c24160hf, false, "Invalid quantity value " + num);
        }
        List<C24300mn> listAsList = Arrays.asList(c24300mn);
        c24326nn.getClass();
        return c24326nn.mo143960a(listAsList);
    }
}
