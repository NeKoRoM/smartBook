package androidx.compose.material3.pulltorefresh;

import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode", m151441f = "PullToRefresh.kt", m151442l = {CommonGatewayClient.CODE_400}, m151443m = "animateToThreshold")
final class PullToRefreshModifierNode$animateToThreshold$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f22637l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f22638m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ PullToRefreshModifierNode f22639n;

    /* JADX INFO: renamed from: o */
    int f22640o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PullToRefreshModifierNode$animateToThreshold$1(PullToRefreshModifierNode pullToRefreshModifierNode, Continuation continuation) {
        super(continuation);
        this.f22639n = pullToRefreshModifierNode;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f22638m = obj;
        this.f22640o |= Integer.MIN_VALUE;
        return this.f22639n.m13990D2(this);
    }
}
