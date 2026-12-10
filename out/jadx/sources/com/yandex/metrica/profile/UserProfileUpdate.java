package com.yandex.metrica.profile;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.p356ob.InterfaceC20034Hf;

/* JADX INFO: loaded from: classes7.dex */
public class UserProfileUpdate<T extends InterfaceC20034Hf> {

    /* JADX INFO: renamed from: a */
    final InterfaceC20034Hf f149489a;

    UserProfileUpdate(InterfaceC20034Hf interfaceC20034Hf) {
        this.f149489a = interfaceC20034Hf;
    }

    @NonNull
    public T getUserProfileUpdatePatcher() {
        return (T) this.f149489a;
    }
}
