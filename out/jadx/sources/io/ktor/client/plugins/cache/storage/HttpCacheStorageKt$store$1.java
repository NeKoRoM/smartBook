package io.ktor.client.plugins.cache.storage;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.plugins.cache.storage.HttpCacheStorageKt", m151441f = "HttpCacheStorage.kt", m151442l = {IronSourceConstants.SET_NETWORK_DATA}, m151443m = "store")
final class HttpCacheStorageKt$store$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f167191l;

    /* JADX INFO: renamed from: m */
    Object f167192m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f167193n;

    /* JADX INFO: renamed from: o */
    int f167194o;

    HttpCacheStorageKt$store$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f167193n = obj;
        this.f167194o |= Integer.MIN_VALUE;
        return HttpCacheStorageKt.m146575d(null, null, null, this);
    }
}
