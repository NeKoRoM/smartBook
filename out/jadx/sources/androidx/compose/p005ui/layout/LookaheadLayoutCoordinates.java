package androidx.compose.p005ui.layout;

import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.internal.InlineClassHelperKt;
import androidx.compose.p005ui.node.LookaheadDelegate;
import androidx.compose.p005ui.node.NodeCoordinator;
import androidx.compose.p005ui.unit.IntOffset;
import androidx.compose.p005ui.unit.IntOffsetKt;
import androidx.compose.p005ui.unit.IntSizeKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0016ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\tJ\u001a\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0016ø\u0001\u0000¢\u0006\u0004\b\r\u0010\tJ\u001a\u0010\u000e\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0016ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\tJ\"\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u0006H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J*\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\"\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u001bH\u0016ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010 \u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016ø\u0001\u0000¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010(\u001a\u00020\u00068BX\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0011\u0010+\u001a\u00020)8F¢\u0006\u0006\u001a\u0004\b\"\u0010*R\u001a\u0010.\u001a\u00020,8VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b-\u0010'R\u0016\u00101\u001a\u0004\u0018\u00010\u00018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b/\u00100R\u0016\u00103\u001a\u0004\u0018\u00010\u00018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b2\u00100R\u0014\u00106\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u00105\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00067"}, m150671d2 = {"Landroidx/compose/ui/layout/LookaheadLayoutCoordinates;", "Landroidx/compose/ui/layout/LayoutCoordinates;", "Landroidx/compose/ui/node/LookaheadDelegate;", "lookaheadDelegate", "<init>", "(Landroidx/compose/ui/node/LookaheadDelegate;)V", "Landroidx/compose/ui/geometry/Offset;", "relativeToScreen", "m", "(J)J", "relativeToWindow", "Q", "relativeToLocal", "x", "C", "sourceCoordinates", "relativeToSource", "K", "(Landroidx/compose/ui/layout/LayoutCoordinates;J)J", "", "includeMotionFrameOfReference", "t", "(Landroidx/compose/ui/layout/LayoutCoordinates;JZ)J", "clipBounds", "Landroidx/compose/ui/geometry/Rect;", "y", "(Landroidx/compose/ui/layout/LayoutCoordinates;Z)Landroidx/compose/ui/geometry/Rect;", "Landroidx/compose/ui/graphics/Matrix;", "matrix", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "(Landroidx/compose/ui/layout/LayoutCoordinates;[F)V", "Z", "([F)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/ui/node/LookaheadDelegate;", "getLookaheadDelegate", "()Landroidx/compose/ui/node/LookaheadDelegate;", "c", "()J", "lookaheadOffset", "Landroidx/compose/ui/node/NodeCoordinator;", "()Landroidx/compose/ui/node/NodeCoordinator;", "coordinator", "Landroidx/compose/ui/unit/IntSize;", "a", "size", "B", "()Landroidx/compose/ui/layout/LayoutCoordinates;", "parentLayoutCoordinates", "M", "parentCoordinates", "P", "()Z", "isAttached", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class LookaheadLayoutCoordinates implements LayoutCoordinates {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final LookaheadDelegate lookaheadDelegate;

    public LookaheadLayoutCoordinates(LookaheadDelegate lookaheadDelegate) {
        this.lookaheadDelegate = lookaheadDelegate;
    }

    /* JADX INFO: renamed from: c */
    private final long m19745c() {
        LookaheadDelegate lookaheadDelegateM19747a = LookaheadLayoutCoordinatesKt.m19747a(this.lookaheadDelegate);
        LayoutCoordinates layoutCoordinatesMo20407Z0 = lookaheadDelegateM19747a.mo20407Z0();
        Offset.Companion companion = Offset.INSTANCE;
        return Offset.m17466q(mo19645K(layoutCoordinatesMo20407Z0, companion.m17474c()), m19746b().mo19645K(lookaheadDelegateM19747a.getCoordinator(), companion.m17474c()));
    }

    @Override // androidx.compose.p005ui.layout.LayoutCoordinates
    /* JADX INFO: renamed from: B */
    public LayoutCoordinates mo19643B() {
        LookaheadDelegate lookaheadDelegate;
        if (!mo19647P()) {
            InlineClassHelperKt.m19569b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        NodeCoordinator wrappedBy = m19746b().getLayoutNode().m20220n0().getWrappedBy();
        if (wrappedBy == null || (lookaheadDelegate = wrappedBy.getLookaheadDelegate()) == null) {
            return null;
        }
        return lookaheadDelegate.mo20407Z0();
    }

    @Override // androidx.compose.p005ui.layout.LayoutCoordinates
    /* JADX INFO: renamed from: C */
    public long mo19644C(long relativeToLocal) {
        return m19746b().mo19644C(Offset.m17467r(relativeToLocal, m19745c()));
    }

    @Override // androidx.compose.p005ui.layout.LayoutCoordinates
    /* JADX INFO: renamed from: K */
    public long mo19645K(LayoutCoordinates sourceCoordinates, long relativeToSource) {
        return mo19653t(sourceCoordinates, relativeToSource, true);
    }

    @Override // androidx.compose.p005ui.layout.LayoutCoordinates
    /* JADX INFO: renamed from: M */
    public LayoutCoordinates mo19646M() {
        LookaheadDelegate lookaheadDelegate;
        if (!mo19647P()) {
            InlineClassHelperKt.m19569b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        NodeCoordinator wrappedBy = m19746b().getWrappedBy();
        if (wrappedBy == null || (lookaheadDelegate = wrappedBy.getLookaheadDelegate()) == null) {
            return null;
        }
        return lookaheadDelegate.mo20407Z0();
    }

    @Override // androidx.compose.p005ui.layout.LayoutCoordinates
    /* JADX INFO: renamed from: P */
    public boolean mo19647P() {
        return m19746b().mo19647P();
    }

    @Override // androidx.compose.p005ui.layout.LayoutCoordinates
    /* JADX INFO: renamed from: Q */
    public long mo19648Q(long relativeToWindow) {
        return Offset.m17467r(m19746b().mo19648Q(relativeToWindow), m19745c());
    }

    @Override // androidx.compose.p005ui.layout.LayoutCoordinates
    /* JADX INFO: renamed from: T */
    public void mo19649T(LayoutCoordinates sourceCoordinates, float[] matrix) {
        m19746b().mo19649T(sourceCoordinates, matrix);
    }

    @Override // androidx.compose.p005ui.layout.LayoutCoordinates
    /* JADX INFO: renamed from: Z */
    public void mo19650Z(float[] matrix) {
        m19746b().mo19650Z(matrix);
    }

    @Override // androidx.compose.p005ui.layout.LayoutCoordinates
    /* JADX INFO: renamed from: a */
    public long mo19651a() {
        LookaheadDelegate lookaheadDelegate = this.lookaheadDelegate;
        return IntSizeKt.m23642a(lookaheadDelegate.getWidth(), lookaheadDelegate.getHeight());
    }

    /* JADX INFO: renamed from: b */
    public final NodeCoordinator m19746b() {
        return this.lookaheadDelegate.getCoordinator();
    }

    @Override // androidx.compose.p005ui.layout.LayoutCoordinates
    /* JADX INFO: renamed from: m */
    public long mo19652m(long relativeToScreen) {
        return Offset.m17467r(m19746b().mo19652m(relativeToScreen), m19745c());
    }

    @Override // androidx.compose.p005ui.layout.LayoutCoordinates
    /* JADX INFO: renamed from: t */
    public long mo19653t(LayoutCoordinates sourceCoordinates, long relativeToSource, boolean includeMotionFrameOfReference) {
        if (!(sourceCoordinates instanceof LookaheadLayoutCoordinates)) {
            LookaheadDelegate lookaheadDelegateM19747a = LookaheadLayoutCoordinatesKt.m19747a(this.lookaheadDelegate);
            return Offset.m17467r(mo19653t(lookaheadDelegateM19747a.getLookaheadLayoutCoordinates(), relativeToSource, includeMotionFrameOfReference), lookaheadDelegateM19747a.getCoordinator().mo20407Z0().mo19653t(sourceCoordinates, Offset.INSTANCE.m17474c(), includeMotionFrameOfReference));
        }
        LookaheadDelegate lookaheadDelegate = ((LookaheadLayoutCoordinates) sourceCoordinates).lookaheadDelegate;
        lookaheadDelegate.getCoordinator().m20582G2();
        LookaheadDelegate lookaheadDelegate2 = m19746b().m20604e2(lookaheadDelegate.getCoordinator()).getLookaheadDelegate();
        if (lookaheadDelegate2 != null) {
            long jM23604k = IntOffset.m23604k(IntOffset.m23605l(lookaheadDelegate.m20433U1(lookaheadDelegate2, !includeMotionFrameOfReference), IntOffsetKt.m23613d(relativeToSource)), this.lookaheadDelegate.m20433U1(lookaheadDelegate2, !includeMotionFrameOfReference));
            return OffsetKt.m17475a(IntOffset.m23601h(jM23604k), IntOffset.m23602i(jM23604k));
        }
        LookaheadDelegate lookaheadDelegateM19747a2 = LookaheadLayoutCoordinatesKt.m19747a(lookaheadDelegate);
        long jM23605l = IntOffset.m23605l(IntOffset.m23605l(lookaheadDelegate.m20433U1(lookaheadDelegateM19747a2, !includeMotionFrameOfReference), lookaheadDelegateM19747a2.getCom.ironsource.v8.h.L java.lang.String()), IntOffsetKt.m23613d(relativeToSource));
        LookaheadDelegate lookaheadDelegateM19747a3 = LookaheadLayoutCoordinatesKt.m19747a(this.lookaheadDelegate);
        long jM23604k2 = IntOffset.m23604k(jM23605l, IntOffset.m23605l(this.lookaheadDelegate.m20433U1(lookaheadDelegateM19747a3, !includeMotionFrameOfReference), lookaheadDelegateM19747a3.getCom.ironsource.v8.h.L java.lang.String()));
        long jM17475a = OffsetKt.m17475a(IntOffset.m23601h(jM23604k2), IntOffset.m23602i(jM23604k2));
        NodeCoordinator wrappedBy = lookaheadDelegateM19747a3.getCoordinator().getWrappedBy();
        Intrinsics.m151741g(wrappedBy);
        NodeCoordinator wrappedBy2 = lookaheadDelegateM19747a2.getCoordinator().getWrappedBy();
        Intrinsics.m151741g(wrappedBy2);
        return wrappedBy.mo19653t(wrappedBy2, jM17475a, includeMotionFrameOfReference);
    }

    @Override // androidx.compose.p005ui.layout.LayoutCoordinates
    /* JADX INFO: renamed from: x */
    public long mo19654x(long relativeToLocal) {
        return m19746b().mo19654x(Offset.m17467r(relativeToLocal, m19745c()));
    }

    @Override // androidx.compose.p005ui.layout.LayoutCoordinates
    /* JADX INFO: renamed from: y */
    public Rect mo19655y(LayoutCoordinates sourceCoordinates, boolean clipBounds) {
        return m19746b().mo19655y(sourceCoordinates, clipBounds);
    }
}
