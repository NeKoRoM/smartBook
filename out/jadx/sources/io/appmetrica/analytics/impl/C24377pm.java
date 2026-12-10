package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.data.TempCacheStorage;
import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.pm */
/* JADX INFO: loaded from: classes13.dex */
public final class C24377pm implements TempCacheStorage {

    /* JADX INFO: renamed from: a */
    public final TempCacheStorage f165539a;

    public C24377pm(@NotNull Context context, @NotNull EnumC23810Tl enumC23810Tl, @NotNull TempCacheStorage tempCacheStorage) {
        this.f165539a = tempCacheStorage;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.TempCacheStorage
    @Nullable
    public final TempCacheStorage.Entry get(@NotNull String str) {
        return this.f165539a.get(str);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.TempCacheStorage
    @NotNull
    public final Collection<TempCacheStorage.Entry> get(@NotNull String str, int i3) {
        return this.f165539a.get(str, i3);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.TempCacheStorage
    public final long put(@NotNull String str, long j3, @NotNull byte[] bArr) {
        return this.f165539a.put(str, j3, bArr);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.TempCacheStorage
    public final void remove(long j3) {
        this.f165539a.remove(j3);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.TempCacheStorage
    public final void removeOlderThan(@NotNull String str, long j3) {
        this.f165539a.removeOlderThan(str, j3);
    }
}
