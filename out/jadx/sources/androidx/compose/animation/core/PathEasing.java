package androidx.compose.animation.core;

import androidx.compose.p005ui.graphics.BezierKt;
import androidx.compose.p005ui.graphics.IntervalTree;
import androidx.compose.p005ui.graphics.Path;
import androidx.compose.p005ui.graphics.PathIterator;
import androidx.compose.p005ui.graphics.PathSegment;
import androidx.compose.runtime.Immutable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes13.dex */
@Immutable
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\nR\u001c\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0003\u0010\u000e¨\u0006\u0010"}, m150671d2 = {"Landroidx/compose/animation/core/PathEasing;", "Landroidx/compose/animation/core/Easing;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()V", "", "fraction", "a", "(F)F", "Landroidx/compose/ui/graphics/Path;", "Landroidx/compose/ui/graphics/Path;", "path", "Landroidx/compose/ui/graphics/IntervalTree;", "Landroidx/compose/ui/graphics/PathSegment;", "Landroidx/compose/ui/graphics/IntervalTree;", "intervals", "animation-core_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class PathEasing implements Easing {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Path path;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private IntervalTree intervals;

    /* JADX INFO: renamed from: b */
    private final void m3442b() {
        float[] fArr = new float[5];
        IntervalTree intervalTree = new IntervalTree();
        PathIterator pathIteratorMo17667l = this.path.mo17667l(PathIterator.ConicEvaluation.AsQuadratics, 2.0E-4f);
        while (true) {
            if (!pathIteratorMo17667l.hasNext()) {
                break;
            }
            PathSegment next = pathIteratorMo17667l.next();
            if (!(next.getType() != PathSegment.Type.Close)) {
                PreconditionsKt.m3443a("The path cannot contain a close() command.");
            }
            if (next.getType() != PathSegment.Type.Move && next.getType() != PathSegment.Type.Done) {
                long jM17705d = BezierKt.m17705d(next, fArr, 0, 4, null);
                intervalTree.m17973d(Float.intBitsToFloat((int) (jM17705d >> 32)), Float.intBitsToFloat((int) (jM17705d & 4294967295L)), next);
            }
        }
        if (!(intervalTree.m17974e(0.0f) && intervalTree.m17974e(1.0f))) {
            PreconditionsKt.m3443a("The easing path must start at 0.0f and end at 1.0f.");
        }
        this.intervals = intervalTree;
    }

    @Override // androidx.compose.animation.core.Easing
    /* JADX INFO: renamed from: a */
    public float mo3339a(float fraction) {
        if (fraction <= 0.0f) {
            return 0.0f;
        }
        if (fraction >= 1.0f) {
            return 1.0f;
        }
        if (this.intervals == null) {
            m3442b();
        }
        IntervalTree intervalTree = this.intervals;
        if (intervalTree == null) {
            Intrinsics.m151734B("intervals");
            intervalTree = null;
        }
        Object data = IntervalTree.m17968g(intervalTree, fraction, 0.0f, 2, null).getData();
        if (data == null) {
            PreconditionsKt.m3445c("The easing path is invalid. Make sure it is continuous on the x axis.");
            throw new KotlinNothingValueException();
        }
        PathSegment pathSegment = (PathSegment) data;
        float fM17715n = BezierKt.m17715n(pathSegment, fraction);
        if (Float.isNaN(fM17715n)) {
            PreconditionsKt.m3444b("The easing path is invalid. Make sure it does not contain NaN/Infinity values.");
        }
        return BezierKt.m17711j(pathSegment, fM17715n);
    }
}
