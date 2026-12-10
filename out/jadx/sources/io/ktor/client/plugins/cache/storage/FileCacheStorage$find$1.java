package io.ktor.client.plugins.cache.storage;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.plugins.cache.storage.FileCacheStorage", m151441f = "FileCacheStorage.kt", m151442l = {77}, m151443m = "find")
final class FileCacheStorage$find$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f167117l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f167118m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ FileCacheStorage f167119n;

    /* JADX INFO: renamed from: o */
    int f167120o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FileCacheStorage$find$1(FileCacheStorage fileCacheStorage, Continuation continuation) {
        super(continuation);
        this.f167119n = fileCacheStorage;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f167118m = obj;
        this.f167120o |= Integer.MIN_VALUE;
        return this.f167119n.mo146538b(null, null, this);
    }
}
