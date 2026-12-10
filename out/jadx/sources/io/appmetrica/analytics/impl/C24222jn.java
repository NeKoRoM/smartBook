package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.jn */
/* JADX INFO: loaded from: classes11.dex */
public final class C24222jn implements InterfaceC23512Ha {
    @Override // io.appmetrica.analytics.impl.InterfaceC23512Ha
    @Nullable
    /* JADX INFO: renamed from: a */
    public final String mo144216a(@NotNull Context context) {
        ProtobufStateStorage<Object> protobufStateStorageMo144352a;
        C24246kl c24246kl;
        try {
            AbstractC23786Sl abstractC23786SlM144537a = C23762Rl.m144537a(C24246kl.class);
            if (abstractC23786SlM144537a != null && (protobufStateStorageMo144352a = abstractC23786SlM144537a.mo144352a(context, abstractC23786SlM144537a.mo144353c(context))) != null && (c24246kl = (C24246kl) protobufStateStorageMo144352a.read()) != null) {
                return c24246kl.f165212a;
            }
        } catch (Throwable unused) {
        }
        return null;
    }
}
