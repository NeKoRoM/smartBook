package io.appmetrica.analytics.impl;

import androidx.annotation.Nullable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.kb */
/* JADX INFO: loaded from: classes11.dex */
public final class C24236kb implements InterfaceC24352on {
    @Override // io.appmetrica.analytics.impl.InterfaceC24352on
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24300mn mo143960a(@Nullable String str) {
        if (str == null) {
            return new C24300mn(this, false, "key is null");
        }
        if (str.startsWith("appmetrica")) {
            return new C24300mn(this, false, "key starts with appmetrica");
        }
        return str.length() > 200 ? new C24300mn(this, false, "key length more then 200 characters") : new C24300mn(this, true, "");
    }
}
