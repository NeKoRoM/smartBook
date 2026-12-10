package androidx.compose.material3.pulltorefresh;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode", m151441f = "PullToRefresh.kt", m151442l = {359, 362}, m151443m = "onRelease")
final class PullToRefreshModifierNode$onRelease$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f22649l;

    /* JADX INFO: renamed from: m */
    float f22650m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f22651n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ PullToRefreshModifierNode f22652o;

    /* JADX INFO: renamed from: p */
    int f22653p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PullToRefreshModifierNode$onRelease$1(PullToRefreshModifierNode pullToRefreshModifierNode, Continuation continuation) {
        super(continuation);
        this.f22652o = pullToRefreshModifierNode;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f22651n = obj;
        this.f22653p |= Integer.MIN_VALUE;
        return this.f22652o.m13998N2(0.0f, this);
    }
}
