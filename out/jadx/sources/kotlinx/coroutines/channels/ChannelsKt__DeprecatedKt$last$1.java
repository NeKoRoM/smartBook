package kotlinx.coroutines.channels;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", m151441f = "Deprecated.kt", m151442l = {127, TsExtractor.TS_STREAM_TYPE_HDMV_DTS}, m151443m = "last")
final class ChannelsKt__DeprecatedKt$last$1<E> extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f181048l;

    /* JADX INFO: renamed from: m */
    Object f181049m;

    /* JADX INFO: renamed from: n */
    Object f181050n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f181051o;

    /* JADX INFO: renamed from: p */
    int f181052p;

    ChannelsKt__DeprecatedKt$last$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f181051o = obj;
        this.f181052p |= Integer.MIN_VALUE;
        return ChannelsKt__DeprecatedKt.m158959k(null, this);
    }
}
