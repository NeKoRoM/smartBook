package androidx.graphics.path;

import android.graphics.Path;
import androidx.annotation.RequiresApi;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@RequiresApi
@Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m150671d2 = {"Landroidx/graphics/path/PathIteratorApi34Impl;", "Landroidx/graphics/path/PathIteratorImpl;", "Landroid/graphics/Path;", "path", "Landroidx/graphics/path/PathIterator$ConicEvaluation;", "conicEvaluation", "", "tolerance", "<init>", "(Landroid/graphics/Path;Landroidx/graphics/path/PathIterator$ConicEvaluation;F)V", "", "points", "", "offset", "Landroidx/graphics/path/PathSegment$Type;", "e", "([FI)Landroidx/graphics/path/PathSegment$Type;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Z", "Landroid/graphics/PathIterator;", "f", "Landroid/graphics/PathIterator;", "platformIterator", "Landroidx/graphics/path/ConicConverter;", "g", "Landroidx/graphics/path/ConicConverter;", "conicConverter", "graphics-path_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class PathIteratorApi34Impl extends PathIteratorImpl {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final android.graphics.PathIterator platformIterator;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final ConicConverter conicConverter;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PathIteratorApi34Impl(Path path, PathIterator.ConicEvaluation conicEvaluation, float f3) {
        super(path, conicEvaluation, f3);
        Intrinsics.m151744j(path, "path");
        Intrinsics.m151744j(conicEvaluation, "conicEvaluation");
        android.graphics.PathIterator pathIterator = path.getPathIterator();
        Intrinsics.m151743i(pathIterator, "path.pathIterator");
        this.platformIterator = pathIterator;
        this.conicConverter = new ConicConverter();
    }

    @Override // androidx.graphics.path.PathIteratorImpl
    /* JADX INFO: renamed from: d */
    public boolean mo31265d() {
        return this.platformIterator.hasNext();
    }

    @Override // androidx.graphics.path.PathIteratorImpl
    /* JADX INFO: renamed from: e */
    public PathSegment.Type mo31266e(float[] points, int offset) {
        Intrinsics.m151744j(points, "points");
        if (this.conicConverter.getCurrentQuadratic() < this.conicConverter.getQuadraticCount()) {
            this.conicConverter.m31261d(points, offset);
            return PathSegment.Type.Quadratic;
        }
        PathSegment.Type typeM31273c = PathIteratorImplKt.m31273c(this.platformIterator.next(points, offset));
        if (typeM31273c != PathSegment.Type.Conic || getConicEvaluation() != PathIterator.ConicEvaluation.AsQuadratics) {
            return typeM31273c;
        }
        ConicConverter conicConverter = this.conicConverter;
        conicConverter.m31258a(points, points[offset + 6], getTolerance(), offset);
        if (conicConverter.getQuadraticCount() > 0) {
            conicConverter.m31261d(points, offset);
        }
        return PathSegment.Type.Quadratic;
    }
}
