package kotlinx.coroutines.flow.internal;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.flow.internal.ChannelFlowMerge$collectTo$2", m151441f = "Merge.kt", m151442l = {IronSourceConstants.RETRY_LIMIT}, m151443m = "emit")
final class ChannelFlowMerge$collectTo$2$emit$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f182085l;

    /* JADX INFO: renamed from: m */
    Object f182086m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f182087n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ChannelFlowMerge$collectTo$2 f182088o;

    /* JADX INFO: renamed from: p */
    int f182089p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChannelFlowMerge$collectTo$2$emit$1(ChannelFlowMerge$collectTo$2 channelFlowMerge$collectTo$2, Continuation continuation) {
        super(continuation);
        this.f182088o = channelFlowMerge$collectTo$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f182087n = obj;
        this.f182089p |= Integer.MIN_VALUE;
        return this.f182088o.emit(null, this);
    }
}
