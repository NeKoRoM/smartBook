package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ik */
/* JADX INFO: loaded from: classes11.dex */
public final class C24192ik implements InterfaceC24352on {

    /* JADX INFO: renamed from: a */
    public final C24329o0 f165066a;

    public C24192ik(@NonNull C24329o0 c24329o0) {
        this.f165066a = c24329o0;
    }

    /* JADX INFO: renamed from: a */
    public final C24300mn m145329a() {
        return mo143960a((Void) null);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24352on
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24300mn mo143960a(@Nullable Void r3) {
        boolean z2;
        this.f165066a.getClass();
        synchronized (C24303n0.class) {
            z2 = C24303n0.f165364f;
        }
        return z2 ? new C24300mn(this, true, "") : new C24300mn(this, false, "AppMetrica isn't initialized. Use AppMetrica#activate(android.content.Context, String) method to activate.");
    }
}
