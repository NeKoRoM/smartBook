package androidx.compose.p005ui.graphics;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0007\"\u0017\u0010\u0005\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004\"\u0017\u0010\u0006\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0002\u001a\u0004\b\u0001\u0010\u0004¨\u0006\u0007"}, m150671d2 = {"Landroidx/compose/ui/graphics/PathSegment;", "a", "Landroidx/compose/ui/graphics/PathSegment;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Landroidx/compose/ui/graphics/PathSegment;", "DoneSegment", "CloseSegment", "ui-graphics_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class PathSegmentKt {

    /* JADX INFO: renamed from: a */
    private static final PathSegment f26643a = new PathSegment(PathSegment.Type.Done, new float[0], 0.0f);

    /* JADX INFO: renamed from: b */
    private static final PathSegment f26644b = new PathSegment(PathSegment.Type.Close, new float[0], 0.0f);

    /* JADX INFO: renamed from: a */
    public static final PathSegment m18069a() {
        return f26644b;
    }

    /* JADX INFO: renamed from: b */
    public static final PathSegment m18070b() {
        return f26643a;
    }
}
