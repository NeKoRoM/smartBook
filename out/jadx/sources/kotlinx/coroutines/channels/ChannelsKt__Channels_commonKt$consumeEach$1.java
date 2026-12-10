package kotlinx.coroutines.channels;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 176)
@DebugMetadata(m151440c = "kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt", m151441f = "Channels.common.kt", m151442l = {IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_WAS_ALREADY_INITIALIZED_EVENT}, m151443m = "consumeEach")
final class ChannelsKt__Channels_commonKt$consumeEach$1<E> extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f180944l;

    /* JADX INFO: renamed from: m */
    Object f180945m;

    /* JADX INFO: renamed from: n */
    Object f180946n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f180947o;

    /* JADX INFO: renamed from: p */
    int f180948p;

    ChannelsKt__Channels_commonKt$consumeEach$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f180947o = obj;
        this.f180948p |= Integer.MIN_VALUE;
        return ChannelsKt__Channels_commonKt.m158947b(null, null, this);
    }
}
