package coil.intercept;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import okhttp3.internal.p420ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "coil.intercept.EngineInterceptor", m151441f = "EngineInterceptor.kt", m151442l = {WebSocketProtocol.PAYLOAD_SHORT, TsExtractor.TS_STREAM_TYPE_HDMV_DTS, 148}, m151443m = "execute")
final class EngineInterceptor$execute$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f50111l;

    /* JADX INFO: renamed from: m */
    Object f50112m;

    /* JADX INFO: renamed from: n */
    Object f50113n;

    /* JADX INFO: renamed from: o */
    Object f50114o;

    /* JADX INFO: renamed from: p */
    Object f50115p;

    /* JADX INFO: renamed from: q */
    Object f50116q;

    /* JADX INFO: renamed from: r */
    Object f50117r;

    /* JADX INFO: renamed from: s */
    Object f50118s;

    /* JADX INFO: renamed from: t */
    /* synthetic */ Object f50119t;

    /* JADX INFO: renamed from: u */
    final /* synthetic */ EngineInterceptor f50120u;

    /* JADX INFO: renamed from: v */
    int f50121v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    EngineInterceptor$execute$1(EngineInterceptor engineInterceptor, Continuation continuation) {
        super(continuation);
        this.f50120u = engineInterceptor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f50119t = obj;
        this.f50121v |= Integer.MIN_VALUE;
        return this.f50120u.m43029j(null, null, null, null, this);
    }
}
