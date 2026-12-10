package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 176)
@DebugMetadata(m151440c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", m151441f = "Deprecated.kt", m151442l = {41}, m151443m = "consumeEach")
final class ChannelsKt__DeprecatedKt$consumeEach$1<E> extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f180958l;

    /* JADX INFO: renamed from: m */
    Object f180959m;

    /* JADX INFO: renamed from: n */
    Object f180960n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f180961o;

    /* JADX INFO: renamed from: p */
    int f180962p;

    ChannelsKt__DeprecatedKt$consumeEach$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f180961o = obj;
        this.f180962p |= Integer.MIN_VALUE;
        return ChannelsKt__DeprecatedKt.m158950b(null, null, this);
    }
}
