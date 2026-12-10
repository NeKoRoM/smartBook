package kotlinx.coroutines.channels;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.channels.TickerChannelsKt", m151441f = "TickerChannels.kt", m151442l = {80, IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_NOT_EXIST, 90, 92}, m151443m = "fixedPeriodTicker")
final class TickerChannelsKt$fixedPeriodTicker$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    long f181166l;

    /* JADX INFO: renamed from: m */
    long f181167m;

    /* JADX INFO: renamed from: n */
    Object f181168n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f181169o;

    /* JADX INFO: renamed from: p */
    int f181170p;

    TickerChannelsKt$fixedPeriodTicker$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f181169o = obj;
        this.f181170p |= Integer.MIN_VALUE;
        return TickerChannelsKt.m158994d(0L, 0L, null, this);
    }
}
