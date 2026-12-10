package com.yandex.metrica.profile;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.p356ob.C19884Bf;
import com.yandex.metrica.impl.p356ob.C19909Cf;
import com.yandex.metrica.impl.p356ob.C20970rf;
import com.yandex.metrica.impl.p356ob.C20997sf;
import com.yandex.metrica.impl.p356ob.C21078vf;
import com.yandex.metrica.impl.p356ob.InterfaceC20034Hf;
import com.yandex.metrica.impl.p356ob.InterfaceC20916pf;
import com.yandex.metrica.impl.p356ob.InterfaceC21060uo;

/* JADX INFO: loaded from: classes13.dex */
public class BooleanAttribute {

    /* JADX INFO: renamed from: a */
    private final C21078vf f149481a;

    BooleanAttribute(String str, InterfaceC21060uo interfaceC21060uo, InterfaceC20916pf interfaceC20916pf) {
        this.f149481a = new C21078vf(str, interfaceC21060uo, interfaceC20916pf);
    }

    @NonNull
    public UserProfileUpdate<? extends InterfaceC20034Hf> withValue(boolean z2) {
        return new UserProfileUpdate<>(new C20970rf(this.f149481a.m133171a(), z2, this.f149481a.m133172b(), new C20997sf(this.f149481a.m133173c())));
    }

    @NonNull
    public UserProfileUpdate<? extends InterfaceC20034Hf> withValueIfUndefined(boolean z2) {
        return new UserProfileUpdate<>(new C20970rf(this.f149481a.m133171a(), z2, this.f149481a.m133172b(), new C19909Cf(this.f149481a.m133173c())));
    }

    @NonNull
    public UserProfileUpdate<? extends InterfaceC20034Hf> withValueReset() {
        return new UserProfileUpdate<>(new C19884Bf(3, this.f149481a.m133171a(), this.f149481a.m133172b(), this.f149481a.m133173c()));
    }
}
