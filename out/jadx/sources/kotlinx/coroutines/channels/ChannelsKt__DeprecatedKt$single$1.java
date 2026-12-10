package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", m151441f = "Deprecated.kt", m151442l = {166, 169}, m151443m = "single")
final class ChannelsKt__DeprecatedKt$single$1<E> extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f181098l;

    /* JADX INFO: renamed from: m */
    Object f181099m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f181100n;

    /* JADX INFO: renamed from: o */
    int f181101o;

    ChannelsKt__DeprecatedKt$single$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f181100n = obj;
        this.f181101o |= Integer.MIN_VALUE;
        return ChannelsKt__DeprecatedKt.m158965q(null, this);
    }
}
