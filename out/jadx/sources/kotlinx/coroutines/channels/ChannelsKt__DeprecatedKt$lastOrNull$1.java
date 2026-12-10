package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", m151441f = "Deprecated.kt", m151442l = {153, 156}, m151443m = "lastOrNull")
final class ChannelsKt__DeprecatedKt$lastOrNull$1<E> extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f181060l;

    /* JADX INFO: renamed from: m */
    Object f181061m;

    /* JADX INFO: renamed from: n */
    Object f181062n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f181063o;

    /* JADX INFO: renamed from: p */
    int f181064p;

    ChannelsKt__DeprecatedKt$lastOrNull$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f181063o = obj;
        this.f181064p |= Integer.MIN_VALUE;
        return ChannelsKt__DeprecatedKt.m158961m(null, this);
    }
}
