package kotlinx.coroutines.channels;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", m151441f = "Deprecated.kt", m151442l = {IronSourceConstants.INIT_COMPLETE}, m151443m = "lastIndexOf")
final class ChannelsKt__DeprecatedKt$lastIndexOf$1<E> extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f181053l;

    /* JADX INFO: renamed from: m */
    Object f181054m;

    /* JADX INFO: renamed from: n */
    Object f181055n;

    /* JADX INFO: renamed from: o */
    Object f181056o;

    /* JADX INFO: renamed from: p */
    Object f181057p;

    /* JADX INFO: renamed from: q */
    /* synthetic */ Object f181058q;

    /* JADX INFO: renamed from: r */
    int f181059r;

    ChannelsKt__DeprecatedKt$lastIndexOf$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f181058q = obj;
        this.f181059r |= Integer.MIN_VALUE;
        return ChannelsKt__DeprecatedKt.m158960l(null, null, this);
    }
}
