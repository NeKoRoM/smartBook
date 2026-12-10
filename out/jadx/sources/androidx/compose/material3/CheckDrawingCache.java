package androidx.compose.material3;

import androidx.compose.p005ui.graphics.AndroidPathMeasure_androidKt;
import androidx.compose.p005ui.graphics.AndroidPath_androidKt;
import androidx.compose.p005ui.graphics.Path;
import androidx.compose.p005ui.graphics.PathMeasure;
import androidx.compose.runtime.Immutable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes5.dex */
@Immutable
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0003\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u0010"}, m150671d2 = {"Landroidx/compose/material3/CheckDrawingCache;", "", "Landroidx/compose/ui/graphics/Path;", "checkPath", "Landroidx/compose/ui/graphics/PathMeasure;", "pathMeasure", "pathToDraw", "<init>", "(Landroidx/compose/ui/graphics/Path;Landroidx/compose/ui/graphics/PathMeasure;Landroidx/compose/ui/graphics/Path;)V", "a", "Landroidx/compose/ui/graphics/Path;", "()Landroidx/compose/ui/graphics/Path;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/ui/graphics/PathMeasure;", "()Landroidx/compose/ui/graphics/PathMeasure;", "c", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
final class CheckDrawingCache {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Path checkPath;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final PathMeasure pathMeasure;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Path pathToDraw;

    public CheckDrawingCache(Path path, PathMeasure pathMeasure, Path path2) {
        this.checkPath = path;
        this.pathMeasure = pathMeasure;
        this.pathToDraw = path2;
    }

    public /* synthetic */ CheckDrawingCache(Path path, PathMeasure pathMeasure, Path path2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? AndroidPath_androidKt.m17686a() : path, (i3 & 2) != 0 ? AndroidPathMeasure_androidKt.m17685a() : pathMeasure, (i3 & 4) != 0 ? AndroidPath_androidKt.m17686a() : path2);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Path getCheckPath() {
        return this.checkPath;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final PathMeasure getPathMeasure() {
        return this.pathMeasure;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Path getPathToDraw() {
        return this.pathToDraw;
    }
}
