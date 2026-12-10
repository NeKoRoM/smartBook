package androidx.compose.p005ui.scrollcapture;

import androidx.compose.p005ui.internal.InlineClassHelperKt;
import androidx.compose.p005ui.layout.LayoutCoordinates;
import androidx.compose.p005ui.layout.LayoutCoordinatesKt;
import androidx.compose.p005ui.node.NodeCoordinator;
import androidx.compose.p005ui.semantics.ScrollAxisRange;
import androidx.compose.p005ui.semantics.SemanticsActions;
import androidx.compose.p005ui.semantics.SemanticsConfigurationKt;
import androidx.compose.p005ui.semantics.SemanticsNode;
import androidx.compose.p005ui.semantics.SemanticsProperties;
import androidx.compose.p005ui.unit.IntRect;
import androidx.compose.p005ui.unit.IntRectKt;
import androidx.compose.runtime.collection.MutableVector;
import com.json.C13588if;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\u001a5\u0010\b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u0019\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00000\n*\u00020\u0000H\u0002¢\u0006\u0004\b\u000b\u0010\f\"E\u0010\u0016\u001a/\b\u0001\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\r*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015\"\u001e\u0010\u001c\u001a\u00020\u0017*\u00020\u00008BX\u0082\u0004¢\u0006\f\u0012\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u0019\"\u0018\u0010\u001e\u001a\u00020\u0017*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0019¨\u0006\u001f"}, m150671d2 = {"Landroidx/compose/ui/semantics/SemanticsNode;", "fromNode", "", "depth", "Lkotlin/Function1;", "Landroidx/compose/ui/scrollcapture/ScrollCaptureCandidate;", "", "onCandidate", "e", "(Landroidx/compose/ui/semantics/SemanticsNode;ILkotlin/jvm/functions/Function1;)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/semantics/SemanticsNode;)Ljava/util/List;", "Lkotlin/Function2;", "Landroidx/compose/ui/geometry/Offset;", "Lkotlin/ParameterName;", "name", "offset", "Lkotlin/coroutines/Continuation;", "", "c", "(Landroidx/compose/ui/semantics/SemanticsNode;)Lkotlin/jvm/functions/Function2;", "scrollCaptureScrollByAction", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/ui/semantics/SemanticsNode;)Z", "isVisible$annotations", "(Landroidx/compose/ui/semantics/SemanticsNode;)V", C13588if.f100689k, "a", "canScrollVertically", "ui_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ScrollCapture_androidKt {
    /* JADX INFO: renamed from: a */
    private static final boolean m21633a(SemanticsNode semanticsNode) {
        Function2 function2M21635c = m21635c(semanticsNode);
        ScrollAxisRange scrollAxisRange = (ScrollAxisRange) SemanticsConfigurationKt.m21744a(semanticsNode.getUnmergedConfig(), SemanticsProperties.f29582a.m21802I());
        return (function2M21635c == null || scrollAxisRange == null || ((Number) scrollAxisRange.getMaxValue().invoke()).floatValue() <= 0.0f) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    private static final List m21634b(SemanticsNode semanticsNode) {
        return semanticsNode.m21766l(false, false, false);
    }

    /* JADX INFO: renamed from: c */
    public static final Function2 m21635c(SemanticsNode semanticsNode) {
        return (Function2) SemanticsConfigurationKt.m21744a(semanticsNode.getUnmergedConfig(), SemanticsActions.f29525a.m21725u());
    }

    /* JADX INFO: renamed from: d */
    private static final boolean m21636d(SemanticsNode semanticsNode) {
        return (semanticsNode.m21778z() || semanticsNode.getUnmergedConfig().m21733d(SemanticsProperties.f29582a.m21816n())) ? false : true;
    }

    /* JADX INFO: renamed from: e */
    private static final void m21637e(SemanticsNode semanticsNode, int i3, Function1 function1) {
        MutableVector mutableVector = new MutableVector(new SemanticsNode[16], 0);
        List listM21634b = m21634b(semanticsNode);
        while (true) {
            mutableVector.m16062e(mutableVector.getSize(), listM21634b);
            while (mutableVector.m16074q()) {
                SemanticsNode semanticsNode2 = (SemanticsNode) mutableVector.m16079v(mutableVector.getSize() - 1);
                if (m21636d(semanticsNode2) && !semanticsNode2.getUnmergedConfig().m21733d(SemanticsProperties.f29582a.m21808f())) {
                    NodeCoordinator nodeCoordinatorM21761e = semanticsNode2.m21761e();
                    if (nodeCoordinatorM21761e == null) {
                        InlineClassHelperKt.m19570c("Expected semantics node to have a coordinator.");
                        throw new KotlinNothingValueException();
                    }
                    LayoutCoordinates layoutCoordinatesMo20407Z0 = nodeCoordinatorM21761e.mo20407Z0();
                    IntRect intRectM23630b = IntRectKt.m23630b(LayoutCoordinatesKt.m19658c(layoutCoordinatesMo20407Z0));
                    if (intRectM23630b.m23626m()) {
                        continue;
                    } else if (m21633a(semanticsNode2)) {
                        int i4 = i3 + 1;
                        function1.invoke(new ScrollCaptureCandidate(semanticsNode2, i4, intRectM23630b, layoutCoordinatesMo20407Z0));
                        m21637e(semanticsNode2, i4, function1);
                    } else {
                        listM21634b = m21634b(semanticsNode2);
                    }
                }
            }
            return;
        }
    }

    /* JADX INFO: renamed from: f */
    static /* synthetic */ void m21638f(SemanticsNode semanticsNode, int i3, Function1 function1, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i3 = 0;
        }
        m21637e(semanticsNode, i3, function1);
    }
}
