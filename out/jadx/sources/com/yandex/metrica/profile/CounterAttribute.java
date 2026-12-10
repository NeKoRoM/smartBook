package com.yandex.metrica.profile;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.p356ob.C21051uf;
import com.yandex.metrica.impl.p356ob.C21078vf;
import com.yandex.metrica.impl.p356ob.InterfaceC20034Hf;
import com.yandex.metrica.impl.p356ob.InterfaceC20916pf;
import com.yandex.metrica.impl.p356ob.InterfaceC21060uo;

/* JADX INFO: loaded from: classes7.dex */
public final class CounterAttribute {

    /* JADX INFO: renamed from: a */
    private final C21078vf f149482a;

    CounterAttribute(String str, InterfaceC21060uo interfaceC21060uo, InterfaceC20916pf interfaceC20916pf) {
        this.f149482a = new C21078vf(str, interfaceC21060uo, interfaceC20916pf);
    }

    @NonNull
    public UserProfileUpdate<? extends InterfaceC20034Hf> withDelta(double d3) {
        return new UserProfileUpdate<>(new C21051uf(this.f149482a.m133171a(), d3));
    }
}
