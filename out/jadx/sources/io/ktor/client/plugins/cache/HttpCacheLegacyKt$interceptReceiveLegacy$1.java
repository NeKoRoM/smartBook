package io.ktor.client.plugins.cache;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.plugins.cache.HttpCacheLegacyKt", m151441f = "HttpCacheLegacy.kt", m151442l = {IronSourceConstants.RETRY_LIMIT, 63, IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_OPEN_SUCCESSFULLY}, m151443m = "interceptReceiveLegacy")
final class HttpCacheLegacyKt$interceptReceiveLegacy$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f167066l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f167067m;

    /* JADX INFO: renamed from: n */
    int f167068n;

    HttpCacheLegacyKt$interceptReceiveLegacy$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f167067m = obj;
        this.f167068n |= Integer.MIN_VALUE;
        return HttpCacheLegacyKt.m146529f(null, null, null, null, this);
    }
}
