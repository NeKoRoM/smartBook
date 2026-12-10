package androidx.compose.p005ui.node;

import androidx.compose.p005ui.graphics.AndroidPaint_androidKt;
import androidx.compose.p005ui.graphics.Canvas;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.Paint;
import androidx.compose.p005ui.graphics.PaintingStyle;
import androidx.compose.p005ui.graphics.layer.GraphicsLayer;
import androidx.compose.p005ui.layout.AlignmentLine;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C14170v8;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes5.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u0000 H2\u00020\u0001:\u0002IJB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bJ\u001a\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0012J*\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0014ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ=\u0010#\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0019\u0010\"\u001a\u0015\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u0006\u0018\u00010\u001f¢\u0006\u0002\b!H\u0014ø\u0001\u0000¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J!\u0010,\u001a\u00020\u00062\u0006\u0010*\u001a\u00020)2\b\u0010+\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b,\u0010-J:\u00107\u001a\u00020\u00062\u0006\u0010/\u001a\u00020.2\u0006\u00101\u001a\u0002002\u0006\u00103\u001a\u0002022\u0006\u00105\u001a\u0002042\u0006\u00106\u001a\u000204H\u0016ø\u0001\u0000¢\u0006\u0004\b7\u00108R \u0010?\u001a\u0002098\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\b:\u0010;\u0012\u0004\b>\u0010\b\u001a\u0004\b<\u0010=R.\u0010G\u001a\u0004\u0018\u00010@2\b\u0010A\u001a\u0004\u0018\u00010@8\u0016@TX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010F\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006K"}, m150671d2 = {"Landroidx/compose/ui/node/InnerNodeCoordinator;", "Landroidx/compose/ui/node/NodeCoordinator;", "Landroidx/compose/ui/node/LayoutNode;", "layoutNode", "<init>", "(Landroidx/compose/ui/node/LayoutNode;)V", "", "n3", "()V", "d2", "Landroidx/compose/ui/unit/Constraints;", "constraints", "Landroidx/compose/ui/layout/Placeable;", "f0", "(J)Landroidx/compose/ui/layout/Placeable;", "", "height", "a0", "(I)I", "width", "W", "c0", "I", "Landroidx/compose/ui/unit/IntOffset;", C14170v8.h.f104147L, "", "zIndex", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "layer", "I0", "(JFLandroidx/compose/ui/graphics/layer/GraphicsLayer;)V", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/GraphicsLayerScope;", "Lkotlin/ExtensionFunctionType;", "layerBlock", "K0", "(JFLkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/layout/AlignmentLine;", "alignmentLine", "R0", "(Landroidx/compose/ui/layout/AlignmentLine;)I", "Landroidx/compose/ui/graphics/Canvas;", "canvas", "graphicsLayer", "N2", "(Landroidx/compose/ui/graphics/Canvas;Landroidx/compose/ui/graphics/layer/GraphicsLayer;)V", "Landroidx/compose/ui/node/NodeCoordinator$HitTestSource;", "hitTestSource", "Landroidx/compose/ui/geometry/Offset;", "pointerPosition", "Landroidx/compose/ui/node/HitTestResult;", "hitTestResult", "", "isTouchEvent", "isInLayer", "B2", "(Landroidx/compose/ui/node/NodeCoordinator$HitTestSource;JLandroidx/compose/ui/node/HitTestResult;ZZ)V", "Landroidx/compose/ui/node/TailModifierNode;", "V", "Landroidx/compose/ui/node/TailModifierNode;", "m3", "()Landroidx/compose/ui/node/TailModifierNode;", "getTail$annotations", "tail", "Landroidx/compose/ui/node/LookaheadDelegate;", "<set-?>", "Landroidx/compose/ui/node/LookaheadDelegate;", "n2", "()Landroidx/compose/ui/node/LookaheadDelegate;", "o3", "(Landroidx/compose/ui/node/LookaheadDelegate;)V", "lookaheadDelegate", "X", "Companion", "LookaheadDelegateImpl", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class InnerNodeCoordinator extends NodeCoordinator {

    /* JADX INFO: renamed from: Y */
    private static final Paint f28298Y;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    private final TailModifierNode tail;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private LookaheadDelegate lookaheadDelegate;

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0015\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0016\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0017\u0010\u0013\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0018"}, m150671d2 = {"Landroidx/compose/ui/node/InnerNodeCoordinator$LookaheadDelegateImpl;", "Landroidx/compose/ui/node/LookaheadDelegate;", "<init>", "(Landroidx/compose/ui/node/InnerNodeCoordinator;)V", "Landroidx/compose/ui/unit/Constraints;", "constraints", "Landroidx/compose/ui/layout/Placeable;", "f0", "(J)Landroidx/compose/ui/layout/Placeable;", "Landroidx/compose/ui/layout/AlignmentLine;", "alignmentLine", "", "R0", "(Landroidx/compose/ui/layout/AlignmentLine;)I", "", "R1", "()V", "height", "a0", "(I)I", "width", "W", "c0", "I", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @SourceDebugExtension
    private final class LookaheadDelegateImpl extends LookaheadDelegate {
        public LookaheadDelegateImpl() {
            super(InnerNodeCoordinator.this);
        }

        @Override // androidx.compose.p005ui.node.LookaheadDelegate, androidx.compose.p005ui.layout.IntrinsicMeasurable
        /* JADX INFO: renamed from: I */
        public int mo19633I(int width) {
            return getLayoutNode().m20199Z0(width);
        }

        @Override // androidx.compose.p005ui.node.LookaheadCapablePlaceable
        /* JADX INFO: renamed from: R0 */
        public int mo20065R0(AlignmentLine alignmentLine) {
            Integer num = (Integer) m20425J1().mo19932q().get(alignmentLine);
            int iIntValue = num != null ? num.intValue() : Integer.MIN_VALUE;
            getCachedAlignmentLinesMap().put(alignmentLine, Integer.valueOf(iIntValue));
            return iIntValue;
        }

        @Override // androidx.compose.p005ui.node.LookaheadDelegate
        /* JADX INFO: renamed from: R1 */
        protected void mo20071R1() {
            LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegateM20200a0 = getLayoutNode().m20200a0();
            Intrinsics.m151741g(lookaheadPassDelegateM20200a0);
            lookaheadPassDelegateM20200a0.m20349w1();
        }

        @Override // androidx.compose.p005ui.node.LookaheadDelegate, androidx.compose.p005ui.layout.IntrinsicMeasurable
        /* JADX INFO: renamed from: W */
        public int mo19634W(int width) {
            return getLayoutNode().m20207d1(width);
        }

        @Override // androidx.compose.p005ui.node.LookaheadDelegate, androidx.compose.p005ui.layout.IntrinsicMeasurable
        /* JADX INFO: renamed from: a0 */
        public int mo19635a0(int height) {
            return getLayoutNode().m20209e1(height);
        }

        @Override // androidx.compose.p005ui.node.LookaheadDelegate, androidx.compose.p005ui.layout.IntrinsicMeasurable
        /* JADX INFO: renamed from: c0 */
        public int mo19636c0(int height) {
            return getLayoutNode().m20201a1(height);
        }

        @Override // androidx.compose.p005ui.layout.Measurable
        /* JADX INFO: renamed from: f0 */
        public Placeable mo19637f0(long constraints) {
            m19786M0(constraints);
            MutableVector mutableVectorM20238x0 = getLayoutNode().m20238x0();
            int size = mutableVectorM20238x0.getSize();
            if (size > 0) {
                Object[] content = mutableVectorM20238x0.getContent();
                int i3 = 0;
                do {
                    LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegateM20200a0 = ((LayoutNode) content[i3]).m20200a0();
                    Intrinsics.m151741g(lookaheadPassDelegateM20200a0);
                    lookaheadPassDelegateM20200a0.m20334E1(LayoutNode.UsageByParent.NotUsed);
                    i3++;
                } while (i3 < size);
            }
            m20424W1(getLayoutNode().getMeasurePolicy().mo2693a(this, getLayoutNode().m20154F(), constraints));
            return this;
        }
    }

    static {
        Paint paintM17633a = AndroidPaint_androidKt.m17633a();
        paintM17633a.mo17628v(Color.INSTANCE.m17840d());
        paintM17633a.mo17611C(1.0f);
        paintM17633a.mo17610B(PaintingStyle.INSTANCE.m18037b());
        f28298Y = paintM17633a;
    }

    public InnerNodeCoordinator(LayoutNode layoutNode) {
        super(layoutNode);
        this.tail = new TailModifierNode();
        mo20070r2().mo16966q2(this);
        this.lookaheadDelegate = layoutNode.getLookaheadRoot() != null ? new LookaheadDelegateImpl() : null;
    }

    /* JADX INFO: renamed from: n3 */
    private final void m20062n3() {
        if (getIsShallowPlacing()) {
            return;
        }
        m20587L2();
        getLayoutNode().m20206d0().m20370J1();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0034  */
    /* JADX WARN: Code duplicated, block: B:27:0x007b  */
    @Override // androidx.compose.p005ui.node.NodeCoordinator
    /* JADX INFO: renamed from: B2 */
    public void mo20063B2(NodeCoordinator.HitTestSource hitTestSource, long pointerPosition, HitTestResult hitTestResult, boolean isTouchEvent, boolean isInLayer) {
        boolean z2;
        boolean z3 = false;
        if (!hitTestSource.mo20625d(getLayoutNode())) {
            z2 = isInLayer;
        } else if (m20612l3(pointerPosition)) {
            z2 = isInLayer;
            z3 = true;
        } else if (isTouchEvent) {
            float fM20599Z1 = m20599Z1(pointerPosition, m20614o2());
            if (Float.isInfinite(fM20599Z1) || Float.isNaN(fM20599Z1)) {
                z2 = isInLayer;
            } else {
                z3 = true;
                z2 = false;
            }
        } else {
            z2 = isInLayer;
        }
        if (z3) {
            int i3 = hitTestResult.hitDepth;
            MutableVector mutableVectorM20236w0 = getLayoutNode().m20236w0();
            int size = mutableVectorM20236w0.getSize();
            if (size > 0) {
                Object[] content = mutableVectorM20236w0.getContent();
                int i4 = size - 1;
                do {
                    LayoutNode layoutNode = (LayoutNode) content[i4];
                    if (layoutNode.mo19670p()) {
                        hitTestSource.mo20624c(layoutNode, pointerPosition, hitTestResult, isTouchEvent, z2);
                        if (!hitTestResult.m20047o()) {
                            i4--;
                        } else {
                            if (!hitTestResult.getShouldSharePointerInputWithSibling()) {
                                break;
                            }
                            hitTestResult.m20042b();
                            i4--;
                        }
                    } else {
                        i4--;
                    }
                } while (i4 >= 0);
            }
            hitTestResult.hitDepth = i3;
        }
    }

    @Override // androidx.compose.p005ui.layout.IntrinsicMeasurable
    /* JADX INFO: renamed from: I */
    public int mo19633I(int width) {
        return getLayoutNode().m20195X0(width);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.p005ui.node.NodeCoordinator, androidx.compose.p005ui.layout.Placeable
    /* JADX INFO: renamed from: I0 */
    public void mo19784I0(long position, float zIndex, GraphicsLayer layer) {
        super.mo19784I0(position, zIndex, layer);
        m20062n3();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.p005ui.node.NodeCoordinator, androidx.compose.p005ui.layout.Placeable
    /* JADX INFO: renamed from: K0 */
    public void mo19639K0(long position, float zIndex, Function1 layerBlock) {
        super.mo19639K0(position, zIndex, layerBlock);
        m20062n3();
    }

    @Override // androidx.compose.p005ui.node.NodeCoordinator
    /* JADX INFO: renamed from: N2 */
    public void mo20064N2(Canvas canvas, GraphicsLayer graphicsLayer) {
        Owner ownerM20266b = LayoutNodeKt.m20266b(getLayoutNode());
        MutableVector mutableVectorM20236w0 = getLayoutNode().m20236w0();
        int size = mutableVectorM20236w0.getSize();
        if (size > 0) {
            Object[] content = mutableVectorM20236w0.getContent();
            int i3 = 0;
            do {
                LayoutNode layoutNode = (LayoutNode) content[i3];
                if (layoutNode.mo19670p()) {
                    layoutNode.m20144B(canvas, graphicsLayer);
                }
                i3++;
            } while (i3 < size);
        }
        if (ownerM20266b.getShowLayoutBounds()) {
            m20602b2(canvas, f28298Y);
        }
    }

    @Override // androidx.compose.p005ui.node.LookaheadCapablePlaceable
    /* JADX INFO: renamed from: R0 */
    public int mo20065R0(AlignmentLine alignmentLine) {
        LookaheadDelegate lookaheadDelegate = getLookaheadDelegate();
        if (lookaheadDelegate != null) {
            return lookaheadDelegate.mo20065R0(alignmentLine);
        }
        Integer num = (Integer) m20608i2().mo19932q().get(alignmentLine);
        if (num != null) {
            return num.intValue();
        }
        return Integer.MIN_VALUE;
    }

    @Override // androidx.compose.p005ui.layout.IntrinsicMeasurable
    /* JADX INFO: renamed from: W */
    public int mo19634W(int width) {
        return getLayoutNode().m20203b1(width);
    }

    @Override // androidx.compose.p005ui.layout.IntrinsicMeasurable
    /* JADX INFO: renamed from: a0 */
    public int mo19635a0(int height) {
        return getLayoutNode().m20205c1(height);
    }

    @Override // androidx.compose.p005ui.layout.IntrinsicMeasurable
    /* JADX INFO: renamed from: c0 */
    public int mo19636c0(int height) {
        return getLayoutNode().m20197Y0(height);
    }

    @Override // androidx.compose.p005ui.node.NodeCoordinator
    /* JADX INFO: renamed from: d2 */
    public void mo20066d2() {
        if (getLookaheadDelegate() == null) {
            m20069o3(new LookaheadDelegateImpl());
        }
    }

    @Override // androidx.compose.p005ui.layout.Measurable
    /* JADX INFO: renamed from: f0 */
    public Placeable mo19637f0(long constraints) {
        if (getForceMeasureWithLookaheadConstraints()) {
            LookaheadDelegate lookaheadDelegate = getLookaheadDelegate();
            Intrinsics.m151741g(lookaheadDelegate);
            constraints = lookaheadDelegate.m20428N1();
        }
        m19786M0(constraints);
        MutableVector mutableVectorM20238x0 = getLayoutNode().m20238x0();
        int size = mutableVectorM20238x0.getSize();
        if (size > 0) {
            Object[] content = mutableVectorM20238x0.getContent();
            int i3 = 0;
            do {
                ((LayoutNode) content[i3]).m20206d0().m20374Q1(LayoutNode.UsageByParent.NotUsed);
                i3++;
            } while (i3 < size);
        }
        m20594V2(getLayoutNode().getMeasurePolicy().mo2693a(this, getLayoutNode().m20156G(), constraints));
        m20586K2();
        return this;
    }

    @Override // androidx.compose.p005ui.node.NodeCoordinator
    /* JADX INFO: renamed from: m3, reason: from getter and merged with bridge method [inline-methods] */
    public TailModifierNode mo20070r2() {
        return this.tail;
    }

    @Override // androidx.compose.p005ui.node.NodeCoordinator
    /* JADX INFO: renamed from: n2, reason: from getter */
    public LookaheadDelegate getLookaheadDelegate() {
        return this.lookaheadDelegate;
    }

    /* JADX INFO: renamed from: o3 */
    protected void m20069o3(LookaheadDelegate lookaheadDelegate) {
        this.lookaheadDelegate = lookaheadDelegate;
    }
}
