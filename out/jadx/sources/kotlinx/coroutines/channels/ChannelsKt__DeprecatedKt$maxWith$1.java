package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", m151441f = "Deprecated.kt", m151442l = {450, 452}, m151443m = "maxWith")
final class ChannelsKt__DeprecatedKt$maxWith$1<E> extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f181080l;

    /* JADX INFO: renamed from: m */
    Object f181081m;

    /* JADX INFO: renamed from: n */
    Object f181082n;

    /* JADX INFO: renamed from: o */
    Object f181083o;

    /* JADX INFO: renamed from: p */
    /* synthetic */ Object f181084p;

    /* JADX INFO: renamed from: q */
    int f181085q;

    ChannelsKt__DeprecatedKt$maxWith$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f181084p = obj;
        this.f181085q |= Integer.MIN_VALUE;
        return ChannelsKt__DeprecatedKt.m158962n(null, null, this);
    }
}
