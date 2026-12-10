package io.ktor.client.engine.cio;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.engine.cio.Endpoint", m151441f = "Endpoint.kt", m151442l = {TsExtractor.TS_STREAM_TYPE_HDMV_DTS}, m151443m = "createPipeline")
final class Endpoint$createPipeline$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f166605l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f166606m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Endpoint f166607n;

    /* JADX INFO: renamed from: o */
    int f166608o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Endpoint$createPipeline$1(Endpoint endpoint, Continuation continuation) {
        super(continuation);
        this.f166607n = endpoint;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f166606m = obj;
        this.f166608o |= Integer.MIN_VALUE;
        return this.f166607n.m146212q(null, this);
    }
}
