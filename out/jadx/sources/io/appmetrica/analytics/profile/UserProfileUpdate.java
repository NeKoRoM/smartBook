package io.appmetrica.analytics.profile;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.impl.AbstractC24051dd;
import io.appmetrica.analytics.impl.InterfaceC23980an;

/* JADX INFO: loaded from: classes9.dex */
public class UserProfileUpdate<T extends InterfaceC23980an> {

    /* JADX INFO: renamed from: a */
    private final InterfaceC23980an f166327a;

    UserProfileUpdate(AbstractC24051dd abstractC24051dd) {
        this.f166327a = abstractC24051dd;
    }

    @NonNull
    public T getUserProfileUpdatePatcher() {
        return (T) this.f166327a;
    }
}
