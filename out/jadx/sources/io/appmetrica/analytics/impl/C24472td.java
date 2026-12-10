package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Collection;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.td */
/* JADX INFO: loaded from: classes.dex */
public final class C24472td implements InterfaceC24352on {

    /* JADX INFO: renamed from: a */
    public final String f165767a;

    public C24472td(@NonNull String str) {
        this.f165767a = str;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24352on
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24300mn mo143960a(@Nullable Collection<Object> collection) {
        if (!AbstractC24168hn.m145266a((Collection) collection)) {
            return new C24300mn(this, true, "");
        }
        return new C24300mn(this, false, this.f165767a + " is null or empty.");
    }
}
