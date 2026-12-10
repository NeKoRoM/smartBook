package androidx.compose.material3.pulltorefresh;

import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.input.nestedscroll.AbstractC1604a;
import androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.p005ui.input.nestedscroll.NestedScrollNodeKt;
import androidx.compose.p005ui.input.nestedscroll.NestedScrollSource;
import androidx.compose.p005ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.p005ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.p005ui.node.DelegatableNode;
import androidx.compose.p005ui.node.DelegatingNode;
import androidx.compose.p005ui.platform.CompositionLocalsKt;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.Velocity;
import androidx.compose.p005ui.unit.VelocityKt;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: loaded from: classes13.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B5\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0082@¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b\u001c\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\"\u0010!\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u001fH\u0016ø\u0001\u0000¢\u0006\u0004\b!\u0010\"J*\u0010$\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u001fH\u0016ø\u0001\u0000¢\u0006\u0004\b$\u0010%J\u001b\u0010'\u001a\u00020&2\u0006\u0010\u0011\u001a\u00020&H\u0096@ø\u0001\u0000¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\u0007¢\u0006\u0004\b)\u0010\u001eR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u0010\t\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u0010+\u001a\u0004\b7\u0010-\"\u0004\b8\u0010/R\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R(\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010\u0019\"\u0004\bB\u0010CR\u0016\u0010G\u001a\u00020D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR+\u0010M\u001a\u00020\u00142\u0006\u0010H\u001a\u00020\u00148B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010\u0019\"\u0004\bL\u0010CR+\u0010Q\u001a\u00020\u00142\u0006\u0010H\u001a\u00020\u00148B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bN\u0010J\u001a\u0004\bO\u0010\u0019\"\u0004\bP\u0010CR\u0014\u0010S\u001a\u00020\u00148BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bR\u0010\u0019R\u0014\u0010W\u001a\u00020T8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bU\u0010VR\u0014\u0010Y\u001a\u00020\u00148BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bX\u0010\u0019\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006Z"}, m150671d2 = {"Landroidx/compose/material3/pulltorefresh/PullToRefreshModifierNode;", "Landroidx/compose/ui/node/DelegatingNode;", "Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "", "isRefreshing", "Lkotlin/Function0;", "", "onRefresh", "enabled", "Landroidx/compose/material3/pulltorefresh/PullToRefreshState;", "state", "Landroidx/compose/ui/unit/Dp;", "threshold", "<init>", "(ZLkotlin/jvm/functions/Function0;ZLandroidx/compose/material3/pulltorefresh/PullToRefreshState;FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/geometry/Offset;", "available", "F2", "(J)J", "", "velocity", "N2", "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "E2", "()F", "D2", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "C2", "b2", "()V", "Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;", "source", "B1", "(JI)J", "consumed", "f0", "(JJI)J", "Landroidx/compose/ui/unit/Velocity;", "D0", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "V2", "r", "Z", "M2", "()Z", "R2", "(Z)V", "s", "Lkotlin/jvm/functions/Function0;", "getOnRefresh", "()Lkotlin/jvm/functions/Function0;", "Q2", "(Lkotlin/jvm/functions/Function0;)V", "t", "getEnabled", "P2", "u", "Landroidx/compose/material3/pulltorefresh/PullToRefreshState;", "J2", "()Landroidx/compose/material3/pulltorefresh/PullToRefreshState;", "S2", "(Landroidx/compose/material3/pulltorefresh/PullToRefreshState;)V", "v", "F", "getThreshold-D9Ej5fM", "T2", "(F)V", "Landroidx/compose/ui/node/DelegatableNode;", "w", "Landroidx/compose/ui/node/DelegatableNode;", "nestedScrollNode", "<set-?>", "x", "Landroidx/compose/runtime/MutableFloatState;", "L2", "U2", "verticalOffset", "y", "H2", "O2", "distancePulled", "G2", "adjustedDistancePulled", "", "K2", "()I", "thresholdPx", "I2", NotificationCompat.CATEGORY_PROGRESS, "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class PullToRefreshModifierNode extends DelegatingNode implements CompositionLocalConsumerModifierNode, NestedScrollConnection {

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private boolean isRefreshing;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private Function0 onRefresh;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private boolean enabled;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private PullToRefreshState state;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private float threshold;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private DelegatableNode nestedScrollNode;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private final MutableFloatState verticalOffset;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final MutableFloatState distancePulled;

    private PullToRefreshModifierNode(boolean z2, Function0 function0, boolean z3, PullToRefreshState pullToRefreshState, float f3) {
        this.isRefreshing = z2;
        this.onRefresh = function0;
        this.enabled = z3;
        this.state = pullToRefreshState;
        this.threshold = f3;
        this.nestedScrollNode = NestedScrollNodeKt.m19244a(this, null);
        this.verticalOffset = PrimitiveSnapshotStateKt.m15370a(0.0f);
        this.distancePulled = PrimitiveSnapshotStateKt.m15370a(0.0f);
    }

    public /* synthetic */ PullToRefreshModifierNode(boolean z2, Function0 function0, boolean z3, PullToRefreshState pullToRefreshState, float f3, DefaultConstructorMarker defaultConstructorMarker) {
        this(z2, function0, z3, pullToRefreshState, f3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: C2 */
    public final Object m13989C2(Continuation continuation) {
        PullToRefreshModifierNode$animateToHidden$1 pullToRefreshModifierNode$animateToHidden$1;
        PullToRefreshModifierNode pullToRefreshModifierNode;
        if (continuation instanceof PullToRefreshModifierNode$animateToHidden$1) {
            pullToRefreshModifierNode$animateToHidden$1 = (PullToRefreshModifierNode$animateToHidden$1) continuation;
            int i3 = pullToRefreshModifierNode$animateToHidden$1.f22636o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                pullToRefreshModifierNode$animateToHidden$1.f22636o = i3 - Integer.MIN_VALUE;
            } else {
                pullToRefreshModifierNode$animateToHidden$1 = new PullToRefreshModifierNode$animateToHidden$1(this, continuation);
            }
        } else {
            pullToRefreshModifierNode$animateToHidden$1 = new PullToRefreshModifierNode$animateToHidden$1(this, continuation);
        }
        Object obj = pullToRefreshModifierNode$animateToHidden$1.f22634m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = pullToRefreshModifierNode$animateToHidden$1.f22636o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            PullToRefreshState pullToRefreshState = this.state;
            pullToRefreshModifierNode$animateToHidden$1.f22633l = this;
            pullToRefreshModifierNode$animateToHidden$1.f22636o = 1;
            if (pullToRefreshState.mo14013b(pullToRefreshModifierNode$animateToHidden$1) == objF) {
                return objF;
            }
            pullToRefreshModifierNode = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            pullToRefreshModifierNode = (PullToRefreshModifierNode) pullToRefreshModifierNode$animateToHidden$1.f22633l;
            ResultKt.m150695b(obj);
        }
        pullToRefreshModifierNode.m13999O2(0.0f);
        pullToRefreshModifierNode.m14000U2(0.0f);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: D2 */
    public final Object m13990D2(Continuation continuation) {
        PullToRefreshModifierNode$animateToThreshold$1 pullToRefreshModifierNode$animateToThreshold$1;
        PullToRefreshModifierNode pullToRefreshModifierNode;
        if (continuation instanceof PullToRefreshModifierNode$animateToThreshold$1) {
            pullToRefreshModifierNode$animateToThreshold$1 = (PullToRefreshModifierNode$animateToThreshold$1) continuation;
            int i3 = pullToRefreshModifierNode$animateToThreshold$1.f22640o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                pullToRefreshModifierNode$animateToThreshold$1.f22640o = i3 - Integer.MIN_VALUE;
            } else {
                pullToRefreshModifierNode$animateToThreshold$1 = new PullToRefreshModifierNode$animateToThreshold$1(this, continuation);
            }
        } else {
            pullToRefreshModifierNode$animateToThreshold$1 = new PullToRefreshModifierNode$animateToThreshold$1(this, continuation);
        }
        Object obj = pullToRefreshModifierNode$animateToThreshold$1.f22638m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = pullToRefreshModifierNode$animateToThreshold$1.f22640o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            PullToRefreshState pullToRefreshState = this.state;
            pullToRefreshModifierNode$animateToThreshold$1.f22637l = this;
            pullToRefreshModifierNode$animateToThreshold$1.f22640o = 1;
            if (pullToRefreshState.mo14016e(pullToRefreshModifierNode$animateToThreshold$1) == objF) {
                return objF;
            }
            pullToRefreshModifierNode = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            pullToRefreshModifierNode = (PullToRefreshModifierNode) pullToRefreshModifierNode$animateToThreshold$1.f22637l;
            ResultKt.m150695b(obj);
        }
        pullToRefreshModifierNode.m13999O2(pullToRefreshModifierNode.m13996K2());
        pullToRefreshModifierNode.m14000U2(pullToRefreshModifierNode.m13996K2());
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: E2 */
    private final float m13991E2() {
        if (m13993G2() <= m13996K2()) {
            return m13993G2();
        }
        float fL = RangesKt.m151911l(Math.abs(m13995I2()) - 1.0f, 0.0f, 2.0f);
        return m13996K2() + (m13996K2() * (fL - (((float) Math.pow(fL, 2)) / 4)));
    }

    /* JADX INFO: renamed from: F2 */
    private final long m13992F2(long available) {
        float fM13994H2;
        if (this.isRefreshing) {
            fM13994H2 = 0.0f;
        } else {
            float fC = RangesKt.m151902c(m13994H2() + Offset.m17463n(available), 0.0f);
            fM13994H2 = fC - m13994H2();
            m13999O2(fC);
            m14000U2(m13991E2());
        }
        return OffsetKt.m17475a(0.0f, fM13994H2);
    }

    /* JADX INFO: renamed from: G2 */
    private final float m13993G2() {
        return m13994H2() * 0.5f;
    }

    /* JADX INFO: renamed from: H2 */
    private final float m13994H2() {
        return this.distancePulled.mo15227c();
    }

    /* JADX INFO: renamed from: I2 */
    private final float m13995I2() {
        return m13993G2() / m13996K2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K2 */
    public final int m13996K2() {
        return ((Density) CompositionLocalConsumerModifierNodeKt.m19983a(this, CompositionLocalsKt.m21159e())).mo4391b1(this.threshold);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L2 */
    public final float m13997L2() {
        return this.verticalOffset.mo15227c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: N2 */
    public final Object m13998N2(float f3, Continuation continuation) {
        PullToRefreshModifierNode$onRelease$1 pullToRefreshModifierNode$onRelease$1;
        PullToRefreshModifierNode pullToRefreshModifierNode;
        if (continuation instanceof PullToRefreshModifierNode$onRelease$1) {
            pullToRefreshModifierNode$onRelease$1 = (PullToRefreshModifierNode$onRelease$1) continuation;
            int i3 = pullToRefreshModifierNode$onRelease$1.f22653p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                pullToRefreshModifierNode$onRelease$1.f22653p = i3 - Integer.MIN_VALUE;
            } else {
                pullToRefreshModifierNode$onRelease$1 = new PullToRefreshModifierNode$onRelease$1(this, continuation);
            }
        } else {
            pullToRefreshModifierNode$onRelease$1 = new PullToRefreshModifierNode$onRelease$1(this, continuation);
        }
        Object obj = pullToRefreshModifierNode$onRelease$1.f22651n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = pullToRefreshModifierNode$onRelease$1.f22653p;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            if (this.isRefreshing) {
                return Boxing.m151436d(0.0f);
            }
            if (m13993G2() > m13996K2()) {
                pullToRefreshModifierNode$onRelease$1.f22649l = this;
                pullToRefreshModifierNode$onRelease$1.f22650m = f3;
                pullToRefreshModifierNode$onRelease$1.f22653p = 1;
                if (m13990D2(pullToRefreshModifierNode$onRelease$1) == objF) {
                    return objF;
                }
                pullToRefreshModifierNode = this;
                pullToRefreshModifierNode.onRefresh.invoke();
            } else {
                pullToRefreshModifierNode$onRelease$1.f22649l = this;
                pullToRefreshModifierNode$onRelease$1.f22650m = f3;
                pullToRefreshModifierNode$onRelease$1.f22653p = 2;
                if (m13989C2(pullToRefreshModifierNode$onRelease$1) == objF) {
                    return objF;
                }
                pullToRefreshModifierNode = this;
            }
        } else if (i4 == 1) {
            f3 = pullToRefreshModifierNode$onRelease$1.f22650m;
            pullToRefreshModifierNode = (PullToRefreshModifierNode) pullToRefreshModifierNode$onRelease$1.f22649l;
            ResultKt.m150695b(obj);
            pullToRefreshModifierNode.onRefresh.invoke();
        } else {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f3 = pullToRefreshModifierNode$onRelease$1.f22650m;
            pullToRefreshModifierNode = (PullToRefreshModifierNode) pullToRefreshModifierNode$onRelease$1.f22649l;
            ResultKt.m150695b(obj);
        }
        if (pullToRefreshModifierNode.m13994H2() == 0.0f || f3 < 0.0f) {
            f3 = 0.0f;
        }
        pullToRefreshModifierNode.m13999O2(0.0f);
        return Boxing.m151436d(f3);
    }

    /* JADX INFO: renamed from: O2 */
    private final void m13999O2(float f3) {
        this.distancePulled.mo15325o(f3);
    }

    /* JADX INFO: renamed from: U2 */
    private final void m14000U2(float f3) {
        this.verticalOffset.mo15325o(f3);
    }

    @Override // androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: B1 */
    public long mo4740B1(long available, int source) {
        if (!this.state.mo14014c() && this.enabled) {
            return (!NestedScrollSource.m19249e(source, NestedScrollSource.INSTANCE.m19254b()) || Offset.m17463n(available) >= 0.0f) ? Offset.INSTANCE.m17474c() : m13992F2(available);
        }
        return Offset.INSTANCE.m17474c();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: D0 */
    public Object mo4741D0(long j3, Continuation continuation) {
        PullToRefreshModifierNode$onPreFling$1 pullToRefreshModifierNode$onPreFling$1;
        float f3;
        if (continuation instanceof PullToRefreshModifierNode$onPreFling$1) {
            pullToRefreshModifierNode$onPreFling$1 = (PullToRefreshModifierNode$onPreFling$1) continuation;
            int i3 = pullToRefreshModifierNode$onPreFling$1.f22648o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                pullToRefreshModifierNode$onPreFling$1.f22648o = i3 - Integer.MIN_VALUE;
            } else {
                pullToRefreshModifierNode$onPreFling$1 = new PullToRefreshModifierNode$onPreFling$1(this, continuation);
            }
        } else {
            pullToRefreshModifierNode$onPreFling$1 = new PullToRefreshModifierNode$onPreFling$1(this, continuation);
        }
        Object objM13998N2 = pullToRefreshModifierNode$onPreFling$1.f22646m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = pullToRefreshModifierNode$onPreFling$1.f22648o;
        if (i4 == 0) {
            ResultKt.m150695b(objM13998N2);
            float fM23692i = Velocity.m23692i(j3);
            pullToRefreshModifierNode$onPreFling$1.f22645l = 0.0f;
            pullToRefreshModifierNode$onPreFling$1.f22648o = 1;
            objM13998N2 = m13998N2(fM23692i, pullToRefreshModifierNode$onPreFling$1);
            if (objM13998N2 == objF) {
                return objF;
            }
            f3 = 0.0f;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f3 = pullToRefreshModifierNode$onPreFling$1.f22645l;
            ResultKt.m150695b(objM13998N2);
        }
        return Velocity.m23685b(VelocityKt.m23700a(f3, ((Number) objM13998N2).floatValue()));
    }

    /* JADX INFO: renamed from: J2, reason: from getter */
    public final PullToRefreshState getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: M2, reason: from getter */
    public final boolean getIsRefreshing() {
        return this.isRefreshing;
    }

    /* JADX INFO: renamed from: P2 */
    public final void m14006P2(boolean z2) {
        this.enabled = z2;
    }

    @Override // androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: Q */
    public /* synthetic */ Object mo4742Q(long j3, long j4, Continuation continuation) {
        return AbstractC1604a.m19255a(this, j3, j4, continuation);
    }

    /* JADX INFO: renamed from: Q2 */
    public final void m14007Q2(Function0 function0) {
        this.onRefresh = function0;
    }

    /* JADX INFO: renamed from: R2 */
    public final void m14008R2(boolean z2) {
        this.isRefreshing = z2;
    }

    /* JADX INFO: renamed from: S2 */
    public final void m14009S2(PullToRefreshState pullToRefreshState) {
        this.state = pullToRefreshState;
    }

    /* JADX INFO: renamed from: T2 */
    public final void m14010T2(float f3) {
        this.threshold = f3;
    }

    /* JADX INFO: renamed from: V2 */
    public final void m14011V2() {
        BuildersKt__Builders_commonKt.m158294d(m16944R1(), null, null, new PullToRefreshModifierNode$update$1(this, null), 3, null);
    }

    @Override // androidx.compose.ui.Modifier.Node
    /* JADX INFO: renamed from: b2 */
    public void mo2914b2() {
        m20001r2(this.nestedScrollNode);
        BuildersKt__Builders_commonKt.m158294d(m16944R1(), null, null, new PullToRefreshModifierNode$onAttach$1(this, null), 3, null);
    }

    @Override // androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: f0 */
    public long mo4744f0(long consumed, long available, int source) {
        if (!this.state.mo14014c() && this.enabled && NestedScrollSource.m19249e(source, NestedScrollSource.INSTANCE.m19254b())) {
            long jM13992F2 = m13992F2(available);
            BuildersKt__Builders_commonKt.m158294d(m16944R1(), null, null, new PullToRefreshModifierNode$onPostScroll$1(this, null), 3, null);
            return jM13992F2;
        }
        return Offset.INSTANCE.m17474c();
    }
}
