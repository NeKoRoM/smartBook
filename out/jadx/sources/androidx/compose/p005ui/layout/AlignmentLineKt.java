package androidx.compose.p005ui.layout;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a#\u0010\u0004\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\"\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t\"\u0017\u0010\f\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000b\u0010\b\u001a\u0004\b\u000b\u0010\t¨\u0006\r"}, m150671d2 = {"Landroidx/compose/ui/layout/AlignmentLine;", "", "position1", "position2", "c", "(Landroidx/compose/ui/layout/AlignmentLine;II)I", "Landroidx/compose/ui/layout/HorizontalAlignmentLine;", "a", "Landroidx/compose/ui/layout/HorizontalAlignmentLine;", "()Landroidx/compose/ui/layout/HorizontalAlignmentLine;", "FirstBaseline", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "LastBaseline", "ui_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class AlignmentLineKt {

    /* JADX INFO: renamed from: a */
    private static final HorizontalAlignmentLine f27986a = new HorizontalAlignmentLine(AlignmentLineKt$FirstBaseline$1.f27988b);

    /* JADX INFO: renamed from: b */
    private static final HorizontalAlignmentLine f27987b = new HorizontalAlignmentLine(AlignmentLineKt$LastBaseline$1.f27989b);

    /* JADX INFO: renamed from: a */
    public static final HorizontalAlignmentLine m19572a() {
        return f27986a;
    }

    /* JADX INFO: renamed from: b */
    public static final HorizontalAlignmentLine m19573b() {
        return f27987b;
    }

    /* JADX INFO: renamed from: c */
    public static final int m19574c(AlignmentLine alignmentLine, int i3, int i4) {
        return ((Number) alignmentLine.getMerger().invoke(Integer.valueOf(i3), Integer.valueOf(i4))).intValue();
    }
}
