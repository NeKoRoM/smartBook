package androidx.compose.p005ui.node;

import androidx.compose.p005ui.layout.AlignmentLine;
import androidx.compose.p005ui.layout.LayoutCoordinates;
import androidx.compose.p005ui.layout.LookaheadLayoutCoordinates;
import androidx.compose.p005ui.layout.Measurable;
import androidx.compose.p005ui.layout.MeasureResult;
import androidx.compose.p005ui.unit.IntOffset;
import androidx.compose.p005ui.unit.IntSize;
import androidx.compose.p005ui.unit.IntSizeKt;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C14170v8;
import com.json.C14207w8;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\b \u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\tH\u0010¢\u0006\u0004\b\u0011\u0010\u0012J=\u0010\u0019\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00132\u0019\u0010\u0018\u001a\u0015\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\u0015¢\u0006\u0002\b\u0017H\u0004ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001b\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0000ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u000bJ\u000f\u0010\u001c\u001a\u00020\tH\u0014¢\u0006\u0004\b\u001c\u0010\u0012J\u0017\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u000eH\u0016¢\u0006\u0004\b \u0010\u001fJ\u0017\u0010\"\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\"\u0010\u001fJ\u0017\u0010#\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u000eH\u0016¢\u0006\u0004\b#\u0010\u001fJ%\u0010'\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u00002\u0006\u0010&\u001a\u00020%H\u0000ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b'\u0010(R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R(\u0010\b\u001a\u00020\u00078\u0016@\u0016X\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u0010\u000bR$\u00105\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000e\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0017\u0010;\u001a\u0002068\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R(\u0010B\u001a\u0004\u0018\u00010<2\b\u0010=\u001a\u0004\u0018\u00010<8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b>\u0010?\"\u0004\b@\u0010AR&\u0010F\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000e028\u0004X\u0084\u0004¢\u0006\f\n\u0004\bC\u00104\u001a\u0004\bD\u0010ER\u0016\u0010I\u001a\u0004\u0018\u00010\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bG\u0010HR\u0014\u0010L\u001a\u00020%8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010KR\u0014\u0010O\u001a\u00020<8PX\u0090\u0004¢\u0006\u0006\u001a\u0004\bM\u0010NR\u0014\u0010Q\u001a\u00020%8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bP\u0010KR\u0014\u0010U\u001a\u00020R8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bS\u0010TR\u0014\u0010X\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bV\u0010WR\u0014\u0010Z\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bY\u0010WR\u0016\u0010\\\u001a\u0004\u0018\u00010\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b[\u0010HR\u0014\u0010`\u001a\u00020]8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b^\u0010_R\u0014\u0010d\u001a\u00020a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bb\u0010cR\u001a\u0010g\u001a\u00020e8@X\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bf\u00100R\u001a\u0010j\u001a\u00020h8@X\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bi\u00100R\u0014\u0010n\u001a\u00020k8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bl\u0010mR\u0016\u0010q\u001a\u0004\u0018\u00010o8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b>\u0010p\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006r"}, m150671d2 = {"Landroidx/compose/ui/node/LookaheadDelegate;", "Landroidx/compose/ui/layout/Measurable;", "Landroidx/compose/ui/node/LookaheadCapablePlaceable;", "Landroidx/compose/ui/node/NodeCoordinator;", "coordinator", "<init>", "(Landroidx/compose/ui/node/NodeCoordinator;)V", "Landroidx/compose/ui/unit/IntOffset;", C14170v8.h.f104147L, "", "S1", "(J)V", "Landroidx/compose/ui/layout/AlignmentLine;", "alignmentLine", "", "L1", "(Landroidx/compose/ui/layout/AlignmentLine;)I", "x1", "()V", "", "zIndex", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/GraphicsLayerScope;", "Lkotlin/ExtensionFunctionType;", "layerBlock", "K0", "(JFLkotlin/jvm/functions/Function1;)V", "T1", "R1", "height", "a0", "(I)I", "c0", "width", "W", "I", "ancestor", "", "excludingAgnosticOffset", "U1", "(Landroidx/compose/ui/node/LookaheadDelegate;Z)J", "r", "Landroidx/compose/ui/node/NodeCoordinator;", "O1", "()Landroidx/compose/ui/node/NodeCoordinator;", "s", "J", "m1", "()J", "V1", "", "t", "Ljava/util/Map;", "oldAlignmentLines", "Landroidx/compose/ui/layout/LookaheadLayoutCoordinates;", "u", "Landroidx/compose/ui/layout/LookaheadLayoutCoordinates;", "P1", "()Landroidx/compose/ui/layout/LookaheadLayoutCoordinates;", "lookaheadLayoutCoordinates", "Landroidx/compose/ui/layout/MeasureResult;", "result", "v", "Landroidx/compose/ui/layout/MeasureResult;", "W1", "(Landroidx/compose/ui/layout/MeasureResult;)V", "_measureResult", "w", "M1", "()Ljava/util/Map;", "cachedAlignmentLinesMap", "Y0", "()Landroidx/compose/ui/node/LookaheadCapablePlaceable;", "child", "e1", "()Z", "hasMeasureResult", "g1", "()Landroidx/compose/ui/layout/MeasureResult;", "measureResult", "V0", "isLookingAhead", "Landroidx/compose/ui/unit/LayoutDirection;", "getLayoutDirection", "()Landroidx/compose/ui/unit/LayoutDirection;", "layoutDirection", "getDensity", "()F", "density", "C1", "fontScale", "i1", "parent", "Landroidx/compose/ui/node/LayoutNode;", "F0", "()Landroidx/compose/ui/node/LayoutNode;", "layoutNode", "Landroidx/compose/ui/layout/LayoutCoordinates;", "Z0", "()Landroidx/compose/ui/layout/LayoutCoordinates;", C14207w8.COORDINATES, "Landroidx/compose/ui/unit/IntSize;", "Q1", "size", "Landroidx/compose/ui/unit/Constraints;", "N1", "constraints", "Landroidx/compose/ui/node/AlignmentLinesOwner;", "J1", "()Landroidx/compose/ui/node/AlignmentLinesOwner;", "alignmentLinesOwner", "", "()Ljava/lang/Object;", "parentData", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public abstract class LookaheadDelegate extends LookaheadCapablePlaceable implements Measurable {

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final NodeCoordinator coordinator;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private Map oldAlignmentLines;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private MeasureResult _measureResult;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private long position = IntOffset.INSTANCE.m23609a();

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final LookaheadLayoutCoordinates lookaheadLayoutCoordinates = new LookaheadLayoutCoordinates(this);

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private final Map cachedAlignmentLinesMap = new LinkedHashMap();

    public LookaheadDelegate(NodeCoordinator nodeCoordinator) {
        this.coordinator = nodeCoordinator;
    }

    /* JADX INFO: renamed from: S1 */
    private final void m20423S1(long position) {
        if (!IntOffset.m23600g(getCom.ironsource.v8.h.L java.lang.String(), position)) {
            m20434V1(position);
            LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegateM20292H = getLayoutNode().getLayoutDelegate().getLookaheadPassDelegate();
            if (lookaheadPassDelegateM20292H != null) {
                lookaheadPassDelegateM20292H.m20347r1();
            }
            m20414p1(this.coordinator);
        }
        if (getIsPlacingForAlignment()) {
            return;
        }
        m20405U0(mo20409g1());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W1 */
    public final void m20424W1(MeasureResult measureResult) {
        Unit unit;
        Map map;
        if (measureResult != null) {
            m19785L0(IntSizeKt.m23642a(measureResult.getWidth(), measureResult.getHeight()));
            unit = Unit.f175455a;
        } else {
            unit = null;
        }
        if (unit == null) {
            m19785L0(IntSize.INSTANCE.m23641a());
        }
        if (!Intrinsics.m151739e(this._measureResult, measureResult) && measureResult != null && ((((map = this.oldAlignmentLines) != null && !map.isEmpty()) || !measureResult.getAlignmentLines().isEmpty()) && !Intrinsics.m151739e(measureResult.getAlignmentLines(), this.oldAlignmentLines))) {
            m20425J1().getAlignmentLines().m19915m();
            Map linkedHashMap = this.oldAlignmentLines;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap();
                this.oldAlignmentLines = linkedHashMap;
            }
            linkedHashMap.clear();
            linkedHashMap.putAll(measureResult.getAlignmentLines());
        }
        this._measureResult = measureResult;
    }

    @Override // androidx.compose.p005ui.unit.FontScaling
    /* JADX INFO: renamed from: C1 */
    public float getFontScale() {
        return this.coordinator.getFontScale();
    }

    @Override // androidx.compose.p005ui.node.LookaheadCapablePlaceable, androidx.compose.p005ui.node.MeasureScopeWithLayoutNode
    /* JADX INFO: renamed from: F0 */
    public LayoutNode getLayoutNode() {
        return this.coordinator.getLayoutNode();
    }

    /* JADX INFO: renamed from: I */
    public int mo19633I(int width) {
        NodeCoordinator wrapped = this.coordinator.getWrapped();
        Intrinsics.m151741g(wrapped);
        LookaheadDelegate lookaheadDelegate = wrapped.getLookaheadDelegate();
        Intrinsics.m151741g(lookaheadDelegate);
        return lookaheadDelegate.mo19633I(width);
    }

    /* JADX INFO: renamed from: J1 */
    public AlignmentLinesOwner m20425J1() {
        AlignmentLinesOwner alignmentLinesOwnerM20287C = this.coordinator.getLayoutNode().getLayoutDelegate().m20287C();
        Intrinsics.m151741g(alignmentLinesOwnerM20287C);
        return alignmentLinesOwnerM20287C;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.p005ui.layout.Placeable
    /* JADX INFO: renamed from: K0 */
    public final void mo19639K0(long position, float zIndex, Function1 layerBlock) {
        m20423S1(position);
        if (getIsShallowPlacing()) {
            return;
        }
        mo20071R1();
    }

    /* JADX INFO: renamed from: L1 */
    public final int m20426L1(AlignmentLine alignmentLine) {
        Integer num = (Integer) this.cachedAlignmentLinesMap.get(alignmentLine);
        if (num != null) {
            return num.intValue();
        }
        return Integer.MIN_VALUE;
    }

    /* JADX INFO: renamed from: M1, reason: from getter */
    protected final Map getCachedAlignmentLinesMap() {
        return this.cachedAlignmentLinesMap;
    }

    /* JADX INFO: renamed from: N1 */
    public final long m20428N1() {
        return getMeasurementConstraints();
    }

    /* JADX INFO: renamed from: O1, reason: from getter */
    public final NodeCoordinator getCoordinator() {
        return this.coordinator;
    }

    /* JADX INFO: renamed from: P1, reason: from getter */
    public final LookaheadLayoutCoordinates getLookaheadLayoutCoordinates() {
        return this.lookaheadLayoutCoordinates;
    }

    /* JADX INFO: renamed from: Q1 */
    public final long m20431Q1() {
        return IntSizeKt.m23642a(getWidth(), getHeight());
    }

    /* JADX INFO: renamed from: R1 */
    protected void mo20071R1() {
        mo20409g1().mo5798p();
    }

    /* JADX INFO: renamed from: T1 */
    public final void m20432T1(long position) {
        m20423S1(IntOffset.m23605l(position, getApparentToRealOffset()));
    }

    /* JADX INFO: renamed from: U1 */
    public final long m20433U1(LookaheadDelegate ancestor, boolean excludingAgnosticOffset) {
        long jM23609a = IntOffset.INSTANCE.m23609a();
        LookaheadDelegate lookaheadDelegate = this;
        while (!Intrinsics.m151739e(lookaheadDelegate, ancestor)) {
            if (!lookaheadDelegate.getIsPlacedUnderMotionFrameOfReference() || !excludingAgnosticOffset) {
                jM23609a = IntOffset.m23605l(jM23609a, lookaheadDelegate.getCom.ironsource.v8.h.L java.lang.String());
            }
            NodeCoordinator wrappedBy = lookaheadDelegate.coordinator.getWrappedBy();
            Intrinsics.m151741g(wrappedBy);
            lookaheadDelegate = wrappedBy.getLookaheadDelegate();
            Intrinsics.m151741g(lookaheadDelegate);
        }
        return jM23609a;
    }

    @Override // androidx.compose.p005ui.node.LookaheadCapablePlaceable, androidx.compose.p005ui.layout.IntrinsicMeasureScope
    /* JADX INFO: renamed from: V0 */
    public boolean mo6277V0() {
        return true;
    }

    /* JADX INFO: renamed from: V1 */
    public void m20434V1(long j3) {
        this.position = j3;
    }

    /* JADX INFO: renamed from: W */
    public int mo19634W(int width) {
        NodeCoordinator wrapped = this.coordinator.getWrapped();
        Intrinsics.m151741g(wrapped);
        LookaheadDelegate lookaheadDelegate = wrapped.getLookaheadDelegate();
        Intrinsics.m151741g(lookaheadDelegate);
        return lookaheadDelegate.mo19634W(width);
    }

    @Override // androidx.compose.p005ui.node.LookaheadCapablePlaceable
    /* JADX INFO: renamed from: Y0 */
    public LookaheadCapablePlaceable mo20406Y0() {
        NodeCoordinator wrapped = this.coordinator.getWrapped();
        if (wrapped != null) {
            return wrapped.getLookaheadDelegate();
        }
        return null;
    }

    @Override // androidx.compose.p005ui.node.LookaheadCapablePlaceable
    /* JADX INFO: renamed from: Z0 */
    public LayoutCoordinates mo20407Z0() {
        return this.lookaheadLayoutCoordinates;
    }

    /* JADX INFO: renamed from: a0 */
    public int mo19635a0(int height) {
        NodeCoordinator wrapped = this.coordinator.getWrapped();
        Intrinsics.m151741g(wrapped);
        LookaheadDelegate lookaheadDelegate = wrapped.getLookaheadDelegate();
        Intrinsics.m151741g(lookaheadDelegate);
        return lookaheadDelegate.mo19635a0(height);
    }

    /* JADX INFO: renamed from: c0 */
    public int mo19636c0(int height) {
        NodeCoordinator wrapped = this.coordinator.getWrapped();
        Intrinsics.m151741g(wrapped);
        LookaheadDelegate lookaheadDelegate = wrapped.getLookaheadDelegate();
        Intrinsics.m151741g(lookaheadDelegate);
        return lookaheadDelegate.mo19636c0(height);
    }

    @Override // androidx.compose.p005ui.node.LookaheadCapablePlaceable
    /* JADX INFO: renamed from: e1 */
    public boolean mo20408e1() {
        return this._measureResult != null;
    }

    @Override // androidx.compose.p005ui.node.LookaheadCapablePlaceable
    /* JADX INFO: renamed from: g1 */
    public MeasureResult mo20409g1() {
        MeasureResult measureResult = this._measureResult;
        if (measureResult != null) {
            return measureResult;
        }
        throw new IllegalStateException("LookaheadDelegate has not been measured yet when measureResult is requested.");
    }

    @Override // androidx.compose.p005ui.unit.Density
    public float getDensity() {
        return this.coordinator.getDensity();
    }

    @Override // androidx.compose.p005ui.layout.IntrinsicMeasureScope
    public LayoutDirection getLayoutDirection() {
        return this.coordinator.getLayoutDirection();
    }

    @Override // androidx.compose.p005ui.node.LookaheadCapablePlaceable
    /* JADX INFO: renamed from: i1 */
    public LookaheadCapablePlaceable mo20410i1() {
        NodeCoordinator wrappedBy = this.coordinator.getWrappedBy();
        if (wrappedBy != null) {
            return wrappedBy.getLookaheadDelegate();
        }
        return null;
    }

    @Override // androidx.compose.p005ui.node.LookaheadCapablePlaceable
    /* JADX INFO: renamed from: m1, reason: from getter */
    public long getCom.ironsource.v8.h.L java.lang.String() {
        return this.position;
    }

    @Override // androidx.compose.p005ui.layout.Placeable, androidx.compose.p005ui.layout.IntrinsicMeasurable
    /* JADX INFO: renamed from: v */
    public Object getParentData() {
        return this.coordinator.getParentData();
    }

    @Override // androidx.compose.p005ui.node.LookaheadCapablePlaceable
    /* JADX INFO: renamed from: x1 */
    public void mo20418x1() {
        mo19639K0(getCom.ironsource.v8.h.L java.lang.String(), 0.0f, null);
    }
}
