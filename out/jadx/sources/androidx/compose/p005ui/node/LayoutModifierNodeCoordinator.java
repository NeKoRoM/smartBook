package androidx.compose.p005ui.node;

import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.graphics.AndroidPaint_androidKt;
import androidx.compose.p005ui.graphics.Canvas;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.Paint;
import androidx.compose.p005ui.graphics.PaintingStyle;
import androidx.compose.p005ui.graphics.layer.GraphicsLayer;
import androidx.compose.p005ui.layout.AlignmentLine;
import androidx.compose.p005ui.layout.ApproachLayoutModifierNode;
import androidx.compose.p005ui.layout.ApproachMeasureScopeImpl;
import androidx.compose.p005ui.layout.MeasureResult;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.unit.Constraints;
import androidx.compose.p005ui.unit.IntSize;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C14170v8;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u0000 R2\u00020\u0001:\u0002STB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u001a\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\u0014J*\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0014ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 J=\u0010%\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0019\u0010$\u001a\u0015\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\b\u0018\u00010!¢\u0006\u0002\b#H\u0014ø\u0001\u0000¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020\u00112\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b)\u0010*J!\u0010.\u001a\u00020\b2\u0006\u0010,\u001a\u00020+2\b\u0010-\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b.\u0010/R*\u00107\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u00048\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R*\u0010=\u001a\u0004\u0018\u00010\f8\u0000@\u0000X\u0080\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0017\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R.\u0010F\u001a\u0004\u0018\u00010>2\b\u0010?\u001a\u0004\u0018\u00010>8\u0016@TX\u0096\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u0018\u0010J\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010N\u001a\u00020K8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bL\u0010MR\u0011\u0010Q\u001a\u00020\u00018F¢\u0006\u0006\u001a\u0004\bO\u0010P\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006U"}, m150671d2 = {"Landroidx/compose/ui/node/LayoutModifierNodeCoordinator;", "Landroidx/compose/ui/node/NodeCoordinator;", "Landroidx/compose/ui/node/LayoutNode;", "layoutNode", "Landroidx/compose/ui/node/LayoutModifierNode;", "measureNode", "<init>", "(Landroidx/compose/ui/node/LayoutNode;Landroidx/compose/ui/node/LayoutModifierNode;)V", "", "q3", "()V", "d2", "Landroidx/compose/ui/unit/Constraints;", "constraints", "Landroidx/compose/ui/layout/Placeable;", "f0", "(J)Landroidx/compose/ui/layout/Placeable;", "", "height", "a0", "(I)I", "c0", "width", "W", "I", "Landroidx/compose/ui/unit/IntOffset;", C14170v8.h.f104147L, "", "zIndex", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "layer", "I0", "(JFLandroidx/compose/ui/graphics/layer/GraphicsLayer;)V", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/GraphicsLayerScope;", "Lkotlin/ExtensionFunctionType;", "layerBlock", "K0", "(JFLkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/layout/AlignmentLine;", "alignmentLine", "R0", "(Landroidx/compose/ui/layout/AlignmentLine;)I", "Landroidx/compose/ui/graphics/Canvas;", "canvas", "graphicsLayer", "N2", "(Landroidx/compose/ui/graphics/Canvas;Landroidx/compose/ui/graphics/layer/GraphicsLayer;)V", "value", "V", "Landroidx/compose/ui/node/LayoutModifierNode;", "n3", "()Landroidx/compose/ui/node/LayoutModifierNode;", "r3", "(Landroidx/compose/ui/node/LayoutModifierNode;)V", "layoutModifierNode", "Landroidx/compose/ui/unit/Constraints;", "o3", "()Landroidx/compose/ui/unit/Constraints;", "s3", "(Landroidx/compose/ui/unit/Constraints;)V", "lookaheadConstraints", "Landroidx/compose/ui/node/LookaheadDelegate;", "<set-?>", "X", "Landroidx/compose/ui/node/LookaheadDelegate;", "n2", "()Landroidx/compose/ui/node/LookaheadDelegate;", "t3", "(Landroidx/compose/ui/node/LookaheadDelegate;)V", "lookaheadDelegate", "Landroidx/compose/ui/layout/ApproachMeasureScopeImpl;", "Y", "Landroidx/compose/ui/layout/ApproachMeasureScopeImpl;", "approachMeasureScope", "Landroidx/compose/ui/Modifier$Node;", "r2", "()Landroidx/compose/ui/Modifier$Node;", "tail", "p3", "()Landroidx/compose/ui/node/NodeCoordinator;", "wrappedNonNull", "Z", "Companion", "LookaheadDelegateForLayoutModifierNode", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class LayoutModifierNodeCoordinator extends NodeCoordinator {

    /* JADX INFO: renamed from: a0 */
    private static final Paint f28320a0;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    private LayoutModifierNode layoutModifierNode;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private Constraints lookaheadConstraints;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private LookaheadDelegate lookaheadDelegate;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private ApproachMeasureScopeImpl approachMeasureScope;

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0010\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0015"}, m150671d2 = {"Landroidx/compose/ui/node/LayoutModifierNodeCoordinator$LookaheadDelegateForLayoutModifierNode;", "Landroidx/compose/ui/node/LookaheadDelegate;", "<init>", "(Landroidx/compose/ui/node/LayoutModifierNodeCoordinator;)V", "Landroidx/compose/ui/unit/Constraints;", "constraints", "Landroidx/compose/ui/layout/Placeable;", "f0", "(J)Landroidx/compose/ui/layout/Placeable;", "Landroidx/compose/ui/layout/AlignmentLine;", "alignmentLine", "", "R0", "(Landroidx/compose/ui/layout/AlignmentLine;)I", "height", "a0", "(I)I", "c0", "width", "W", "I", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @SourceDebugExtension
    private final class LookaheadDelegateForLayoutModifierNode extends LookaheadDelegate {
        public LookaheadDelegateForLayoutModifierNode() {
            super(LayoutModifierNodeCoordinator.this);
        }

        @Override // androidx.compose.p005ui.node.LookaheadDelegate, androidx.compose.p005ui.layout.IntrinsicMeasurable
        /* JADX INFO: renamed from: I */
        public int mo19633I(int width) {
            LayoutModifierNode layoutModifierNode = LayoutModifierNodeCoordinator.this.getLayoutModifierNode();
            LookaheadDelegate lookaheadDelegate = LayoutModifierNodeCoordinator.this.m20106p3().getLookaheadDelegate();
            Intrinsics.m151741g(lookaheadDelegate);
            return layoutModifierNode.mo2955D(this, lookaheadDelegate, width);
        }

        @Override // androidx.compose.p005ui.node.LookaheadCapablePlaceable
        /* JADX INFO: renamed from: R0 */
        public int mo20065R0(AlignmentLine alignmentLine) {
            int iM20111b = LayoutModifierNodeCoordinatorKt.m20111b(this, alignmentLine);
            getCachedAlignmentLinesMap().put(alignmentLine, Integer.valueOf(iM20111b));
            return iM20111b;
        }

        @Override // androidx.compose.p005ui.node.LookaheadDelegate, androidx.compose.p005ui.layout.IntrinsicMeasurable
        /* JADX INFO: renamed from: W */
        public int mo19634W(int width) {
            LayoutModifierNode layoutModifierNode = LayoutModifierNodeCoordinator.this.getLayoutModifierNode();
            LookaheadDelegate lookaheadDelegate = LayoutModifierNodeCoordinator.this.m20106p3().getLookaheadDelegate();
            Intrinsics.m151741g(lookaheadDelegate);
            return layoutModifierNode.mo2956I(this, lookaheadDelegate, width);
        }

        @Override // androidx.compose.p005ui.node.LookaheadDelegate, androidx.compose.p005ui.layout.IntrinsicMeasurable
        /* JADX INFO: renamed from: a0 */
        public int mo19635a0(int height) {
            LayoutModifierNode layoutModifierNode = LayoutModifierNodeCoordinator.this.getLayoutModifierNode();
            LookaheadDelegate lookaheadDelegate = LayoutModifierNodeCoordinator.this.m20106p3().getLookaheadDelegate();
            Intrinsics.m151741g(lookaheadDelegate);
            return layoutModifierNode.mo2957v(this, lookaheadDelegate, height);
        }

        @Override // androidx.compose.p005ui.node.LookaheadDelegate, androidx.compose.p005ui.layout.IntrinsicMeasurable
        /* JADX INFO: renamed from: c0 */
        public int mo19636c0(int height) {
            LayoutModifierNode layoutModifierNode = LayoutModifierNodeCoordinator.this.getLayoutModifierNode();
            LookaheadDelegate lookaheadDelegate = LayoutModifierNodeCoordinator.this.m20106p3().getLookaheadDelegate();
            Intrinsics.m151741g(lookaheadDelegate);
            return layoutModifierNode.mo2958y(this, lookaheadDelegate, height);
        }

        @Override // androidx.compose.p005ui.layout.Measurable
        /* JADX INFO: renamed from: f0 */
        public Placeable mo19637f0(long constraints) {
            LayoutModifierNodeCoordinator layoutModifierNodeCoordinator = LayoutModifierNodeCoordinator.this;
            m19786M0(constraints);
            layoutModifierNodeCoordinator.m20108s3(Constraints.m23507a(constraints));
            LayoutModifierNode layoutModifierNode = layoutModifierNodeCoordinator.getLayoutModifierNode();
            LookaheadDelegate lookaheadDelegate = layoutModifierNodeCoordinator.m20106p3().getLookaheadDelegate();
            Intrinsics.m151741g(lookaheadDelegate);
            m20424W1(layoutModifierNode.mo2915m(this, lookaheadDelegate, constraints));
            return this;
        }
    }

    static {
        Paint paintM17633a = AndroidPaint_androidKt.m17633a();
        paintM17633a.mo17628v(Color.INSTANCE.m17838b());
        paintM17633a.mo17611C(1.0f);
        paintM17633a.mo17610B(PaintingStyle.INSTANCE.m18037b());
        f28320a0 = paintM17633a;
    }

    public LayoutModifierNodeCoordinator(LayoutNode layoutNode, LayoutModifierNode layoutModifierNode) {
        super(layoutNode);
        this.layoutModifierNode = layoutModifierNode;
        ApproachMeasureScopeImpl approachMeasureScopeImpl = null;
        this.lookaheadDelegate = layoutNode.getLookaheadRoot() != null ? new LookaheadDelegateForLayoutModifierNode() : null;
        if ((layoutModifierNode.getNode().getKindSet() & NodeKind.m20631a(512)) != 0) {
            Intrinsics.m151742h(layoutModifierNode, "null cannot be cast to non-null type androidx.compose.ui.layout.ApproachLayoutModifierNode");
            approachMeasureScopeImpl = new ApproachMeasureScopeImpl(this, (ApproachLayoutModifierNode) layoutModifierNode);
        }
        this.approachMeasureScope = approachMeasureScopeImpl;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006b  */
    /* JADX INFO: renamed from: q3 */
    private final void m20103q3() {
        boolean z2;
        if (getIsShallowPlacing()) {
            return;
        }
        m20587L2();
        ApproachMeasureScopeImpl approachMeasureScopeImpl = this.approachMeasureScope;
        if (approachMeasureScopeImpl != null) {
            ApproachLayoutModifierNode approachLayoutModifierNodeM19591q = approachMeasureScopeImpl.getApproachNode();
            Placeable.PlacementScope placementScope = getPlacementScope();
            LookaheadDelegate lookaheadDelegate = getLookaheadDelegate();
            Intrinsics.m151741g(lookaheadDelegate);
            if (approachLayoutModifierNodeM19591q.mo3004N1(placementScope, lookaheadDelegate.getLookaheadLayoutCoordinates()) || approachMeasureScopeImpl.getApproachMeasureRequired()) {
                z2 = false;
            } else {
                long jMo19651a = mo19651a();
                LookaheadDelegate lookaheadDelegate2 = getLookaheadDelegate();
                if (IntSize.m23634d(jMo19651a, lookaheadDelegate2 != null ? IntSize.m23632b(lookaheadDelegate2.m20431Q1()) : null)) {
                    long jMo19651a2 = m20106p3().mo19651a();
                    LookaheadDelegate lookaheadDelegate3 = m20106p3().getLookaheadDelegate();
                    if (IntSize.m23634d(jMo19651a2, lookaheadDelegate3 != null ? IntSize.m23632b(lookaheadDelegate3.m20431Q1()) : null)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                } else {
                    z2 = false;
                }
            }
            m20106p3().m20593U2(z2);
        }
        mo20409g1().mo5798p();
        m20106p3().m20593U2(false);
    }

    @Override // androidx.compose.p005ui.layout.IntrinsicMeasurable
    /* JADX INFO: renamed from: I */
    public int mo19633I(int width) {
        ApproachMeasureScopeImpl approachMeasureScopeImpl = this.approachMeasureScope;
        return approachMeasureScopeImpl != null ? approachMeasureScopeImpl.getApproachNode().mo3010q0(approachMeasureScopeImpl, m20106p3(), width) : this.layoutModifierNode.mo2955D(this, m20106p3(), width);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.p005ui.node.NodeCoordinator, androidx.compose.p005ui.layout.Placeable
    /* JADX INFO: renamed from: I0 */
    public void mo19784I0(long position, float zIndex, GraphicsLayer layer) {
        super.mo19784I0(position, zIndex, layer);
        m20103q3();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.p005ui.node.NodeCoordinator, androidx.compose.p005ui.layout.Placeable
    /* JADX INFO: renamed from: K0 */
    public void mo19639K0(long position, float zIndex, Function1 layerBlock) {
        super.mo19639K0(position, zIndex, layerBlock);
        m20103q3();
    }

    @Override // androidx.compose.p005ui.node.NodeCoordinator
    /* JADX INFO: renamed from: N2 */
    public void mo20064N2(Canvas canvas, GraphicsLayer graphicsLayer) {
        m20106p3().m20601a2(canvas, graphicsLayer);
        if (LayoutNodeKt.m20266b(getLayoutNode()).getShowLayoutBounds()) {
            m20602b2(canvas, f28320a0);
        }
    }

    @Override // androidx.compose.p005ui.node.LookaheadCapablePlaceable
    /* JADX INFO: renamed from: R0 */
    public int mo20065R0(AlignmentLine alignmentLine) {
        LookaheadDelegate lookaheadDelegate = getLookaheadDelegate();
        return lookaheadDelegate != null ? lookaheadDelegate.m20426L1(alignmentLine) : LayoutModifierNodeCoordinatorKt.m20111b(this, alignmentLine);
    }

    @Override // androidx.compose.p005ui.layout.IntrinsicMeasurable
    /* JADX INFO: renamed from: W */
    public int mo19634W(int width) {
        ApproachMeasureScopeImpl approachMeasureScopeImpl = this.approachMeasureScope;
        return approachMeasureScopeImpl != null ? approachMeasureScopeImpl.getApproachNode().mo3011y0(approachMeasureScopeImpl, m20106p3(), width) : this.layoutModifierNode.mo2956I(this, m20106p3(), width);
    }

    @Override // androidx.compose.p005ui.layout.IntrinsicMeasurable
    /* JADX INFO: renamed from: a0 */
    public int mo19635a0(int height) {
        ApproachMeasureScopeImpl approachMeasureScopeImpl = this.approachMeasureScope;
        return approachMeasureScopeImpl != null ? approachMeasureScopeImpl.getApproachNode().mo3006e1(approachMeasureScopeImpl, m20106p3(), height) : this.layoutModifierNode.mo2957v(this, m20106p3(), height);
    }

    @Override // androidx.compose.p005ui.layout.IntrinsicMeasurable
    /* JADX INFO: renamed from: c0 */
    public int mo19636c0(int height) {
        ApproachMeasureScopeImpl approachMeasureScopeImpl = this.approachMeasureScope;
        return approachMeasureScopeImpl != null ? approachMeasureScopeImpl.getApproachNode().mo3009p0(approachMeasureScopeImpl, m20106p3(), height) : this.layoutModifierNode.mo2958y(this, m20106p3(), height);
    }

    @Override // androidx.compose.p005ui.node.NodeCoordinator
    /* JADX INFO: renamed from: d2 */
    public void mo20066d2() {
        if (getLookaheadDelegate() == null) {
            m20109t3(new LookaheadDelegateForLayoutModifierNode());
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0080  */
    @Override // androidx.compose.p005ui.layout.Measurable
    /* JADX INFO: renamed from: f0 */
    public Placeable mo19637f0(long constraints) {
        final MeasureResult measureResultMo2915m;
        boolean z2;
        if (getForceMeasureWithLookaheadConstraints()) {
            Constraints constraints2 = this.lookaheadConstraints;
            if (constraints2 == null) {
                throw new IllegalArgumentException("Lookahead constraints cannot be null in approach pass.");
            }
            constraints = constraints2.getValue();
        }
        m19786M0(constraints);
        ApproachMeasureScopeImpl approachMeasureScopeImpl = this.approachMeasureScope;
        if (approachMeasureScopeImpl != null) {
            ApproachLayoutModifierNode approachLayoutModifierNodeM19591q = approachMeasureScopeImpl.getApproachNode();
            approachMeasureScopeImpl.m19594x(approachLayoutModifierNodeM19591q.mo3008j1(approachMeasureScopeImpl.m19593v()) || !Constraints.m23511e(constraints, getLookaheadConstraints()));
            if (!approachMeasureScopeImpl.getApproachMeasureRequired()) {
                m20106p3().m20592T2(true);
            }
            measureResultMo2915m = approachLayoutModifierNodeM19591q.mo3007g0(approachMeasureScopeImpl, m20106p3(), constraints);
            m20106p3().m20592T2(false);
            int f27992a = measureResultMo2915m.getWidth();
            LookaheadDelegate lookaheadDelegate = getLookaheadDelegate();
            Intrinsics.m151741g(lookaheadDelegate);
            if (f27992a == lookaheadDelegate.getWidth()) {
                int f27993b = measureResultMo2915m.getHeight();
                LookaheadDelegate lookaheadDelegate2 = getLookaheadDelegate();
                Intrinsics.m151741g(lookaheadDelegate2);
                z2 = f27993b == lookaheadDelegate2.getHeight();
            }
            if (!approachMeasureScopeImpl.getApproachMeasureRequired()) {
                long jMo19651a = m20106p3().mo19651a();
                LookaheadDelegate lookaheadDelegate3 = m20106p3().getLookaheadDelegate();
                if (IntSize.m23634d(jMo19651a, lookaheadDelegate3 != null ? IntSize.m23632b(lookaheadDelegate3.m20431Q1()) : null) && !z2) {
                    measureResultMo2915m = new MeasureResult(this) { // from class: androidx.compose.ui.node.LayoutModifierNodeCoordinator$measure$1$1$1$1

                        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                        private final int width;

                        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
                        private final int height;

                        {
                            LookaheadDelegate lookaheadDelegate4 = this.getLookaheadDelegate();
                            Intrinsics.m151741g(lookaheadDelegate4);
                            this.width = lookaheadDelegate4.getWidth();
                            LookaheadDelegate lookaheadDelegate5 = this.getLookaheadDelegate();
                            Intrinsics.m151741g(lookaheadDelegate5);
                            this.height = lookaheadDelegate5.getHeight();
                        }

                        @Override // androidx.compose.p005ui.layout.MeasureResult
                        public int getHeight() {
                            return this.height;
                        }

                        @Override // androidx.compose.p005ui.layout.MeasureResult
                        public int getWidth() {
                            return this.width;
                        }

                        @Override // androidx.compose.p005ui.layout.MeasureResult
                        /* JADX INFO: renamed from: n */
                        public Map getAlignmentLines() {
                            return this.f28326a.getAlignmentLines();
                        }

                        @Override // androidx.compose.p005ui.layout.MeasureResult
                        /* JADX INFO: renamed from: o */
                        public Function1 getRulers() {
                            return this.f28326a.getRulers();
                        }

                        @Override // androidx.compose.p005ui.layout.MeasureResult
                        /* JADX INFO: renamed from: p */
                        public void mo5798p() {
                            this.f28326a.mo5798p();
                        }
                    };
                }
            }
        } else {
            measureResultMo2915m = getLayoutModifierNode().mo2915m(this, m20106p3(), constraints);
        }
        m20594V2(measureResultMo2915m);
        m20586K2();
        return this;
    }

    @Override // androidx.compose.p005ui.node.NodeCoordinator
    /* JADX INFO: renamed from: n2, reason: from getter */
    public LookaheadDelegate getLookaheadDelegate() {
        return this.lookaheadDelegate;
    }

    /* JADX INFO: renamed from: n3, reason: from getter */
    public final LayoutModifierNode getLayoutModifierNode() {
        return this.layoutModifierNode;
    }

    /* JADX INFO: renamed from: o3, reason: from getter */
    public final Constraints getLookaheadConstraints() {
        return this.lookaheadConstraints;
    }

    /* JADX INFO: renamed from: p3 */
    public final NodeCoordinator m20106p3() {
        NodeCoordinator wrapped = getWrapped();
        Intrinsics.m151741g(wrapped);
        return wrapped;
    }

    @Override // androidx.compose.p005ui.node.NodeCoordinator
    /* JADX INFO: renamed from: r2 */
    public Modifier.Node mo20070r2() {
        return this.layoutModifierNode.getNode();
    }

    /* JADX INFO: renamed from: r3 */
    public final void m20107r3(LayoutModifierNode layoutModifierNode) {
        if (!Intrinsics.m151739e(layoutModifierNode, this.layoutModifierNode)) {
            Modifier.Node node = layoutModifierNode.getNode();
            if ((node.getKindSet() & NodeKind.m20631a(512)) != 0) {
                Intrinsics.m151742h(layoutModifierNode, "null cannot be cast to non-null type androidx.compose.ui.layout.ApproachLayoutModifierNode");
                ApproachLayoutModifierNode approachLayoutModifierNode = (ApproachLayoutModifierNode) layoutModifierNode;
                ApproachMeasureScopeImpl approachMeasureScopeImpl = this.approachMeasureScope;
                if (approachMeasureScopeImpl != null) {
                    approachMeasureScopeImpl.m19595y(approachLayoutModifierNode);
                } else {
                    approachMeasureScopeImpl = new ApproachMeasureScopeImpl(this, approachLayoutModifierNode);
                }
                this.approachMeasureScope = approachMeasureScopeImpl;
            } else {
                this.approachMeasureScope = null;
            }
        }
        this.layoutModifierNode = layoutModifierNode;
    }

    /* JADX INFO: renamed from: s3 */
    public final void m20108s3(Constraints constraints) {
        this.lookaheadConstraints = constraints;
    }

    /* JADX INFO: renamed from: t3 */
    protected void m20109t3(LookaheadDelegate lookaheadDelegate) {
        this.lookaheadDelegate = lookaheadDelegate;
    }
}
