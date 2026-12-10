package androidx.compose.foundation.pager;

import com.json.mediationsdk.logger.IronSourceError;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.pager.PagerState", m151441f = "PagerState.kt", m151442l = {IronSourceError.ERROR_BN_LOAD_EXCEPTION, IronSourceError.ERROR_BN_RELOAD_SKIP_INVISIBLE}, m151443m = "animateScrollToPage")
final class PagerState$animateScrollToPage$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f9344l;

    /* JADX INFO: renamed from: m */
    Object f9345m;

    /* JADX INFO: renamed from: n */
    int f9346n;

    /* JADX INFO: renamed from: o */
    float f9347o;

    /* JADX INFO: renamed from: p */
    /* synthetic */ Object f9348p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ PagerState f9349q;

    /* JADX INFO: renamed from: r */
    int f9350r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PagerState$animateScrollToPage$1(PagerState pagerState, Continuation continuation) {
        super(continuation);
        this.f9349q = pagerState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f9348p = obj;
        this.f9350r |= Integer.MIN_VALUE;
        return this.f9349q.m6768l(0, 0.0f, null, this);
    }
}
