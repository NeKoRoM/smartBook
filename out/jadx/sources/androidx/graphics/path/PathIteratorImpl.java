package androidx.graphics.path;

import android.graphics.Path;
import android.graphics.PointF;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\b \u0018\u0000 \u00182\u00020\u0001:\u0001'B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ%\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H&¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\n2\b\b\u0002\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\"R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010&¨\u0006("}, m150671d2 = {"Landroidx/graphics/path/PathIteratorImpl;", "", "Landroid/graphics/Path;", "path", "Landroidx/graphics/path/PathIterator$ConicEvaluation;", "conicEvaluation", "", "tolerance", "<init>", "(Landroid/graphics/Path;Landroidx/graphics/path/PathIterator$ConicEvaluation;F)V", "", "pointsData", "Landroidx/graphics/path/PathSegment$Type;", "type", "", "Landroid/graphics/PointF;", "a", "([FLandroidx/graphics/path/PathSegment$Type;)[Landroid/graphics/PointF;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Z", "points", "", "offset", "e", "([FI)Landroidx/graphics/path/PathSegment$Type;", "Landroidx/graphics/path/PathSegment;", "f", "()Landroidx/graphics/path/PathSegment;", "Landroid/graphics/Path;", "getPath", "()Landroid/graphics/Path;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/graphics/path/PathIterator$ConicEvaluation;", "()Landroidx/graphics/path/PathIterator$ConicEvaluation;", "c", "F", "()F", "[F", "Companion", "graphics-path_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public abstract class PathIteratorImpl {

    /* JADX INFO: renamed from: e */
    private static final Companion f38058e = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Path path;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final PathIterator.ConicEvaluation conicEvaluation;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final float tolerance;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final float[] pointsData;

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, m150671d2 = {"Landroidx/graphics/path/PathIteratorImpl$Companion;", "", "()V", "graphics-path_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    private static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f38063a;

        static {
            int[] iArr = new int[PathSegment.Type.values().length];
            try {
                iArr[PathSegment.Type.Move.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PathSegment.Type.Line.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PathSegment.Type.Quadratic.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PathSegment.Type.Conic.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PathSegment.Type.Cubic.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f38063a = iArr;
        }
    }

    static {
        System.loadLibrary("androidx.graphics.path");
    }

    public PathIteratorImpl(Path path, PathIterator.ConicEvaluation conicEvaluation, float f3) {
        Intrinsics.m151744j(path, "path");
        Intrinsics.m151744j(conicEvaluation, "conicEvaluation");
        this.path = path;
        this.conicEvaluation = conicEvaluation;
        this.tolerance = f3;
        this.pointsData = new float[8];
    }

    /* JADX INFO: renamed from: a */
    private final PointF[] m31267a(float[] pointsData, PathSegment.Type type) {
        PointF[] pointFArr;
        int i3 = WhenMappings.f38063a[type.ordinal()];
        if (i3 == 1) {
            pointFArr = new PointF[]{new PointF(pointsData[0], pointsData[1])};
        } else if (i3 == 2) {
            pointFArr = new PointF[]{new PointF(pointsData[0], pointsData[1]), new PointF(pointsData[2], pointsData[3])};
        } else if (i3 == 3 || i3 == 4) {
            pointFArr = new PointF[]{new PointF(pointsData[0], pointsData[1]), new PointF(pointsData[2], pointsData[3]), new PointF(pointsData[4], pointsData[5])};
        } else {
            if (i3 != 5) {
                return new PointF[0];
            }
            pointFArr = new PointF[]{new PointF(pointsData[0], pointsData[1]), new PointF(pointsData[2], pointsData[3]), new PointF(pointsData[4], pointsData[5]), new PointF(pointsData[6], pointsData[7])};
        }
        return pointFArr;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final PathIterator.ConicEvaluation getConicEvaluation() {
        return this.conicEvaluation;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final float getTolerance() {
        return this.tolerance;
    }

    /* JADX INFO: renamed from: d */
    public abstract boolean mo31265d();

    /* JADX INFO: renamed from: e */
    public abstract PathSegment.Type mo31266e(float[] points, int offset);

    /* JADX INFO: renamed from: f */
    public final PathSegment m31270f() {
        PathSegment.Type typeMo31266e = mo31266e(this.pointsData, 0);
        if (typeMo31266e == PathSegment.Type.Done) {
            return PathSegmentUtilities.m31276b();
        }
        if (typeMo31266e == PathSegment.Type.Close) {
            return PathSegmentUtilities.m31275a();
        }
        return new PathSegment(typeMo31266e, m31267a(this.pointsData, typeMo31266e), typeMo31266e == PathSegment.Type.Conic ? this.pointsData[6] : 0.0f);
    }
}
