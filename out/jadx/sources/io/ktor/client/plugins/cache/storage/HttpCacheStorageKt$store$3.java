package io.ktor.client.plugins.cache.storage;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.plugins.cache.storage.HttpCacheStorageKt", m151441f = "HttpCacheStorage.kt", m151442l = {108, 121}, m151443m = "store")
final class HttpCacheStorageKt$store$3 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f167195l;

    /* JADX INFO: renamed from: m */
    Object f167196m;

    /* JADX INFO: renamed from: n */
    Object f167197n;

    /* JADX INFO: renamed from: o */
    Object f167198o;

    /* JADX INFO: renamed from: p */
    /* synthetic */ Object f167199p;

    /* JADX INFO: renamed from: q */
    int f167200q;

    HttpCacheStorageKt$store$3(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f167199p = obj;
        this.f167200q |= Integer.MIN_VALUE;
        return HttpCacheStorageKt.m146573b(null, null, null, this);
    }
}
