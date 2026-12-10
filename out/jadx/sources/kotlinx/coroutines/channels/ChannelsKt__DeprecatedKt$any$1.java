package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", m151441f = "Deprecated.kt", m151442l = {434}, m151443m = "any")
final class ChannelsKt__DeprecatedKt$any$1<E> extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f180955l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f180956m;

    /* JADX INFO: renamed from: n */
    int f180957n;

    ChannelsKt__DeprecatedKt$any$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f180956m = obj;
        this.f180957n |= Integer.MIN_VALUE;
        return ChannelsKt__DeprecatedKt.m158949a(null, this);
    }
}
