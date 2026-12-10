package com.yandex.mobile.ads.impl;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.jv */
/* JADX INFO: loaded from: classes12.dex */
public final class C21886jv implements InterfaceC21752hv {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final yn0 f154317a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final di1 f154318b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C22210ou f154319c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final CoroutineDispatcher f154320d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private C21503dv f154321e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final Mutex f154322f;

    public C21886jv(@NotNull yn0 localDataSource, @NotNull di1 remoteDataSource, @NotNull C22210ou dataMerger, @NotNull CoroutineDispatcher ioDispatcher) {
        Intrinsics.m151744j(localDataSource, "localDataSource");
        Intrinsics.m151744j(remoteDataSource, "remoteDataSource");
        Intrinsics.m151744j(dataMerger, "dataMerger");
        Intrinsics.m151744j(ioDispatcher, "ioDispatcher");
        this.f154317a = localDataSource;
        this.f154318b = remoteDataSource;
        this.f154319c = dataMerger;
        this.f154320d = ioDispatcher;
        this.f154322f = MutexKt.m159734b(false, 1, null);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21752hv
    @Nullable
    /* JADX INFO: renamed from: a */
    public final Object mo137093a(boolean z2, @NotNull ContinuationImpl continuationImpl) {
        return BuildersKt.m158288g(this.f154320d, new C21815iv(this, z2, null), continuationImpl);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21752hv
    /* JADX INFO: renamed from: a */
    public final void mo137094a(boolean z2) {
        this.f154317a.mo143277a(z2);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21752hv
    /* JADX INFO: renamed from: a */
    public final boolean mo137095a() {
        return this.f154317a.mo143276a().m143625c().m141180a();
    }
}
