package androidx.compose.p005ui.geometry;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0004\u001a\"\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\"\u0010\t\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0000H\u0007ø\u0001\u0000¢\u0006\u0004\b\t\u0010\u0006\u001a\"\u0010\r\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000bH\u0007ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000f"}, m150671d2 = {"Landroidx/compose/ui/geometry/Offset;", "offset", "Landroidx/compose/ui/geometry/Size;", "size", "Landroidx/compose/ui/geometry/Rect;", "c", "(JJ)Landroidx/compose/ui/geometry/Rect;", "topLeft", "bottomRight", "a", TtmlNode.CENTER, "", "radius", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(JF)Landroidx/compose/ui/geometry/Rect;", "ui-geometry_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class RectKt {
    /* JADX INFO: renamed from: a */
    public static final Rect m17509a(long j3, long j4) {
        return new Rect(Offset.m17462m(j3), Offset.m17463n(j3), Offset.m17462m(j4), Offset.m17463n(j4));
    }

    /* JADX INFO: renamed from: b */
    public static final Rect m17510b(long j3, float f3) {
        return new Rect(Offset.m17462m(j3) - f3, Offset.m17463n(j3) - f3, Offset.m17462m(j3) + f3, Offset.m17463n(j3) + f3);
    }

    /* JADX INFO: renamed from: c */
    public static final Rect m17511c(long j3, long j4) {
        return new Rect(Offset.m17462m(j3), Offset.m17463n(j3), Offset.m17462m(j3) + Size.m17537i(j4), Offset.m17463n(j3) + Size.m17535g(j4));
    }
}
