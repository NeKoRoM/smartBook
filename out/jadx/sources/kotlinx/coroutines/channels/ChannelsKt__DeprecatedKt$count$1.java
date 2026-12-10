package kotlinx.coroutines.channels;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", m151441f = "Deprecated.kt", m151442l = {IronSourceConstants.INIT_COMPLETE}, m151443m = "count")
final class ChannelsKt__DeprecatedKt$count$1<E> extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f180963l;

    /* JADX INFO: renamed from: m */
    Object f180964m;

    /* JADX INFO: renamed from: n */
    Object f180965n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f180966o;

    /* JADX INFO: renamed from: p */
    int f180967p;

    ChannelsKt__DeprecatedKt$count$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f180966o = obj;
        this.f180967p |= Integer.MIN_VALUE;
        return ChannelsKt__DeprecatedKt.m158951c(null, this);
    }
}
