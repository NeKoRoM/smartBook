package io.ktor.client.plugins.cache;

import com.json.InterfaceC13347c3;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.plugins.cache.HttpCacheLegacyKt", m151441f = "HttpCacheLegacy.kt", m151442l = {InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL}, m151443m = "cacheResponse")
final class HttpCacheLegacyKt$cacheResponse$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f167064l;

    /* JADX INFO: renamed from: m */
    int f167065m;

    HttpCacheLegacyKt$cacheResponse$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f167064l = obj;
        this.f167065m |= Integer.MIN_VALUE;
        return HttpCacheLegacyKt.m146525b(null, null, this);
    }
}
