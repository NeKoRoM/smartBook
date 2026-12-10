package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.channels.ReceiveChannel$DefaultImpls", m151441f = "Channel.kt", m151442l = {380}, m151443m = "receiveOrNull")
final class ReceiveChannel$receiveOrNull$1<E> extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f181160l;

    /* JADX INFO: renamed from: m */
    int f181161m;

    ReceiveChannel$receiveOrNull$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f181160l = obj;
        this.f181161m |= Integer.MIN_VALUE;
        return ReceiveChannel.DefaultImpls.m158989b(null, this);
    }
}
