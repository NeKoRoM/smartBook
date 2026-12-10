package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Map;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Dh */
/* JADX INFO: loaded from: classes12.dex */
public final class C23422Dh implements InterfaceC24352on {

    /* JADX INFO: renamed from: a */
    public final Map f163121a;

    public C23422Dh(@NonNull Map<String, ?> map) {
        this.f163121a = map;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24352on
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24300mn mo143960a(@Nullable String str) {
        return this.f163121a.containsKey(str) ? new C24300mn(this, false, String.format("Failed to activate AppMetrica with provided apiKey ApiKey %s has already been used by another reporter.", str)) : new C24300mn(this, true, "");
    }
}
