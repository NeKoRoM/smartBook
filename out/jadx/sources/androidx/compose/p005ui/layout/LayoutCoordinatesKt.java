package androidx.compose.p005ui.layout;

import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.node.NodeCoordinator;
import androidx.compose.p005ui.unit.IntSize;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0011\u0010\b\u001a\u00020\u0005*\u00020\u0000¢\u0006\u0004\b\b\u0010\u0007\u001a\u0011\u0010\t\u001a\u00020\u0005*\u00020\u0000¢\u0006\u0004\b\t\u0010\u0007\u001a\u0011\u0010\n\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m150671d2 = {"Landroidx/compose/ui/layout/LayoutCoordinates;", "Landroidx/compose/ui/geometry/Offset;", "e", "(Landroidx/compose/ui/layout/LayoutCoordinates;)J", "f", "Landroidx/compose/ui/geometry/Rect;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/layout/LayoutCoordinates;)Landroidx/compose/ui/geometry/Rect;", "c", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/ui/layout/LayoutCoordinates;)Landroidx/compose/ui/layout/LayoutCoordinates;", "ui_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class LayoutCoordinatesKt {
    /* JADX INFO: renamed from: a */
    public static final Rect m19656a(LayoutCoordinates layoutCoordinates) {
        Rect rectM19861a;
        LayoutCoordinates layoutCoordinatesMo19643B = layoutCoordinates.mo19643B();
        return (layoutCoordinatesMo19643B == null || (rectM19861a = AbstractC1623a.m19861a(layoutCoordinatesMo19643B, layoutCoordinates, false, 2, null)) == null) ? new Rect(0.0f, 0.0f, IntSize.m23637g(layoutCoordinates.mo19651a()), IntSize.m23636f(layoutCoordinates.mo19651a())) : rectM19861a;
    }

    /* JADX INFO: renamed from: b */
    public static final Rect m19657b(LayoutCoordinates layoutCoordinates) {
        return AbstractC1623a.m19861a(m19659d(layoutCoordinates), layoutCoordinates, false, 2, null);
    }

    /* JADX INFO: renamed from: c */
    public static final Rect m19658c(LayoutCoordinates layoutCoordinates) {
        LayoutCoordinates layoutCoordinatesM19659d = m19659d(layoutCoordinates);
        float fM23637g = IntSize.m23637g(layoutCoordinatesM19659d.mo19651a());
        float fM23636f = IntSize.m23636f(layoutCoordinatesM19659d.mo19651a());
        Rect rectM19657b = m19657b(layoutCoordinates);
        float fM17496o = rectM19657b.m17496o();
        if (fM17496o < 0.0f) {
            fM17496o = 0.0f;
        }
        if (fM17496o > fM23637g) {
            fM17496o = fM23637g;
        }
        float fM17499r = rectM19657b.m17499r();
        if (fM17499r < 0.0f) {
            fM17499r = 0.0f;
        }
        if (fM17499r > fM23636f) {
            fM17499r = fM23636f;
        }
        float fM17497p = rectM19657b.m17497p();
        if (fM17497p < 0.0f) {
            fM17497p = 0.0f;
        }
        if (fM17497p <= fM23637g) {
            fM23637g = fM17497p;
        }
        float fM17490i = rectM19657b.m17490i();
        float f3 = fM17490i >= 0.0f ? fM17490i : 0.0f;
        if (f3 <= fM23636f) {
            fM23636f = f3;
        }
        if (fM17496o == fM23637g || fM17499r == fM23636f) {
            return Rect.INSTANCE.m17508a();
        }
        long jMo19654x = layoutCoordinatesM19659d.mo19654x(OffsetKt.m17475a(fM17496o, fM17499r));
        long jMo19654x2 = layoutCoordinatesM19659d.mo19654x(OffsetKt.m17475a(fM23637g, fM17499r));
        long jMo19654x3 = layoutCoordinatesM19659d.mo19654x(OffsetKt.m17475a(fM23637g, fM23636f));
        long jMo19654x4 = layoutCoordinatesM19659d.mo19654x(OffsetKt.m17475a(fM17496o, fM23636f));
        float fM17462m = Offset.m17462m(jMo19654x);
        float fM17462m2 = Offset.m17462m(jMo19654x2);
        float fM17462m3 = Offset.m17462m(jMo19654x4);
        float fM17462m4 = Offset.m17462m(jMo19654x3);
        float fMin = Math.min(fM17462m, Math.min(fM17462m2, Math.min(fM17462m3, fM17462m4)));
        float fMax = Math.max(fM17462m, Math.max(fM17462m2, Math.max(fM17462m3, fM17462m4)));
        float fM17463n = Offset.m17463n(jMo19654x);
        float fM17463n2 = Offset.m17463n(jMo19654x2);
        float fM17463n3 = Offset.m17463n(jMo19654x4);
        float fM17463n4 = Offset.m17463n(jMo19654x3);
        return new Rect(fMin, Math.min(fM17463n, Math.min(fM17463n2, Math.min(fM17463n3, fM17463n4))), fMax, Math.max(fM17463n, Math.max(fM17463n2, Math.max(fM17463n3, fM17463n4))));
    }

    /* JADX INFO: renamed from: d */
    public static final LayoutCoordinates m19659d(LayoutCoordinates layoutCoordinates) {
        LayoutCoordinates layoutCoordinates2;
        LayoutCoordinates layoutCoordinatesMo19643B = layoutCoordinates.mo19643B();
        while (true) {
            LayoutCoordinates layoutCoordinates3 = layoutCoordinatesMo19643B;
            layoutCoordinates2 = layoutCoordinates;
            layoutCoordinates = layoutCoordinates3;
            if (layoutCoordinates == null) {
                break;
            }
            layoutCoordinatesMo19643B = layoutCoordinates.mo19643B();
        }
        NodeCoordinator nodeCoordinator = layoutCoordinates2 instanceof NodeCoordinator ? (NodeCoordinator) layoutCoordinates2 : null;
        if (nodeCoordinator == null) {
            return layoutCoordinates2;
        }
        NodeCoordinator wrappedBy = nodeCoordinator.getWrappedBy();
        while (true) {
            NodeCoordinator nodeCoordinator2 = wrappedBy;
            NodeCoordinator nodeCoordinator3 = nodeCoordinator;
            nodeCoordinator = nodeCoordinator2;
            if (nodeCoordinator == null) {
                return nodeCoordinator3;
            }
            wrappedBy = nodeCoordinator.getWrappedBy();
        }
    }

    /* JADX INFO: renamed from: e */
    public static final long m19660e(LayoutCoordinates layoutCoordinates) {
        return layoutCoordinates.mo19644C(Offset.INSTANCE.m17474c());
    }

    /* JADX INFO: renamed from: f */
    public static final long m19661f(LayoutCoordinates layoutCoordinates) {
        return layoutCoordinates.mo19654x(Offset.INSTANCE.m17474c());
    }
}
