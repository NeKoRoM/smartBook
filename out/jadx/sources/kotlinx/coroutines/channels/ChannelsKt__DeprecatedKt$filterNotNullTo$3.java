package kotlinx.coroutines.channels;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.coroutines.channels.SendChannel;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", m151441f = "Deprecated.kt", m151442l = {IronSourceConstants.INIT_COMPLETE, 272}, m151443m = "filterNotNullTo")
final class ChannelsKt__DeprecatedKt$filterNotNullTo$3<E, C extends SendChannel<? super E>> extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f181024l;

    /* JADX INFO: renamed from: m */
    Object f181025m;

    /* JADX INFO: renamed from: n */
    Object f181026n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f181027o;

    /* JADX INFO: renamed from: p */
    int f181028p;

    ChannelsKt__DeprecatedKt$filterNotNullTo$3(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f181027o = obj;
        this.f181028p |= Integer.MIN_VALUE;
        return ChannelsKt__DeprecatedKt.m158955g(null, null, this);
    }
}
