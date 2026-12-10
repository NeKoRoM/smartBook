package androidx.compose.material3.pulltorefresh;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode", m151441f = "PullToRefresh.kt", m151442l = {327}, m151443m = "onPreFling-QWom1Mo")
final class PullToRefreshModifierNode$onPreFling$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    float f22645l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f22646m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ PullToRefreshModifierNode f22647n;

    /* JADX INFO: renamed from: o */
    int f22648o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PullToRefreshModifierNode$onPreFling$1(PullToRefreshModifierNode pullToRefreshModifierNode, Continuation continuation) {
        super(continuation);
        this.f22647n = pullToRefreshModifierNode;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f22646m = obj;
        this.f22648o |= Integer.MIN_VALUE;
        return this.f22647n.mo4741D0(0L, this);
    }
}
