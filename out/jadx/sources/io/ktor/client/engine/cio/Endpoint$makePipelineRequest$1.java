package io.ktor.client.engine.cio;

import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.engine.cio.Endpoint", m151441f = "Endpoint.kt", m151442l = {IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_WAS_ALREADY_INITIALIZED_EVENT, TsExtractor.TS_STREAM_TYPE_DVBSUBS}, m151443m = "makePipelineRequest")
final class Endpoint$makePipelineRequest$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f166627l;

    /* JADX INFO: renamed from: m */
    Object f166628m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f166629n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Endpoint f166630o;

    /* JADX INFO: renamed from: p */
    int f166631p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Endpoint$makePipelineRequest$1(Endpoint endpoint, Continuation continuation) {
        super(continuation);
        this.f166630o = endpoint;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f166629n = obj;
        this.f166631p |= Integer.MIN_VALUE;
        return this.f166630o.m146215v(null, this);
    }
}
