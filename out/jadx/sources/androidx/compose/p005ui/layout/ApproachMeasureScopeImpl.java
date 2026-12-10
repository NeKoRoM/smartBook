package androidx.compose.p005ui.layout;

import androidx.compose.p005ui.internal.InlineClassHelperKt;
import androidx.compose.p005ui.node.LayoutModifierNodeCoordinator;
import androidx.compose.p005ui.node.LookaheadDelegate;
import androidx.compose.p005ui.node.NodeCoordinator;
import androidx.compose.p005ui.unit.IntSizeKt;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes10.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJO\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\n0\r2\u0017\u0010\u0014\u001a\u0013\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010¢\u0006\u0002\b\u0013H\u0096\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\n*\u00020\u0018H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\n*\u00020\u001bH\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u0018*\u00020\u001bH\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010!\u001a\u00020\u0018*\u00020 H\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b!\u0010\"J\u001a\u0010#\u001a\u00020\u0018*\u00020\nH\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020&*\u00020%H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020 *\u00020\u0018H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b)\u0010\"J\u0017\u0010*\u001a\u00020 *\u00020\u001bH\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b*\u0010\u001fJ\u0017\u0010+\u001a\u00020%*\u00020&H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b+\u0010(J\u0017\u0010,\u001a\u00020\u001b*\u00020\u0018H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b,\u0010-J\u001a\u0010.\u001a\u00020\u001b*\u00020 H\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b.\u0010-J\u0013\u00100\u001a\u00020/*\u00020/H\u0016¢\u0006\u0004\b0\u00101Jg\u00104\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\n0\r2\u0019\u00103\u001a\u0015\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0010¢\u0006\u0002\b\u00132\u0017\u0010\u0014\u001a\u0013\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010¢\u0006\u0002\b\u0013H\u0016¢\u0006\u0004\b4\u00105R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010G\u001a\u00020@8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u0014\u0010J\u001a\u00020 8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\bH\u0010IR\u0014\u0010L\u001a\u00020 8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\bK\u0010IR\u0014\u0010P\u001a\u00020M8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bN\u0010OR\u001a\u0010T\u001a\u00020Q8VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bR\u0010SR\u0014\u0010V\u001a\u00020@8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bU\u0010D\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006W"}, m150671d2 = {"Landroidx/compose/ui/layout/ApproachMeasureScopeImpl;", "Landroidx/compose/ui/layout/ApproachMeasureScope;", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/LookaheadScope;", "Landroidx/compose/ui/node/LayoutModifierNodeCoordinator;", "coordinator", "Landroidx/compose/ui/layout/ApproachLayoutModifierNode;", "approachNode", "<init>", "(Landroidx/compose/ui/node/LayoutModifierNodeCoordinator;Landroidx/compose/ui/layout/ApproachLayoutModifierNode;)V", "", "width", "height", "", "Landroidx/compose/ui/layout/AlignmentLine;", "alignmentLines", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "", "Lkotlin/ExtensionFunctionType;", "placementBlock", "Landroidx/compose/ui/layout/MeasureResult;", "o1", "(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/unit/Dp;", "b1", "(F)I", "Landroidx/compose/ui/unit/TextUnit;", "H1", "(J)I", "S", "(J)F", "", "z0", "(F)F", "w", "(I)F", "Landroidx/compose/ui/geometry/Size;", "Landroidx/compose/ui/unit/DpSize;", "R", "(J)J", "D1", "f1", "G0", "O0", "(F)J", "U", "Landroidx/compose/ui/layout/LayoutCoordinates;", C13832nb.f102296q, "(Landroidx/compose/ui/layout/LayoutCoordinates;)Landroidx/compose/ui/layout/LayoutCoordinates;", "Landroidx/compose/ui/layout/RulerScope;", "rulers", "I1", "(IILjava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/layout/MeasureResult;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/ui/node/LayoutModifierNodeCoordinator;", "t", "()Landroidx/compose/ui/node/LayoutModifierNodeCoordinator;", "c", "Landroidx/compose/ui/layout/ApproachLayoutModifierNode;", CampaignEx.JSON_KEY_AD_Q, "()Landroidx/compose/ui/layout/ApproachLayoutModifierNode;", "y", "(Landroidx/compose/ui/layout/ApproachLayoutModifierNode;)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Z", TtmlNode.TAG_P, "()Z", "x", "(Z)V", "approachMeasureRequired", "getDensity", "()F", "density", "C1", "fontScale", "Landroidx/compose/ui/unit/LayoutDirection;", "getLayoutDirection", "()Landroidx/compose/ui/unit/LayoutDirection;", "layoutDirection", "Landroidx/compose/ui/unit/IntSize;", "v", "()J", "lookaheadSize", "V0", "isLookingAhead", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ApproachMeasureScopeImpl implements ApproachMeasureScope, MeasureScope, LookaheadScope {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final LayoutModifierNodeCoordinator coordinator;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private ApproachLayoutModifierNode approachNode;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private boolean approachMeasureRequired;

    public ApproachMeasureScopeImpl(LayoutModifierNodeCoordinator layoutModifierNodeCoordinator, ApproachLayoutModifierNode approachLayoutModifierNode) {
        this.coordinator = layoutModifierNodeCoordinator;
        this.approachNode = approachLayoutModifierNode;
    }

    @Override // androidx.compose.p005ui.unit.FontScaling
    /* JADX INFO: renamed from: C1 */
    public float getFontScale() {
        return this.coordinator.getFontScale();
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: D1 */
    public float mo4383D1(float f3) {
        return this.coordinator.mo4383D1(f3);
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: G0 */
    public long mo4384G0(long j3) {
        return this.coordinator.mo4384G0(j3);
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: H1 */
    public int mo4385H1(long j3) {
        return this.coordinator.mo4385H1(j3);
    }

    @Override // androidx.compose.p005ui.layout.MeasureScope
    /* JADX INFO: renamed from: I1 */
    public MeasureResult mo6276I1(final int width, final int height, final Map alignmentLines, final Function1 rulers, final Function1 placementBlock) {
        if (!((width & (-16777216)) == 0 && ((-16777216) & height) == 0)) {
            InlineClassHelperKt.m19569b("Size(" + width + " x " + height + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new MeasureResult(width, height, alignmentLines, rulers, placementBlock, this) { // from class: androidx.compose.ui.layout.ApproachMeasureScopeImpl$layout$1

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final int width;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            private final int height;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            private final Map alignmentLines;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            private final Function1 rulers;

            /* JADX INFO: renamed from: e */
            final /* synthetic */ Function1 f28014e;

            /* JADX INFO: renamed from: f */
            final /* synthetic */ ApproachMeasureScopeImpl f28015f;

            {
                this.f28014e = placementBlock;
                this.f28015f = this;
                this.width = width;
                this.height = height;
                this.alignmentLines = alignmentLines;
                this.rulers = rulers;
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
            /* JADX INFO: renamed from: n, reason: from getter */
            public Map getAlignmentLines() {
                return this.alignmentLines;
            }

            @Override // androidx.compose.p005ui.layout.MeasureResult
            /* JADX INFO: renamed from: o, reason: from getter */
            public Function1 getRulers() {
                return this.rulers;
            }

            @Override // androidx.compose.p005ui.layout.MeasureResult
            /* JADX INFO: renamed from: p */
            public void mo5798p() {
                this.f28014e.invoke(this.f28015f.getCoordinator().getPlacementScope());
            }
        };
    }

    @Override // androidx.compose.p005ui.unit.FontScaling
    /* JADX INFO: renamed from: O0 */
    public long mo4386O0(float f3) {
        return this.coordinator.mo4386O0(f3);
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: R */
    public long mo4388R(long j3) {
        return this.coordinator.mo4388R(j3);
    }

    @Override // androidx.compose.p005ui.unit.FontScaling
    /* JADX INFO: renamed from: S */
    public float mo4389S(long j3) {
        return this.coordinator.mo4389S(j3);
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: U */
    public long mo4390U(float f3) {
        return this.coordinator.mo4390U(f3);
    }

    @Override // androidx.compose.p005ui.layout.IntrinsicMeasureScope
    /* JADX INFO: renamed from: V0 */
    public boolean mo6277V0() {
        return false;
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: b1 */
    public int mo4391b1(float f3) {
        return this.coordinator.mo4391b1(f3);
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: f1 */
    public float mo4392f1(long j3) {
        return this.coordinator.mo4392f1(j3);
    }

    @Override // androidx.compose.p005ui.unit.Density
    public float getDensity() {
        return this.coordinator.getDensity();
    }

    @Override // androidx.compose.p005ui.layout.IntrinsicMeasureScope
    public LayoutDirection getLayoutDirection() {
        return this.coordinator.getLayoutDirection();
    }

    @Override // androidx.compose.p005ui.layout.LookaheadScope
    /* JADX INFO: renamed from: n */
    public LayoutCoordinates mo3099n(LayoutCoordinates layoutCoordinates) {
        LookaheadLayoutCoordinates lookaheadLayoutCoordinates;
        if (layoutCoordinates instanceof LookaheadLayoutCoordinates) {
            return layoutCoordinates;
        }
        if (layoutCoordinates instanceof NodeCoordinator) {
            LookaheadDelegate lookaheadDelegate = ((NodeCoordinator) layoutCoordinates).getLookaheadDelegate();
            return (lookaheadDelegate == null || (lookaheadLayoutCoordinates = lookaheadDelegate.getLookaheadLayoutCoordinates()) == null) ? layoutCoordinates : lookaheadLayoutCoordinates;
        }
        throw new IllegalArgumentException("Unsupported LayoutCoordinates: " + layoutCoordinates);
    }

    @Override // androidx.compose.p005ui.layout.MeasureScope
    /* JADX INFO: renamed from: o1 */
    public MeasureResult mo6278o1(int width, int height, Map alignmentLines, Function1 placementBlock) {
        return this.coordinator.mo6278o1(width, height, alignmentLines, placementBlock);
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final boolean getApproachMeasureRequired() {
        return this.approachMeasureRequired;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final ApproachLayoutModifierNode getApproachNode() {
        return this.approachNode;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final LayoutModifierNodeCoordinator getCoordinator() {
        return this.coordinator;
    }

    /* JADX INFO: renamed from: v */
    public long m19593v() {
        LookaheadDelegate lookaheadDelegate = this.coordinator.getLookaheadDelegate();
        Intrinsics.m151741g(lookaheadDelegate);
        MeasureResult measureResultMo20409g1 = lookaheadDelegate.mo20409g1();
        return IntSizeKt.m23642a(measureResultMo20409g1.getWidth(), measureResultMo20409g1.getHeight());
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: w */
    public float mo4394w(int i3) {
        return this.coordinator.mo4394w(i3);
    }

    /* JADX INFO: renamed from: x */
    public final void m19594x(boolean z2) {
        this.approachMeasureRequired = z2;
    }

    /* JADX INFO: renamed from: y */
    public final void m19595y(ApproachLayoutModifierNode approachLayoutModifierNode) {
        this.approachNode = approachLayoutModifierNode;
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: z0 */
    public float mo4395z0(float f3) {
        return this.coordinator.mo4395z0(f3);
    }
}
