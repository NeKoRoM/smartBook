package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.yj */
/* JADX INFO: loaded from: classes11.dex */
public final class C24608yj implements InterfaceC24471tc {
    @Override // io.appmetrica.analytics.impl.InterfaceC24471tc
    /* JADX INFO: renamed from: a */
    public final void mo145833a(@NotNull Context context) {
        AbstractC23786Sl abstractC23786SlM144537a = C23762Rl.m144537a(C24246kl.class);
        ProtobufStateStorage<Object> protobufStateStorageMo144352a = abstractC23786SlM144537a.mo144352a(context, abstractC23786SlM144537a.mo144354d(context));
        C24246kl c24246kl = (C24246kl) protobufStateStorageMo144352a.read();
        C24220jl c24220jlM145413a = c24246kl.m145413a(c24246kl.f165224m);
        c24220jlM145413a.f165135o = 0L;
        protobufStateStorageMo144352a.save(new C24246kl(c24220jlM145413a));
    }
}
