package androidx.compose.p005ui.node;

import androidx.compose.p005ui.internal.InlineClassHelperKt;
import androidx.compose.p005ui.layout.AlignmentLine;
import androidx.compose.p005ui.layout.HorizontalAlignmentLine;
import androidx.compose.p005ui.unit.IntOffset;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m150671d2 = {"Landroidx/compose/ui/node/LookaheadCapablePlaceable;", "Landroidx/compose/ui/layout/AlignmentLine;", "alignmentLine", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/node/LookaheadCapablePlaceable;Landroidx/compose/ui/layout/AlignmentLine;)I", "ui_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class LayoutModifierNodeCoordinatorKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final int m20111b(LookaheadCapablePlaceable lookaheadCapablePlaceable, AlignmentLine alignmentLine) {
        LookaheadCapablePlaceable lookaheadCapablePlaceableMo20406Y0 = lookaheadCapablePlaceable.mo20406Y0();
        if (!(lookaheadCapablePlaceableMo20406Y0 != null)) {
            InlineClassHelperKt.m19569b("Child of " + lookaheadCapablePlaceable + " cannot be null when calculating alignment line");
        }
        if (lookaheadCapablePlaceable.mo20409g1().getF27994c().containsKey(alignmentLine)) {
            Integer num = (Integer) lookaheadCapablePlaceable.mo20409g1().getF27994c().get(alignmentLine);
            if (num != null) {
                return num.intValue();
            }
            return Integer.MIN_VALUE;
        }
        int iMo19640g0 = lookaheadCapablePlaceableMo20406Y0.mo19640g0(alignmentLine);
        if (iMo19640g0 == Integer.MIN_VALUE) {
            return Integer.MIN_VALUE;
        }
        lookaheadCapablePlaceableMo20406Y0.m20403A1(true);
        lookaheadCapablePlaceable.m20419y1(true);
        lookaheadCapablePlaceable.mo20418x1();
        lookaheadCapablePlaceableMo20406Y0.m20403A1(false);
        lookaheadCapablePlaceable.m20419y1(false);
        return iMo19640g0 + (alignmentLine instanceof HorizontalAlignmentLine ? IntOffset.m23602i(lookaheadCapablePlaceableMo20406Y0.getPosition()) : IntOffset.m23601h(lookaheadCapablePlaceableMo20406Y0.getPosition()));
    }
}
