package com.yandex.metrica.profile;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.p356ob.C19884Bf;
import com.yandex.metrica.impl.p356ob.C19909Cf;
import com.yandex.metrica.impl.p356ob.C19959Ef;
import com.yandex.metrica.impl.p356ob.C20997sf;
import com.yandex.metrica.impl.p356ob.C21078vf;
import com.yandex.metrica.impl.p356ob.InterfaceC20034Hf;
import com.yandex.metrica.impl.p356ob.InterfaceC20242Pn;
import com.yandex.metrica.impl.p356ob.InterfaceC20916pf;
import com.yandex.metrica.impl.p356ob.InterfaceC21060uo;

/* JADX INFO: loaded from: classes3.dex */
public class StringAttribute {

    /* JADX INFO: renamed from: a */
    private final InterfaceC20242Pn f149485a;

    /* JADX INFO: renamed from: b */
    private final C21078vf f149486b;

    StringAttribute(String str, InterfaceC20242Pn interfaceC20242Pn, InterfaceC21060uo interfaceC21060uo, InterfaceC20916pf interfaceC20916pf) {
        this.f149486b = new C21078vf(str, interfaceC21060uo, interfaceC20916pf);
        this.f149485a = interfaceC20242Pn;
    }

    @NonNull
    public UserProfileUpdate<? extends InterfaceC20034Hf> withValue(@NonNull String str) {
        return new UserProfileUpdate<>(new C19959Ef(this.f149486b.m133171a(), str, this.f149485a, this.f149486b.m133172b(), new C20997sf(this.f149486b.m133173c())));
    }

    @NonNull
    public UserProfileUpdate<? extends InterfaceC20034Hf> withValueIfUndefined(@NonNull String str) {
        return new UserProfileUpdate<>(new C19959Ef(this.f149486b.m133171a(), str, this.f149485a, this.f149486b.m133172b(), new C19909Cf(this.f149486b.m133173c())));
    }

    @NonNull
    public UserProfileUpdate<? extends InterfaceC20034Hf> withValueReset() {
        return new UserProfileUpdate<>(new C19884Bf(0, this.f149486b.m133171a(), this.f149486b.m133172b(), this.f149486b.m133173c()));
    }
}
