package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.channels.TickerChannelsKt", m151441f = "TickerChannels.kt", m151442l = {102, 104, 105}, m151443m = "fixedDelayTicker")
final class TickerChannelsKt$fixedDelayTicker$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    long f181162l;

    /* JADX INFO: renamed from: m */
    Object f181163m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f181164n;

    /* JADX INFO: renamed from: o */
    int f181165o;

    TickerChannelsKt$fixedDelayTicker$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f181164n = obj;
        this.f181165o |= Integer.MIN_VALUE;
        return TickerChannelsKt.m158993c(0L, 0L, null, this);
    }
}
