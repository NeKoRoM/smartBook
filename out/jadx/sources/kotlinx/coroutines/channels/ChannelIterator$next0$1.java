package kotlinx.coroutines.channels;

import com.json.mediationsdk.logger.IronSourceError;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.channels.ChannelIterator$DefaultImpls", m151441f = "Channel.kt", m151442l = {IronSourceError.ERROR_BN_INIT_FAILED_AFTER_LOAD}, m151443m = "next")
final class ChannelIterator$next0$1<E> extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f180928l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f180929m;

    /* JADX INFO: renamed from: n */
    int f180930n;

    ChannelIterator$next0$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f180929m = obj;
        this.f180930n |= Integer.MIN_VALUE;
        return ChannelIterator.DefaultImpls.m158889a(null, this);
    }
}
