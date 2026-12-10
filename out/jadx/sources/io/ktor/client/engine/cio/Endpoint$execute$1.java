package io.ktor.client.engine.cio;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.engine.cio.Endpoint", m151441f = "Endpoint.kt", m151442l = {IronSourceConstants.RETRY_LIMIT, 68, 69}, m151443m = "execute")
final class Endpoint$execute$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f166610l;

    /* JADX INFO: renamed from: m */
    Object f166611m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f166612n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Endpoint f166613o;

    /* JADX INFO: renamed from: p */
    int f166614p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Endpoint$execute$1(Endpoint endpoint, Continuation continuation) {
        super(continuation);
        this.f166613o = endpoint;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f166612n = obj;
        this.f166614p |= Integer.MIN_VALUE;
        return this.f166613o.m146218r(null, null, this);
    }
}
