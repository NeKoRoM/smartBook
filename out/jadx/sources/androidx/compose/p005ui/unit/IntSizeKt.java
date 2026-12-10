package androidx.compose.p005ui.unit;

import androidx.compose.p005ui.geometry.Size;
import androidx.compose.p005ui.geometry.SizeKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001f\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0016\u0010\u0007\u001a\u00020\u0006*\u00020\u0003H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0016\u0010\t\u001a\u00020\u0003*\u00020\u0006H\u0007ø\u0001\u0000¢\u0006\u0004\b\t\u0010\b\u001a\u0016\u0010\n\u001a\u00020\u0003*\u00020\u0006H\u0007ø\u0001\u0000¢\u0006\u0004\b\n\u0010\b\"\u001e\u0010\u000f\u001a\u00020\u000b*\u00020\u00038FX\u0087\u0004¢\u0006\f\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\f\u0010\b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0010"}, m150671d2 = {"", "width", "height", "Landroidx/compose/ui/unit/IntSize;", "a", "(II)J", "Landroidx/compose/ui/geometry/Size;", "e", "(J)J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "c", "Landroidx/compose/ui/unit/IntOffset;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getCenter-ozmzZPI$annotations", "(J)V", TtmlNode.CENTER, "ui-unit_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class IntSizeKt {
    /* JADX INFO: renamed from: a */
    public static final long m23642a(int i3, int i4) {
        return IntSize.m23633c((((long) i4) & 4294967295L) | (((long) i3) << 32));
    }

    /* JADX INFO: renamed from: b */
    public static final long m23643b(long j3) {
        return IntOffset.m23596c((((j3 << 32) >> 33) & 4294967295L) | ((j3 >> 33) << 32));
    }

    /* JADX INFO: renamed from: c */
    public static final long m23644c(long j3) {
        int iRound = Math.round(Size.m17537i(j3));
        return IntSize.m23633c((((long) Math.round(Size.m17535g(j3))) & 4294967295L) | (((long) iRound) << 32));
    }

    /* JADX INFO: renamed from: d */
    public static final long m23645d(long j3) {
        int iM17537i = (int) Size.m17537i(j3);
        return IntSize.m23633c((((long) ((int) Size.m17535g(j3))) & 4294967295L) | (((long) iM17537i) << 32));
    }

    /* JADX INFO: renamed from: e */
    public static final long m23646e(long j3) {
        return SizeKt.m17544a(IntSize.m23637g(j3), IntSize.m23636f(j3));
    }
}
