package kotlinx.coroutines.channels;

import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", m151441f = "Deprecated.kt", m151442l = {IronSourceConstants.INIT_COMPLETE}, m151443m = "filterNotNullTo")
final class ChannelsKt__DeprecatedKt$filterNotNullTo$1<E, C extends Collection<? super E>> extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f181019l;

    /* JADX INFO: renamed from: m */
    Object f181020m;

    /* JADX INFO: renamed from: n */
    Object f181021n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f181022o;

    /* JADX INFO: renamed from: p */
    int f181023p;

    ChannelsKt__DeprecatedKt$filterNotNullTo$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f181022o = obj;
        this.f181023p |= Integer.MIN_VALUE;
        return ChannelsKt__DeprecatedKt.m158954f(null, null, this);
    }
}
