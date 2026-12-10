package androidx.compose.animation;

import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.graphics.ClipOp;
import androidx.compose.p005ui.graphics.Path;
import androidx.compose.p005ui.graphics.drawscope.DrawContext;
import androidx.compose.p005ui.graphics.drawscope.DrawScope;
import androidx.compose.p005ui.graphics.layer.GraphicsLayer;
import androidx.compose.p005ui.graphics.layer.GraphicsLayerKt;
import androidx.compose.p005ui.layout.LayoutCoordinates;
import androidx.compose.p005ui.unit.IntSizeKt;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.RememberObserver;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002BG\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\t\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u001a\u001a\u00020\u0019ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001e\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001f\u0010\u001dR+\u0010\u0011\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u00108V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R+\u0010\r\u001a\u00020\t2\u0006\u0010 \u001a\u00020\t8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001f\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R+\u0010\u0004\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u00038F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001e\u0010&\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R+\u0010\u0006\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001a\u0010&\u001a\u0004\b/\u00100\"\u0004\b1\u00102R+\u0010\b\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u00078F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b/\u0010&\u001a\u0004\b3\u00104\"\u0004\b5\u00106R+\u0010\n\u001a\u00020\t2\u0006\u0010 \u001a\u00020\t8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b7\u0010&\u001a\u0004\b8\u0010(\"\u0004\b9\u0010*R+\u0010\f\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u000b8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b:\u0010&\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u000e8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b?\u0010&\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR$\u0010I\u001a\u0004\u0018\u00010D8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b;\u0010E\u001a\u0004\b7\u0010F\"\u0004\bG\u0010HR*\u0010R\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010K0J8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR$\u0010W\u001a\u0004\u0018\u00010\u00008\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b3\u0010S\u001a\u0004\bL\u0010T\"\u0004\bU\u0010VR/\u0010\\\u001a\u0004\u0018\u00010X2\b\u0010 \u001a\u0004\u0018\u00010X8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b'\u0010&\u001a\u0004\b:\u0010Y\"\u0004\bZ\u0010[R\u0014\u0010^\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b]\u0010(R\u0017\u0010`\u001a\u00020_8Fø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\u001a\u0004\b?\u0010\u001bR\u0014\u0010b\u001a\u00020\t8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\ba\u0010(R\u0011\u0010d\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\bc\u0010(\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006e"}, m150671d2 = {"Landroidx/compose/animation/SharedElementInternalState;", "Landroidx/compose/animation/LayerRenderer;", "Landroidx/compose/runtime/RememberObserver;", "Landroidx/compose/animation/SharedElement;", "sharedElement", "Landroidx/compose/animation/BoundsAnimation;", "boundsAnimation", "Landroidx/compose/animation/SharedTransitionScope$PlaceHolderSize;", "placeHolderSize", "", "renderOnlyWhenVisible", "Landroidx/compose/animation/SharedTransitionScope$OverlayClip;", "overlayClip", "renderInOverlayDuringTransition", "Landroidx/compose/animation/SharedTransitionScope$SharedContentState;", "userState", "", "zIndex", "<init>", "(Landroidx/compose/animation/SharedElement;Landroidx/compose/animation/BoundsAnimation;Landroidx/compose/animation/SharedTransitionScope$PlaceHolderSize;ZLandroidx/compose/animation/SharedTransitionScope$OverlayClip;ZLandroidx/compose/animation/SharedTransitionScope$SharedContentState;F)V", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "drawScope", "", "e", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;)V", "Landroidx/compose/ui/geometry/Offset;", "f", "()J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "c", "<set-?>", "Landroidx/compose/runtime/MutableFloatState;", "a", "()F", "F", "(F)V", "Landroidx/compose/runtime/MutableState;", C13832nb.f102296q, "()Z", "B", "(Z)V", TtmlNode.TAG_P, "()Landroidx/compose/animation/SharedElement;", "D", "(Landroidx/compose/animation/SharedElement;)V", "g", "()Landroidx/compose/animation/BoundsAnimation;", "u", "(Landroidx/compose/animation/BoundsAnimation;)V", "m", "()Landroidx/compose/animation/SharedTransitionScope$PlaceHolderSize;", "A", "(Landroidx/compose/animation/SharedTransitionScope$PlaceHolderSize;)V", "h", "o", "C", "i", CampaignEx.JSON_KEY_AD_K, "()Landroidx/compose/animation/SharedTransitionScope$OverlayClip;", "y", "(Landroidx/compose/animation/SharedTransitionScope$OverlayClip;)V", "j", "t", "()Landroidx/compose/animation/SharedTransitionScope$SharedContentState;", "E", "(Landroidx/compose/animation/SharedTransitionScope$SharedContentState;)V", "Landroidx/compose/ui/graphics/Path;", "Landroidx/compose/ui/graphics/Path;", "()Landroidx/compose/ui/graphics/Path;", "v", "(Landroidx/compose/ui/graphics/Path;)V", "clipPathInOverlay", "Lkotlin/Function0;", "Landroidx/compose/ui/layout/LayoutCoordinates;", "l", "Lkotlin/jvm/functions/Function0;", "getLookaheadCoords", "()Lkotlin/jvm/functions/Function0;", "x", "(Lkotlin/jvm/functions/Function0;)V", "lookaheadCoords", "Landroidx/compose/animation/SharedElementInternalState;", "()Landroidx/compose/animation/SharedElementInternalState;", "z", "(Landroidx/compose/animation/SharedElementInternalState;)V", "parentState", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "()Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "w", "(Landroidx/compose/ui/graphics/layer/GraphicsLayer;)V", "layer", CampaignEx.JSON_KEY_AD_Q, "shouldRenderBasedOnTarget", "Landroidx/compose/ui/geometry/Size;", "nonNullLookaheadSize", "r", "shouldRenderInOverlay", "s", "shouldRenderInPlace", "animation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SharedElementInternalState implements LayerRenderer, RememberObserver {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final MutableFloatState zIndex;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final MutableState renderInOverlayDuringTransition;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final MutableState sharedElement;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final MutableState boundsAnimation;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final MutableState placeHolderSize;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final MutableState renderOnlyWhenVisible;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final MutableState overlayClip;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final MutableState userState;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private Path clipPathInOverlay;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private SharedElementInternalState parentState;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private Function0 lookaheadCoords = new Function0() { // from class: androidx.compose.animation.SharedElementInternalState$lookaheadCoords$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Void invoke() {
            return null;
        }
    };

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final MutableState layer = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);

    public SharedElementInternalState(SharedElement sharedElement, BoundsAnimation boundsAnimation, SharedTransitionScope.PlaceHolderSize placeHolderSize, boolean z2, SharedTransitionScope.OverlayClip overlayClip, boolean z3, SharedTransitionScope.SharedContentState sharedContentState, float f3) {
        this.zIndex = PrimitiveSnapshotStateKt.m15370a(f3);
        this.renderInOverlayDuringTransition = SnapshotStateKt__SnapshotStateKt.m15856e(Boolean.valueOf(z3), null, 2, null);
        this.sharedElement = SnapshotStateKt__SnapshotStateKt.m15856e(sharedElement, null, 2, null);
        this.boundsAnimation = SnapshotStateKt__SnapshotStateKt.m15856e(boundsAnimation, null, 2, null);
        this.placeHolderSize = SnapshotStateKt__SnapshotStateKt.m15856e(placeHolderSize, null, 2, null);
        this.renderOnlyWhenVisible = SnapshotStateKt__SnapshotStateKt.m15856e(Boolean.valueOf(z2), null, 2, null);
        this.overlayClip = SnapshotStateKt__SnapshotStateKt.m15856e(overlayClip, null, 2, null);
        this.userState = SnapshotStateKt__SnapshotStateKt.m15856e(sharedContentState, null, 2, null);
    }

    /* JADX INFO: renamed from: q */
    private final boolean m3043q() {
        return Intrinsics.m151739e(m3063p().getTargetBoundsProvider(), this) || !m3062o();
    }

    /* JADX INFO: renamed from: A */
    public final void m3044A(SharedTransitionScope.PlaceHolderSize placeHolderSize) {
        this.placeHolderSize.setValue(placeHolderSize);
    }

    /* JADX INFO: renamed from: B */
    public final void m3045B(boolean z2) {
        this.renderInOverlayDuringTransition.setValue(Boolean.valueOf(z2));
    }

    /* JADX INFO: renamed from: C */
    public final void m3046C(boolean z2) {
        this.renderOnlyWhenVisible.setValue(Boolean.valueOf(z2));
    }

    /* JADX INFO: renamed from: D */
    public final void m3047D(SharedElement sharedElement) {
        this.sharedElement.setValue(sharedElement);
    }

    /* JADX INFO: renamed from: E */
    public final void m3048E(SharedTransitionScope.SharedContentState sharedContentState) {
        this.userState.setValue(sharedContentState);
    }

    /* JADX INFO: renamed from: F */
    public void m3049F(float f3) {
        this.zIndex.mo15325o(f3);
    }

    @Override // androidx.compose.animation.LayerRenderer
    /* JADX INFO: renamed from: a */
    public float mo2953a() {
        return this.zIndex.mo15227c();
    }

    @Override // androidx.compose.runtime.RememberObserver
    /* JADX INFO: renamed from: b */
    public void mo3050b() {
        m3063p().getScope().m3097j(this);
        m3063p().m3041t();
    }

    @Override // androidx.compose.runtime.RememberObserver
    /* JADX INFO: renamed from: c */
    public void mo3051c() {
    }

    @Override // androidx.compose.runtime.RememberObserver
    /* JADX INFO: renamed from: d */
    public void mo3052d() {
        m3063p().getScope().m3098k(this);
        m3063p().m3041t();
    }

    @Override // androidx.compose.animation.LayerRenderer
    /* JADX INFO: renamed from: e */
    public void mo2954e(DrawScope drawScope) {
        GraphicsLayer graphicsLayerM3056i = m3056i();
        if (graphicsLayerM3056i != null && m3064r()) {
            if (m3063p().m3028c() == null) {
                throw new IllegalArgumentException("Error: current bounds not set yet.");
            }
            Rect rectM3028c = m3063p().m3028c();
            Unit unit = null;
            Offset offsetM17453d = rectM3028c != null ? Offset.m17453d(rectM3028c.m17501t()) : null;
            Intrinsics.m151741g(offsetM17453d);
            long packedValue = offsetM17453d.getPackedValue();
            float fM17462m = Offset.m17462m(packedValue);
            float fM17463n = Offset.m17463n(packedValue);
            Path path = this.clipPathInOverlay;
            if (path != null) {
                int iM17814b = ClipOp.INSTANCE.m17814b();
                DrawContext drawContextMo18410C0 = drawScope.getDrawContext();
                long jMo18439b = drawContextMo18410C0.mo18439b();
                drawContextMo18410C0.mo18442e().mo17556e();
                try {
                    drawContextMo18410C0.getTransform().mo18452d(path, iM17814b);
                    drawScope.getDrawContext().getTransform().mo18450b(fM17462m, fM17463n);
                    try {
                        GraphicsLayerKt.m18643a(drawScope, graphicsLayerM3056i);
                        drawScope.getDrawContext().getTransform().mo18450b(-fM17462m, -fM17463n);
                        drawContextMo18410C0.mo18442e().mo17567p();
                        drawContextMo18410C0.mo18443f(jMo18439b);
                        unit = Unit.f175455a;
                    } catch (Throwable th) {
                        drawScope.getDrawContext().getTransform().mo18450b(-fM17462m, -fM17463n);
                        throw th;
                    }
                } catch (Throwable th2) {
                    drawContextMo18410C0.mo18442e().mo17567p();
                    drawContextMo18410C0.mo18443f(jMo18439b);
                    throw th2;
                }
            }
            if (unit == null) {
                drawScope.getDrawContext().getTransform().mo18450b(fM17462m, fM17463n);
                try {
                    GraphicsLayerKt.m18643a(drawScope, graphicsLayerM3056i);
                } finally {
                    drawScope.getDrawContext().getTransform().mo18450b(-fM17462m, -fM17463n);
                }
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final long m3053f() {
        Object objInvoke = this.lookaheadCoords.invoke();
        if (objInvoke == null) {
            throw new IllegalArgumentException("Error: lookahead coordinates is null.");
        }
        return m3063p().getScope().m3093f().mo19645K((LayoutCoordinates) objInvoke, Offset.INSTANCE.m17474c());
    }

    /* JADX INFO: renamed from: g */
    public final BoundsAnimation m3054g() {
        return (BoundsAnimation) this.boundsAnimation.getValue();
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final Path getClipPathInOverlay() {
        return this.clipPathInOverlay;
    }

    /* JADX INFO: renamed from: i */
    public final GraphicsLayer m3056i() {
        return (GraphicsLayer) this.layer.getValue();
    }

    /* JADX INFO: renamed from: j */
    public final long m3057j() {
        Object objInvoke = this.lookaheadCoords.invoke();
        if (objInvoke != null) {
            return IntSizeKt.m23646e(((LayoutCoordinates) objInvoke).mo19651a());
        }
        throw new IllegalArgumentException(("Error: lookahead coordinates is null for " + m3063p().getKey() + '.').toString());
    }

    /* JADX INFO: renamed from: k */
    public final SharedTransitionScope.OverlayClip m3058k() {
        return (SharedTransitionScope.OverlayClip) this.overlayClip.getValue();
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public SharedElementInternalState getParentState() {
        return this.parentState;
    }

    /* JADX INFO: renamed from: m */
    public final SharedTransitionScope.PlaceHolderSize m3060m() {
        return (SharedTransitionScope.PlaceHolderSize) this.placeHolderSize.getValue();
    }

    /* JADX INFO: renamed from: n */
    public final boolean m3061n() {
        return ((Boolean) this.renderInOverlayDuringTransition.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: o */
    public final boolean m3062o() {
        return ((Boolean) this.renderOnlyWhenVisible.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: p */
    public final SharedElement m3063p() {
        return (SharedElement) this.sharedElement.getValue();
    }

    /* JADX INFO: renamed from: r */
    public final boolean m3064r() {
        return m3043q() && m3063p().m3029d() && m3061n();
    }

    /* JADX INFO: renamed from: s */
    public final boolean m3065s() {
        return !m3063p().m3029d() || (!m3064r() && m3043q());
    }

    /* JADX INFO: renamed from: t */
    public final SharedTransitionScope.SharedContentState m3066t() {
        return (SharedTransitionScope.SharedContentState) this.userState.getValue();
    }

    /* JADX INFO: renamed from: u */
    public final void m3067u(BoundsAnimation boundsAnimation) {
        this.boundsAnimation.setValue(boundsAnimation);
    }

    /* JADX INFO: renamed from: v */
    public final void m3068v(Path path) {
        this.clipPathInOverlay = path;
    }

    /* JADX INFO: renamed from: w */
    public final void m3069w(GraphicsLayer graphicsLayer) {
        this.layer.setValue(graphicsLayer);
    }

    /* JADX INFO: renamed from: x */
    public final void m3070x(Function0 function0) {
        this.lookaheadCoords = function0;
    }

    /* JADX INFO: renamed from: y */
    public final void m3071y(SharedTransitionScope.OverlayClip overlayClip) {
        this.overlayClip.setValue(overlayClip);
    }

    /* JADX INFO: renamed from: z */
    public void m3072z(SharedElementInternalState sharedElementInternalState) {
        this.parentState = sharedElementInternalState;
    }
}
