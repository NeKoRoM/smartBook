package androidx.compose.runtime;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.runtime.PausableMonotonicFrameClock", m151441f = "PausableMonotonicFrameClock.kt", m151442l = {IronSourceConstants.RETRY_LIMIT, 63}, m151443m = "withFrameNanos")
final class PausableMonotonicFrameClock$withFrameNanos$1<R> extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f24848l;

    /* JADX INFO: renamed from: m */
    Object f24849m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f24850n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ PausableMonotonicFrameClock f24851o;

    /* JADX INFO: renamed from: p */
    int f24852p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PausableMonotonicFrameClock$withFrameNanos$1(PausableMonotonicFrameClock pausableMonotonicFrameClock, Continuation continuation) {
        super(continuation);
        this.f24851o = pausableMonotonicFrameClock;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f24850n = obj;
        this.f24852p |= Integer.MIN_VALUE;
        return this.f24851o.mo14881q(null, this);
    }
}
