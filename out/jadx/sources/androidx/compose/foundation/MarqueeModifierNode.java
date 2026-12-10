package androidx.compose.foundation;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.focus.FocusEventModifierNode;
import androidx.compose.p005ui.focus.FocusState;
import androidx.compose.p005ui.geometry.Size;
import androidx.compose.p005ui.graphics.ClipOp;
import androidx.compose.p005ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.p005ui.graphics.drawscope.DrawContext;
import androidx.compose.p005ui.layout.AbstractC1627e;
import androidx.compose.p005ui.layout.IntrinsicMeasurable;
import androidx.compose.p005ui.layout.IntrinsicMeasureScope;
import androidx.compose.p005ui.layout.Measurable;
import androidx.compose.p005ui.layout.MeasureResult;
import androidx.compose.p005ui.layout.MeasureScope;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.node.AbstractC1640a;
import androidx.compose.p005ui.node.DelegatableNodeKt;
import androidx.compose.p005ui.node.DrawModifierNode;
import androidx.compose.p005ui.node.LayoutModifierNode;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.Constraints;
import androidx.compose.p005ui.unit.ConstraintsKt;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B7\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0013J\u000f\u0010\u0017\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0013J@\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ&\u0010$\u001a\u00020#*\u00020\u001e2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!H\u0016ø\u0001\u0000¢\u0006\u0004\b$\u0010%J#\u0010)\u001a\u00020\u0005*\u00020&2\u0006\u0010 \u001a\u00020'2\u0006\u0010(\u001a\u00020\u0005H\u0016¢\u0006\u0004\b)\u0010*J#\u0010+\u001a\u00020\u0005*\u00020&2\u0006\u0010 \u001a\u00020'2\u0006\u0010(\u001a\u00020\u0005H\u0016¢\u0006\u0004\b+\u0010*J#\u0010-\u001a\u00020\u0005*\u00020&2\u0006\u0010 \u001a\u00020'2\u0006\u0010,\u001a\u00020\u0005H\u0016¢\u0006\u0004\b-\u0010*J#\u0010.\u001a\u00020\u0005*\u00020&2\u0006\u0010 \u001a\u00020'2\u0006\u0010,\u001a\u00020\u0005H\u0016¢\u0006\u0004\b.\u0010*J\u0013\u00100\u001a\u00020\u0011*\u00020/H\u0016¢\u0006\u0004\b0\u00101R\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010-R\u0016\u0010\t\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010-R\u0016\u0010\n\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010-R\u001c\u0010\u000e\u001a\u00020\r8\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b5\u00106R+\u0010=\u001a\u00020\u00052\u0006\u00107\u001a\u00020\u00058B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b0\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R+\u0010A\u001a\u00020\u00052\u0006\u00107\u001a\u00020\u00058B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b>\u00108\u001a\u0004\b?\u0010:\"\u0004\b@\u0010<R+\u0010H\u001a\u00020B2\u0006\u00107\u001a\u00020B8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b)\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\u0018\u0010L\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR+\u0010\f\u001a\u00020\u000b2\u0006\u00107\u001a\u00020\u000b8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bM\u0010C\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR1\u0010\b\u001a\u00020\u00072\u0006\u00107\u001a\u00020\u00078F@FX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b+\u0010C\u001a\u0004\bR\u0010:\"\u0004\bS\u0010<R \u0010Y\u001a\u000e\u0012\u0004\u0012\u00020U\u0012\u0004\u0012\u00020V0T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u001b\u0010]\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010:R\u0014\u0010`\u001a\u00020U8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b^\u0010_\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006a"}, m150671d2 = {"Landroidx/compose/foundation/MarqueeModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/node/DrawModifierNode;", "Landroidx/compose/ui/focus/FocusEventModifierNode;", "", "iterations", "Landroidx/compose/foundation/MarqueeAnimationMode;", "animationMode", "delayMillis", "initialDelayMillis", "Landroidx/compose/foundation/MarqueeSpacing;", "spacing", "Landroidx/compose/ui/unit/Dp;", "velocity", "<init>", "(IIIILandroidx/compose/foundation/MarqueeSpacing;FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "I2", "()V", "J2", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b2", "c2", "P2", "(IIIILandroidx/compose/foundation/MarqueeSpacing;F)V", "Landroidx/compose/ui/focus/FocusState;", "focusState", "B", "(Landroidx/compose/ui/focus/FocusState;)V", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "measurable", "Landroidx/compose/ui/unit/Constraints;", "constraints", "Landroidx/compose/ui/layout/MeasureResult;", "m", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "height", "v", "(Landroidx/compose/ui/layout/IntrinsicMeasureScope;Landroidx/compose/ui/layout/IntrinsicMeasurable;I)I", "y", "width", "I", "D", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "t", "(Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;)V", TtmlNode.TAG_P, CampaignEx.JSON_KEY_AD_Q, "r", "s", "F", "<set-?>", "Landroidx/compose/runtime/MutableIntState;", "E2", "()I", "M2", "(I)V", "contentWidth", "u", "D2", "L2", "containerWidth", "", "Landroidx/compose/runtime/MutableState;", "G2", "()Z", "N2", "(Z)V", "hasFocus", "Lkotlinx/coroutines/Job;", "w", "Lkotlinx/coroutines/Job;", "animationJob", "x", "getSpacing", "()Landroidx/compose/foundation/MarqueeSpacing;", "O2", "(Landroidx/compose/foundation/MarqueeSpacing;)V", "C2", "K2", "Landroidx/compose/animation/core/Animatable;", "", "Landroidx/compose/animation/core/AnimationVector1D;", "z", "Landroidx/compose/animation/core/Animatable;", "offset", "A", "Landroidx/compose/runtime/State;", "H2", "spacingPx", "F2", "()F", "direction", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
final class MarqueeModifierNode extends Modifier.Node implements LayoutModifierNode, DrawModifierNode, FocusEventModifierNode {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final State spacingPx;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private int iterations;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private int delayMillis;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private int initialDelayMillis;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private float velocity;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final MutableIntState contentWidth;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final MutableIntState containerWidth;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private final MutableState hasFocus;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private Job animationJob;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private final MutableState spacing;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final MutableState animationMode;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private final Animatable offset;

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f5925a;

        static {
            int[] iArr = new int[LayoutDirection.values().length];
            try {
                iArr[LayoutDirection.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LayoutDirection.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f5925a = iArr;
        }
    }

    private MarqueeModifierNode(int i3, int i4, int i5, int i6, final MarqueeSpacing marqueeSpacing, float f3) {
        this.iterations = i3;
        this.delayMillis = i5;
        this.initialDelayMillis = i6;
        this.velocity = f3;
        this.contentWidth = SnapshotIntStateKt.m15798a(0);
        this.containerWidth = SnapshotIntStateKt.m15798a(0);
        this.hasFocus = SnapshotStateKt__SnapshotStateKt.m15856e(Boolean.FALSE, null, 2, null);
        this.spacing = SnapshotStateKt__SnapshotStateKt.m15856e(marqueeSpacing, null, 2, null);
        this.animationMode = SnapshotStateKt__SnapshotStateKt.m15856e(MarqueeAnimationMode.m4128b(i4), null, 2, null);
        this.offset = AnimatableKt.m3200b(0.0f, 0.0f, 2, null);
        this.spacingPx = SnapshotStateKt.m15822e(new Function0<Integer>() { // from class: androidx.compose.foundation.MarqueeModifierNode$spacingPx$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Integer invoke() {
                MarqueeSpacing marqueeSpacing2 = marqueeSpacing;
                MarqueeModifierNode marqueeModifierNode = this;
                return Integer.valueOf(marqueeSpacing2.mo4167a(DelegatableNodeKt.m19992i(marqueeModifierNode), marqueeModifierNode.m4141E2(), marqueeModifierNode.m4140D2()));
            }
        });
    }

    public /* synthetic */ MarqueeModifierNode(int i3, int i4, int i5, int i6, MarqueeSpacing marqueeSpacing, float f3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i3, i4, i5, i6, marqueeSpacing, f3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D2 */
    public final int m4140D2() {
        return this.containerWidth.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E2 */
    public final int m4141E2() {
        return this.contentWidth.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F2 */
    public final float m4142F2() {
        float fSignum = Math.signum(this.velocity);
        int i3 = WhenMappings.f5925a[DelegatableNodeKt.m19995l(this).ordinal()];
        int i4 = 1;
        if (i3 != 1) {
            if (i3 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            i4 = -1;
        }
        return fSignum * i4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G2 */
    public final boolean m4143G2() {
        return ((Boolean) this.hasFocus.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H2 */
    public final int m4144H2() {
        return ((Number) this.spacingPx.getValue()).intValue();
    }

    /* JADX INFO: renamed from: I2 */
    private final void m4145I2() {
        Job job = this.animationJob;
        if (job != null) {
            Job.DefaultImpls.m158513a(job, null, 1, null);
        }
        if (getIsAttached()) {
            this.animationJob = BuildersKt__Builders_commonKt.m158294d(m16944R1(), null, null, new MarqueeModifierNode$restartAnimation$1(job, this, null), 3, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J2 */
    public final Object m4146J2(Continuation continuation) {
        Object objM158288g;
        return (this.iterations > 0 && (objM158288g = BuildersKt.m158288g(FixedMotionDurationScale.f5785b, new MarqueeModifierNode$runAnimation$2(this, null), continuation)) == IntrinsicsKt.m151432f()) ? objM158288g : Unit.f175455a;
    }

    /* JADX INFO: renamed from: L2 */
    private final void m4147L2(int i3) {
        this.containerWidth.mo15326a(i3);
    }

    /* JADX INFO: renamed from: M2 */
    private final void m4148M2(int i3) {
        this.contentWidth.mo15326a(i3);
    }

    /* JADX INFO: renamed from: N2 */
    private final void m4149N2(boolean z2) {
        this.hasFocus.setValue(Boolean.valueOf(z2));
    }

    @Override // androidx.compose.p005ui.focus.FocusEventModifierNode
    /* JADX INFO: renamed from: B */
    public void mo3775B(FocusState focusState) {
        m4149N2(focusState.mo17334b());
    }

    /* JADX INFO: renamed from: C2 */
    public final int m4159C2() {
        return ((MarqueeAnimationMode) this.animationMode.getValue()).getValue();
    }

    @Override // androidx.compose.p005ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: D */
    public int mo2955D(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i3) {
        return intrinsicMeasurable.mo19633I(Integer.MAX_VALUE);
    }

    @Override // androidx.compose.p005ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: I */
    public int mo2956I(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i3) {
        return intrinsicMeasurable.mo19634W(Integer.MAX_VALUE);
    }

    /* JADX INFO: renamed from: K2 */
    public final void m4160K2(int i3) {
        this.animationMode.setValue(MarqueeAnimationMode.m4128b(i3));
    }

    /* JADX INFO: renamed from: O2 */
    public final void m4161O2(MarqueeSpacing marqueeSpacing) {
        this.spacing.setValue(marqueeSpacing);
    }

    /* JADX INFO: renamed from: P2 */
    public final void m4162P2(int iterations, int animationMode, int delayMillis, int initialDelayMillis, MarqueeSpacing spacing, float velocity) {
        m4161O2(spacing);
        m4160K2(animationMode);
        if (this.iterations == iterations && this.delayMillis == delayMillis && this.initialDelayMillis == initialDelayMillis && C1840Dp.m23555j(this.velocity, velocity)) {
            return;
        }
        this.iterations = iterations;
        this.delayMillis = delayMillis;
        this.initialDelayMillis = initialDelayMillis;
        this.velocity = velocity;
        m4145I2();
    }

    @Override // androidx.compose.ui.Modifier.Node
    /* JADX INFO: renamed from: b2 */
    public void mo2914b2() {
        m4145I2();
    }

    @Override // androidx.compose.ui.Modifier.Node
    /* JADX INFO: renamed from: c2 */
    public void mo2965c2() {
        Job job = this.animationJob;
        if (job != null) {
            Job.DefaultImpls.m158513a(job, null, 1, null);
        }
        this.animationJob = null;
    }

    @Override // androidx.compose.p005ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: m */
    public MeasureResult mo2915m(MeasureScope measureScope, Measurable measurable, long j3) {
        final Placeable placeableMo19637f0 = measurable.mo19637f0(Constraints.m23510d(j3, 0, Integer.MAX_VALUE, 0, 0, 13, null));
        m4147L2(ConstraintsKt.m23538i(j3, placeableMo19637f0.getWidth()));
        m4148M2(placeableMo19637f0.getWidth());
        return AbstractC1627e.m19872b(measureScope, m4140D2(), placeableMo19637f0.getHeight(), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.MarqueeModifierNode$measure$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m4163b(Placeable.PlacementScope placementScope) {
                Placeable.PlacementScope.m19805w(placementScope, placeableMo19637f0, MathKt.m151831d((-((Number) this.offset.m3192m()).floatValue()) * this.m4142F2()), 0, 0.0f, null, 12, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m4163b((Placeable.PlacementScope) obj);
                return Unit.f175455a;
            }
        }, 4, null);
    }

    @Override // androidx.compose.p005ui.node.DrawModifierNode
    /* JADX INFO: renamed from: t */
    public void mo2969t(ContentDrawScope contentDrawScope) {
        float fFloatValue = ((Number) this.offset.m3192m()).floatValue() * m4142F2();
        boolean z2 = false;
        boolean z3 = m4142F2() != 1.0f ? ((Number) this.offset.m3192m()).floatValue() < ((float) m4140D2()) : ((Number) this.offset.m3192m()).floatValue() < ((float) m4141E2());
        if (m4142F2() != 1.0f ? ((Number) this.offset.m3192m()).floatValue() > m4144H2() : ((Number) this.offset.m3192m()).floatValue() > (m4141E2() + m4144H2()) - m4140D2()) {
            z2 = true;
        }
        float fM4141E2 = m4142F2() == 1.0f ? m4141E2() + m4144H2() : (-m4141E2()) - m4144H2();
        float fM4140D2 = fFloatValue + m4140D2();
        float fM17535g = Size.m17535g(contentDrawScope.mo18415b());
        int iM17814b = ClipOp.INSTANCE.m17814b();
        DrawContext drawContext = contentDrawScope.getDrawContext();
        long jMo18439b = drawContext.mo18439b();
        drawContext.mo18442e().mo17556e();
        try {
            drawContext.getTransform().mo18449a(fFloatValue, 0.0f, fM4140D2, fM17535g, iM17814b);
            if (z3) {
                contentDrawScope.mo18457J0();
            }
            if (z2) {
                contentDrawScope.getDrawContext().getTransform().mo18450b(fM4141E2, 0.0f);
                try {
                    contentDrawScope.mo18457J0();
                    contentDrawScope.getDrawContext().getTransform().mo18450b(-fM4141E2, -0.0f);
                } catch (Throwable th) {
                    contentDrawScope.getDrawContext().getTransform().mo18450b(-fM4141E2, -0.0f);
                    throw th;
                }
            }
            drawContext.mo18442e().mo17567p();
            drawContext.mo18443f(jMo18439b);
        } catch (Throwable th2) {
            drawContext.mo18442e().mo17567p();
            drawContext.mo18443f(jMo18439b);
            throw th2;
        }
    }

    @Override // androidx.compose.p005ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: v */
    public int mo2957v(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i3) {
        return 0;
    }

    @Override // androidx.compose.p005ui.node.DrawModifierNode
    /* JADX INFO: renamed from: w0 */
    public /* synthetic */ void mo2973w0() {
        AbstractC1640a.m20754a(this);
    }

    @Override // androidx.compose.p005ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: y */
    public int mo2958y(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i3) {
        return intrinsicMeasurable.mo19636c0(i3);
    }
}
