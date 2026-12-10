package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", m151441f = "Deprecated.kt", m151442l = {477}, m151443m = "none")
final class ChannelsKt__DeprecatedKt$none$1<E> extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f181092l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f181093m;

    /* JADX INFO: renamed from: n */
    int f181094n;

    ChannelsKt__DeprecatedKt$none$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f181093m = obj;
        this.f181094n |= Integer.MIN_VALUE;
        return ChannelsKt__DeprecatedKt.m158964p(null, this);
    }
}
