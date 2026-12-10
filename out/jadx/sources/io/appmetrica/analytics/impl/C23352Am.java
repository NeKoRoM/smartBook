package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import io.appmetrica.analytics.ValidationException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Am */
/* JADX INFO: loaded from: classes5.dex */
public class C23352Am implements InterfaceC24352on {

    /* JADX INFO: renamed from: a */
    public final InterfaceC24352on f162974a;

    public C23352Am(@NonNull InterfaceC24352on interfaceC24352on) {
        this.f162974a = interfaceC24352on;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24352on
    /* JADX INFO: renamed from: a */
    public final C24300mn mo143960a(@Nullable Object obj) {
        C24300mn c24300mnMo143960a = this.f162974a.mo143960a(obj);
        if (c24300mnMo143960a.f165360a) {
            return c24300mnMo143960a;
        }
        throw new ValidationException(c24300mnMo143960a.f165361b);
    }

    @NonNull
    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    public final InterfaceC24352on m143961a() {
        return this.f162974a;
    }
}
