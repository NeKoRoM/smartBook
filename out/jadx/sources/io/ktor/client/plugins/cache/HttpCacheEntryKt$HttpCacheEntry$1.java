package io.ktor.client.plugins.cache;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.plugins.cache.HttpCacheEntryKt", m151441f = "HttpCacheEntry.kt", m151442l = {17}, m151443m = "HttpCacheEntry")
final class HttpCacheEntryKt$HttpCacheEntry$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f167057l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f167058m;

    /* JADX INFO: renamed from: n */
    int f167059n;

    HttpCacheEntryKt$HttpCacheEntry$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f167058m = obj;
        this.f167059n |= Integer.MIN_VALUE;
        return HttpCacheEntryKt.m146514a(null, this);
    }
}
