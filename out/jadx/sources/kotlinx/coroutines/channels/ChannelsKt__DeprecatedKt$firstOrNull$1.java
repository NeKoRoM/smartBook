package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", m151441f = "Deprecated.kt", m151442l = {105}, m151443m = "firstOrNull")
final class ChannelsKt__DeprecatedKt$firstOrNull$1<E> extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f181033l;

    /* JADX INFO: renamed from: m */
    Object f181034m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f181035n;

    /* JADX INFO: renamed from: o */
    int f181036o;

    ChannelsKt__DeprecatedKt$firstOrNull$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f181035n = obj;
        this.f181036o |= Integer.MIN_VALUE;
        return ChannelsKt__DeprecatedKt.m158957i(null, this);
    }
}
