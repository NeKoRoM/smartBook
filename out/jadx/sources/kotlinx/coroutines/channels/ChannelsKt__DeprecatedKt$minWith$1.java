package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", m151441f = "Deprecated.kt", m151442l = {464, 466}, m151443m = "minWith")
final class ChannelsKt__DeprecatedKt$minWith$1<E> extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f181086l;

    /* JADX INFO: renamed from: m */
    Object f181087m;

    /* JADX INFO: renamed from: n */
    Object f181088n;

    /* JADX INFO: renamed from: o */
    Object f181089o;

    /* JADX INFO: renamed from: p */
    /* synthetic */ Object f181090p;

    /* JADX INFO: renamed from: q */
    int f181091q;

    ChannelsKt__DeprecatedKt$minWith$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f181090p = obj;
        this.f181091q |= Integer.MIN_VALUE;
        return ChannelsKt__DeprecatedKt.m158963o(null, null, this);
    }
}
