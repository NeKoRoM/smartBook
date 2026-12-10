package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.wd */
/* JADX INFO: loaded from: classes11.dex */
public final class C24550wd implements InterfaceC24352on {

    /* JADX INFO: renamed from: a */
    public final String f165910a;

    public C24550wd(@NonNull String str) {
        this.f165910a = str;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24352on
    /* JADX INFO: renamed from: a */
    public final C24300mn mo143960a(@Nullable Object obj) {
        if (obj != null) {
            return new C24300mn(this, true, "");
        }
        return new C24300mn(this, false, this.f165910a + " is null.");
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public final String m145934a() {
        return this.f165910a;
    }
}
