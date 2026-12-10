package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", m151441f = "Deprecated.kt", m151442l = {68}, m151443m = "elementAt")
final class ChannelsKt__DeprecatedKt$elementAt$1<E> extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    int f180989l;

    /* JADX INFO: renamed from: m */
    int f180990m;

    /* JADX INFO: renamed from: n */
    Object f180991n;

    /* JADX INFO: renamed from: o */
    Object f180992o;

    /* JADX INFO: renamed from: p */
    /* synthetic */ Object f180993p;

    /* JADX INFO: renamed from: q */
    int f180994q;

    ChannelsKt__DeprecatedKt$elementAt$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f180993p = obj;
        this.f180994q |= Integer.MIN_VALUE;
        return ChannelsKt__DeprecatedKt.m158952d(null, 0, this);
    }
}
