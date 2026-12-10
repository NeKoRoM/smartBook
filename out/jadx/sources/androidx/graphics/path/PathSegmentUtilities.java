package androidx.graphics.path;

import android.graphics.PointF;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0007\"\u0017\u0010\u0005\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004\"\u0017\u0010\u0006\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0002\u001a\u0004\b\u0001\u0010\u0004¨\u0006\u0007"}, m150671d2 = {"Landroidx/graphics/path/PathSegment;", "a", "Landroidx/graphics/path/PathSegment;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Landroidx/graphics/path/PathSegment;", "DoneSegment", "CloseSegment", "graphics-path_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@JvmName
@SourceDebugExtension
public final class PathSegmentUtilities {

    /* JADX INFO: renamed from: a */
    private static final PathSegment f38077a = new PathSegment(PathSegment.Type.Done, new PointF[0], 0.0f);

    /* JADX INFO: renamed from: b */
    private static final PathSegment f38078b = new PathSegment(PathSegment.Type.Close, new PointF[0], 0.0f);

    /* JADX INFO: renamed from: a */
    public static final PathSegment m31275a() {
        return f38078b;
    }

    /* JADX INFO: renamed from: b */
    public static final PathSegment m31276b() {
        return f38077a;
    }
}
