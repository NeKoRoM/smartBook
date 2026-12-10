package androidx.compose.p005ui.layout;

import androidx.compose.p005ui.graphics.layer.GraphicsLayer;
import androidx.compose.p005ui.node.MotionReferencePlacementDelegate;
import androidx.compose.p005ui.unit.Constraints;
import androidx.compose.p005ui.unit.IntOffset;
import androidx.compose.p005ui.unit.IntOffsetKt;
import androidx.compose.p005ui.unit.IntSize;
import androidx.compose.p005ui.unit.IntSizeKt;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C13832nb;
import com.json.C14170v8;
import com.json.C14207w8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\b'\u0018\u00002\u00020\u0001:\u00013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J=\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0019\u0010\r\u001a\u0015\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0004\u0018\u00010\n¢\u0006\u0002\b\fH$ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ*\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0014ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013R$\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00148\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R$\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00148\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019R0\u0010&\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001e8\u0004@DX\u0084\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R0\u0010+\u001a\u00020'2\u0006\u0010\u001f\u001a\u00020'8\u0004@DX\u0084\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b(\u0010!\u001a\u0004\b)\u0010#\"\u0004\b*\u0010%R*\u0010.\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00068\u0004@BX\u0084\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b,\u0010!\u001a\u0004\b-\u0010#R\u0014\u00100\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b/\u0010\u0019R\u0014\u00102\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b1\u0010\u0019\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00064"}, m150671d2 = {"Landroidx/compose/ui/layout/Placeable;", "Landroidx/compose/ui/layout/Measured;", "<init>", "()V", "", "H0", "Landroidx/compose/ui/unit/IntOffset;", C14170v8.h.f104147L, "", "zIndex", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/GraphicsLayerScope;", "Lkotlin/ExtensionFunctionType;", "layerBlock", "K0", "(JFLkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "layer", "I0", "(JFLandroidx/compose/ui/graphics/layer/GraphicsLayer;)V", "", "<set-?>", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "D0", "()I", "width", "c", "t0", "height", "Landroidx/compose/ui/unit/IntSize;", "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "J", "w0", "()J", "L0", "(J)V", "measuredSize", "Landroidx/compose/ui/unit/Constraints;", "f", "y0", "M0", "measurementConstraints", "g", "s0", "apparentToRealOffset", "x0", "measuredWidth", "u0", "measuredHeight", "PlacementScope", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public abstract class Placeable implements Measured {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int width;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private int height;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private long measuredSize = IntSizeKt.m23642a(0, 0);

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private long measurementConstraints = PlaceableKt.f28171b;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private long apparentToRealOffset = IntOffset.INSTANCE.m23609a();

    /* JADX INFO: loaded from: classes2.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\f\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ+\u0010\u0011\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0013\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\u0012J&\u0010\u0014\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\rJA\u0010\u0019\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0019\b\u0002\u0010\u0018\u001a\u0013\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00050\u0015¢\u0006\u0002\b\u0017ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aJF\u0010\u001b\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0019\b\u0002\u0010\u0018\u001a\u0013\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00050\u0015¢\u0006\u0002\b\u0017¢\u0006\u0004\b\u001b\u0010\u001cJF\u0010\u001d\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0019\b\u0002\u0010\u0018\u001a\u0013\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00050\u0015¢\u0006\u0002\b\u0017¢\u0006\u0004\b\u001d\u0010\u001cJA\u0010\u000f\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0019\b\u0002\u0010\u0018\u001a\u0013\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00050\u0015¢\u0006\u0002\b\u0017ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u001aJ.\u0010\u0010\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010\u000b\u001a\u00020\nø\u0001\u0000¢\u0006\u0004\b\u0010\u0010 J.\u0010!\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010\u000b\u001a\u00020\nø\u0001\u0000¢\u0006\u0004\b!\u0010 J&\u0010#\u001a\u00020\u00052\u0017\u0010\"\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00050\u0015¢\u0006\u0002\b\u0017¢\u0006\u0004\b#\u0010$R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010+\u001a\u00020\u000e8$X¤\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*R\u0014\u0010/\u001a\u00020,8$X¤\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.R\u0016\u00103\u001a\u0004\u0018\u0001008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b1\u00102\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00064"}, m150671d2 = {"Landroidx/compose/ui/layout/Placeable$PlacementScope;", "", "<init>", "()V", "Landroidx/compose/ui/layout/Placeable;", "", "g", "(Landroidx/compose/ui/layout/Placeable;)V", "Landroidx/compose/ui/unit/IntOffset;", C14170v8.h.f104147L, "", "zIndex", C13832nb.f102296q, "(Landroidx/compose/ui/layout/Placeable;JF)V", "", "x", "y", "l", "(Landroidx/compose/ui/layout/Placeable;IIF)V", "h", "j", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/GraphicsLayerScope;", "Lkotlin/ExtensionFunctionType;", "layerBlock", "r", "(Landroidx/compose/ui/layout/Placeable;JFLkotlin/jvm/functions/Function1;)V", TtmlNode.TAG_P, "(Landroidx/compose/ui/layout/Placeable;IIFLkotlin/jvm/functions/Function1;)V", "v", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "layer", "(Landroidx/compose/ui/layout/Placeable;JLandroidx/compose/ui/graphics/layer/GraphicsLayer;F)V", "s", "block", "B", "(Lkotlin/jvm/functions/Function1;)V", "", "a", "Z", "motionFrameOfReferencePlacement", "f", "()I", "parentWidth", "Landroidx/compose/ui/unit/LayoutDirection;", "e", "()Landroidx/compose/ui/unit/LayoutDirection;", "parentLayoutDirection", "Landroidx/compose/ui/layout/LayoutCoordinates;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Landroidx/compose/ui/layout/LayoutCoordinates;", C14207w8.COORDINATES, "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @PlacementScopeMarker
    @SourceDebugExtension
    public static abstract class PlacementScope {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private boolean motionFrameOfReferencePlacement;

        /* JADX INFO: renamed from: A */
        public static /* synthetic */ void m19793A(PlacementScope placementScope, Placeable placeable, long j3, GraphicsLayer graphicsLayer, float f3, int i3, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeWithLayer-aW-9-wM");
            }
            placementScope.m19817y(placeable, j3, graphicsLayer, (i3 & 4) != 0 ? 0.0f : f3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: g */
        public final void m19797g(Placeable placeable) {
            if (placeable instanceof MotionReferencePlacementDelegate) {
                ((MotionReferencePlacementDelegate) placeable).mo20343i0(this.motionFrameOfReferencePlacement);
            }
        }

        /* JADX INFO: renamed from: i */
        public static /* synthetic */ void m19798i(PlacementScope placementScope, Placeable placeable, int i3, int i4, float f3, int i5, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: place");
            }
            if ((i5 & 4) != 0) {
                f3 = 0.0f;
            }
            placementScope.m19808h(placeable, i3, i4, f3);
        }

        /* JADX INFO: renamed from: k */
        public static /* synthetic */ void m19799k(PlacementScope placementScope, Placeable placeable, long j3, float f3, int i3, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: place-70tqf50");
            }
            if ((i3 & 2) != 0) {
                f3 = 0.0f;
            }
            placementScope.m19809j(placeable, j3, f3);
        }

        /* JADX INFO: renamed from: m */
        public static /* synthetic */ void m19800m(PlacementScope placementScope, Placeable placeable, int i3, int i4, float f3, int i5, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelative");
            }
            if ((i5 & 4) != 0) {
                f3 = 0.0f;
            }
            placementScope.m19810l(placeable, i3, i4, f3);
        }

        /* JADX INFO: renamed from: o */
        public static /* synthetic */ void m19801o(PlacementScope placementScope, Placeable placeable, long j3, float f3, int i3, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelative-70tqf50");
            }
            if ((i3 & 2) != 0) {
                f3 = 0.0f;
            }
            placementScope.m19811n(placeable, j3, f3);
        }

        /* JADX INFO: renamed from: q */
        public static /* synthetic */ void m19802q(PlacementScope placementScope, Placeable placeable, int i3, int i4, float f3, Function1 function1, int i5, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelativeWithLayer");
            }
            float f4 = (i5 & 4) != 0 ? 0.0f : f3;
            if ((i5 & 8) != 0) {
                function1 = PlaceableKt.f28170a;
            }
            placementScope.m19812p(placeable, i3, i4, f4, function1);
        }

        /* JADX INFO: renamed from: t */
        public static /* synthetic */ void m19803t(PlacementScope placementScope, Placeable placeable, long j3, float f3, Function1 function1, int i3, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelativeWithLayer-aW-9-wM");
            }
            float f4 = (i3 & 2) != 0 ? 0.0f : f3;
            if ((i3 & 4) != 0) {
                function1 = PlaceableKt.f28170a;
            }
            placementScope.m19813r(placeable, j3, f4, function1);
        }

        /* JADX INFO: renamed from: u */
        public static /* synthetic */ void m19804u(PlacementScope placementScope, Placeable placeable, long j3, GraphicsLayer graphicsLayer, float f3, int i3, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelativeWithLayer-aW-9-wM");
            }
            placementScope.m19814s(placeable, j3, graphicsLayer, (i3 & 4) != 0 ? 0.0f : f3);
        }

        /* JADX INFO: renamed from: w */
        public static /* synthetic */ void m19805w(PlacementScope placementScope, Placeable placeable, int i3, int i4, float f3, Function1 function1, int i5, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeWithLayer");
            }
            float f4 = (i5 & 4) != 0 ? 0.0f : f3;
            if ((i5 & 8) != 0) {
                function1 = PlaceableKt.f28170a;
            }
            placementScope.m19815v(placeable, i3, i4, f4, function1);
        }

        /* JADX INFO: renamed from: z */
        public static /* synthetic */ void m19806z(PlacementScope placementScope, Placeable placeable, long j3, float f3, Function1 function1, int i3, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeWithLayer-aW-9-wM");
            }
            float f4 = (i3 & 2) != 0 ? 0.0f : f3;
            if ((i3 & 4) != 0) {
                function1 = PlaceableKt.f28170a;
            }
            placementScope.m19816x(placeable, j3, f4, function1);
        }

        /* JADX INFO: renamed from: B */
        public final void m19807B(Function1 block) {
            this.motionFrameOfReferencePlacement = true;
            block.invoke(this);
            this.motionFrameOfReferencePlacement = false;
        }

        /* JADX INFO: renamed from: d */
        public LayoutCoordinates mo19742d() {
            return null;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: e */
        public abstract LayoutDirection getParentLayoutDirection();

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: f */
        public abstract int getParentWidth();

        /* JADX INFO: renamed from: h */
        public final void m19808h(Placeable placeable, int i3, int i4, float f3) {
            long jM23610a = IntOffsetKt.m23610a(i3, i4);
            m19797g(placeable);
            placeable.mo19639K0(IntOffset.m23605l(jM23610a, placeable.apparentToRealOffset), f3, null);
        }

        /* JADX INFO: renamed from: j */
        public final void m19809j(Placeable placeable, long j3, float f3) {
            m19797g(placeable);
            placeable.mo19639K0(IntOffset.m23605l(j3, placeable.apparentToRealOffset), f3, null);
        }

        /* JADX INFO: renamed from: l */
        public final void m19810l(Placeable placeable, int i3, int i4, float f3) {
            long jM23610a = IntOffsetKt.m23610a(i3, i4);
            if (getParentLayoutDirection() == LayoutDirection.Ltr || getParentWidth() == 0) {
                m19797g(placeable);
                placeable.mo19639K0(IntOffset.m23605l(jM23610a, placeable.apparentToRealOffset), f3, null);
            } else {
                long jM23610a2 = IntOffsetKt.m23610a((getParentWidth() - placeable.getWidth()) - IntOffset.m23601h(jM23610a), IntOffset.m23602i(jM23610a));
                m19797g(placeable);
                placeable.mo19639K0(IntOffset.m23605l(jM23610a2, placeable.apparentToRealOffset), f3, null);
            }
        }

        /* JADX INFO: renamed from: n */
        public final void m19811n(Placeable placeable, long j3, float f3) {
            if (getParentLayoutDirection() == LayoutDirection.Ltr || getParentWidth() == 0) {
                m19797g(placeable);
                placeable.mo19639K0(IntOffset.m23605l(j3, placeable.apparentToRealOffset), f3, null);
            } else {
                long jM23610a = IntOffsetKt.m23610a((getParentWidth() - placeable.getWidth()) - IntOffset.m23601h(j3), IntOffset.m23602i(j3));
                m19797g(placeable);
                placeable.mo19639K0(IntOffset.m23605l(jM23610a, placeable.apparentToRealOffset), f3, null);
            }
        }

        /* JADX INFO: renamed from: p */
        public final void m19812p(Placeable placeable, int i3, int i4, float f3, Function1 function1) {
            long jM23610a = IntOffsetKt.m23610a(i3, i4);
            if (getParentLayoutDirection() == LayoutDirection.Ltr || getParentWidth() == 0) {
                m19797g(placeable);
                placeable.mo19639K0(IntOffset.m23605l(jM23610a, placeable.apparentToRealOffset), f3, function1);
            } else {
                long jM23610a2 = IntOffsetKt.m23610a((getParentWidth() - placeable.getWidth()) - IntOffset.m23601h(jM23610a), IntOffset.m23602i(jM23610a));
                m19797g(placeable);
                placeable.mo19639K0(IntOffset.m23605l(jM23610a2, placeable.apparentToRealOffset), f3, function1);
            }
        }

        /* JADX INFO: renamed from: r */
        public final void m19813r(Placeable placeable, long j3, float f3, Function1 function1) {
            if (getParentLayoutDirection() == LayoutDirection.Ltr || getParentWidth() == 0) {
                m19797g(placeable);
                placeable.mo19639K0(IntOffset.m23605l(j3, placeable.apparentToRealOffset), f3, function1);
            } else {
                long jM23610a = IntOffsetKt.m23610a((getParentWidth() - placeable.getWidth()) - IntOffset.m23601h(j3), IntOffset.m23602i(j3));
                m19797g(placeable);
                placeable.mo19639K0(IntOffset.m23605l(jM23610a, placeable.apparentToRealOffset), f3, function1);
            }
        }

        /* JADX INFO: renamed from: s */
        public final void m19814s(Placeable placeable, long j3, GraphicsLayer graphicsLayer, float f3) {
            if (getParentLayoutDirection() == LayoutDirection.Ltr || getParentWidth() == 0) {
                m19797g(placeable);
                placeable.mo19784I0(IntOffset.m23605l(j3, placeable.apparentToRealOffset), f3, graphicsLayer);
            } else {
                long jM23610a = IntOffsetKt.m23610a((getParentWidth() - placeable.getWidth()) - IntOffset.m23601h(j3), IntOffset.m23602i(j3));
                m19797g(placeable);
                placeable.mo19784I0(IntOffset.m23605l(jM23610a, placeable.apparentToRealOffset), f3, graphicsLayer);
            }
        }

        /* JADX INFO: renamed from: v */
        public final void m19815v(Placeable placeable, int i3, int i4, float f3, Function1 function1) {
            long jM23610a = IntOffsetKt.m23610a(i3, i4);
            m19797g(placeable);
            placeable.mo19639K0(IntOffset.m23605l(jM23610a, placeable.apparentToRealOffset), f3, function1);
        }

        /* JADX INFO: renamed from: x */
        public final void m19816x(Placeable placeable, long j3, float f3, Function1 function1) {
            m19797g(placeable);
            placeable.mo19639K0(IntOffset.m23605l(j3, placeable.apparentToRealOffset), f3, function1);
        }

        /* JADX INFO: renamed from: y */
        public final void m19817y(Placeable placeable, long j3, GraphicsLayer graphicsLayer, float f3) {
            m19797g(placeable);
            placeable.mo19784I0(IntOffset.m23605l(j3, placeable.apparentToRealOffset), f3, graphicsLayer);
        }
    }

    /* JADX INFO: renamed from: H0 */
    private final void m19779H0() {
        this.width = RangesKt.m151912m(IntSize.m23637g(this.measuredSize), Constraints.m23520n(this.measurementConstraints), Constraints.m23518l(this.measurementConstraints));
        this.height = RangesKt.m151912m(IntSize.m23636f(this.measuredSize), Constraints.m23519m(this.measurementConstraints), Constraints.m23517k(this.measurementConstraints));
        this.apparentToRealOffset = IntOffsetKt.m23610a((this.width - IntSize.m23637g(this.measuredSize)) / 2, (this.height - IntSize.m23636f(this.measuredSize)) / 2);
    }

    /* JADX INFO: renamed from: D0, reason: from getter */
    public final int getWidth() {
        return this.width;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: I0 */
    public void mo19784I0(long position, float zIndex, GraphicsLayer layer) {
        mo19639K0(position, zIndex, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: K0 */
    public abstract void mo19639K0(long position, float zIndex, Function1 layerBlock);

    /* JADX INFO: renamed from: L0 */
    protected final void m19785L0(long j3) {
        if (IntSize.m23635e(this.measuredSize, j3)) {
            return;
        }
        this.measuredSize = j3;
        m19779H0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: M0 */
    public final void m19786M0(long j3) {
        if (Constraints.m23512f(this.measurementConstraints, j3)) {
            return;
        }
        this.measurementConstraints = j3;
        m19779H0();
    }

    /* JADX INFO: renamed from: s0, reason: from getter */
    protected final long getApparentToRealOffset() {
        return this.apparentToRealOffset;
    }

    /* JADX INFO: renamed from: t0, reason: from getter */
    public final int getHeight() {
        return this.height;
    }

    /* JADX INFO: renamed from: u0 */
    public int mo19789u0() {
        return IntSize.m23636f(this.measuredSize);
    }

    /* JADX INFO: renamed from: v */
    public /* synthetic */ Object mo19638v() {
        return AbstractC1628f.m19873a(this);
    }

    /* JADX INFO: renamed from: w0, reason: from getter */
    protected final long getMeasuredSize() {
        return this.measuredSize;
    }

    /* JADX INFO: renamed from: x0 */
    public int mo19791x0() {
        return IntSize.m23637g(this.measuredSize);
    }

    /* JADX INFO: renamed from: y0, reason: from getter */
    protected final long getMeasurementConstraints() {
        return this.measurementConstraints;
    }
}
