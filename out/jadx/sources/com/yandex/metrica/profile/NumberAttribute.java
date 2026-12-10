package com.yandex.metrica.profile;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.p356ob.C19884Bf;
import com.yandex.metrica.impl.p356ob.C19909Cf;
import com.yandex.metrica.impl.p356ob.C20017Gn;
import com.yandex.metrica.impl.p356ob.C20997sf;
import com.yandex.metrica.impl.p356ob.C21078vf;
import com.yandex.metrica.impl.p356ob.C21105wf;
import com.yandex.metrica.impl.p356ob.C21132xf;
import com.yandex.metrica.impl.p356ob.C21186zf;
import com.yandex.metrica.impl.p356ob.InterfaceC20034Hf;
import com.yandex.metrica.impl.p356ob.InterfaceC20916pf;
import com.yandex.metrica.impl.p356ob.InterfaceC21060uo;

/* JADX INFO: loaded from: classes.dex */
public final class NumberAttribute {

    /* JADX INFO: renamed from: a */
    private final C21078vf f149484a;

    NumberAttribute(String str, InterfaceC21060uo interfaceC21060uo, InterfaceC20916pf interfaceC20916pf) {
        this.f149484a = new C21078vf(str, interfaceC21060uo, interfaceC20916pf);
    }

    @NonNull
    public UserProfileUpdate<? extends InterfaceC20034Hf> withValue(double d3) {
        return new UserProfileUpdate<>(new C21186zf(this.f149484a.m133171a(), d3, new C21105wf(), new C20997sf(new C21132xf(new C20017Gn(100)))));
    }

    @NonNull
    public UserProfileUpdate<? extends InterfaceC20034Hf> withValueIfUndefined(double d3) {
        return new UserProfileUpdate<>(new C21186zf(this.f149484a.m133171a(), d3, new C21105wf(), new C19909Cf(new C21132xf(new C20017Gn(100)))));
    }

    @NonNull
    public UserProfileUpdate<? extends InterfaceC20034Hf> withValueReset() {
        return new UserProfileUpdate<>(new C19884Bf(1, this.f149484a.m133171a(), new C21105wf(), new C21132xf(new C20017Gn(100))));
    }
}
