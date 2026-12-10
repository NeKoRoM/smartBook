package androidx.compose.material3.pulltorefresh;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode", m151441f = "PullToRefresh.kt", m151442l = {406}, m151443m = "animateToHidden")
final class PullToRefreshModifierNode$animateToHidden$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f22633l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f22634m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ PullToRefreshModifierNode f22635n;

    /* JADX INFO: renamed from: o */
    int f22636o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PullToRefreshModifierNode$animateToHidden$1(PullToRefreshModifierNode pullToRefreshModifierNode, Continuation continuation) {
        super(continuation);
        this.f22635n = pullToRefreshModifierNode;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f22634m = obj;
        this.f22636o |= Integer.MIN_VALUE;
        return this.f22635n.m13989C2(this);
    }
}
