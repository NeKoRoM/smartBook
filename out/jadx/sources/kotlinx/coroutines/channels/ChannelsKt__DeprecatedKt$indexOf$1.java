package kotlinx.coroutines.channels;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", m151441f = "Deprecated.kt", m151442l = {IronSourceConstants.INIT_COMPLETE}, m151443m = "indexOf")
final class ChannelsKt__DeprecatedKt$indexOf$1<E> extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f181042l;

    /* JADX INFO: renamed from: m */
    Object f181043m;

    /* JADX INFO: renamed from: n */
    Object f181044n;

    /* JADX INFO: renamed from: o */
    Object f181045o;

    /* JADX INFO: renamed from: p */
    /* synthetic */ Object f181046p;

    /* JADX INFO: renamed from: q */
    int f181047q;

    ChannelsKt__DeprecatedKt$indexOf$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f181046p = obj;
        this.f181047q |= Integer.MIN_VALUE;
        return ChannelsKt__DeprecatedKt.m158958j(null, null, this);
    }
}
