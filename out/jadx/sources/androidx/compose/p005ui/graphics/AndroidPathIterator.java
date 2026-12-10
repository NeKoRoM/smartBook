package androidx.compose.p005ui.graphics;

import android.graphics.Path;
import androidx.graphics.path.PathIterator;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006\""}, m150671d2 = {"Landroidx/compose/ui/graphics/AndroidPathIterator;", "Landroidx/compose/ui/graphics/PathIterator;", "Landroidx/compose/ui/graphics/Path;", "path", "Landroidx/compose/ui/graphics/PathIterator$ConicEvaluation;", "conicEvaluation", "", "tolerance", "<init>", "(Landroidx/compose/ui/graphics/Path;Landroidx/compose/ui/graphics/PathIterator$ConicEvaluation;F)V", "", "hasNext", "()Z", "Landroidx/compose/ui/graphics/PathSegment;", "next", "()Landroidx/compose/ui/graphics/PathSegment;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/ui/graphics/Path;", "()Landroidx/compose/ui/graphics/Path;", "c", "Landroidx/compose/ui/graphics/PathIterator$ConicEvaluation;", "a", "()Landroidx/compose/ui/graphics/PathIterator$ConicEvaluation;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "F", "()F", "", "f", "[F", "segmentPoints", "Landroidx/graphics/path/PathIterator;", "g", "Landroidx/graphics/path/PathIterator;", "implementation", "ui-graphics_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
final class AndroidPathIterator implements PathIterator {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Path path;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final PathIterator.ConicEvaluation conicEvaluation;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final float tolerance;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final float[] segmentPoints = new float[8];

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final PathIterator implementation;

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f26429a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f26430b;

        static {
            int[] iArr = new int[PathIterator.ConicEvaluation.values().length];
            try {
                iArr[PathIterator.ConicEvaluation.AsConic.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PathIterator.ConicEvaluation.AsQuadratics.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f26429a = iArr;
            int[] iArr2 = new int[PathSegment.Type.values().length];
            try {
                iArr2[PathSegment.Type.Move.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[PathSegment.Type.Line.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[PathSegment.Type.Quadratic.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[PathSegment.Type.Conic.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[PathSegment.Type.Cubic.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            f26430b = iArr2;
        }
    }

    public AndroidPathIterator(Path path, PathIterator.ConicEvaluation conicEvaluation, float f3) {
        PathIterator.ConicEvaluation conicEvaluation2;
        this.path = path;
        this.conicEvaluation = conicEvaluation;
        this.tolerance = f3;
        Path path2 = getPath();
        if (!(path2 instanceof AndroidPath)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        Path internalPath = ((AndroidPath) path2).getInternalPath();
        int i3 = WhenMappings.f26429a[getConicEvaluation().ordinal()];
        if (i3 == 1) {
            conicEvaluation2 = PathIterator.ConicEvaluation.AsConic;
        } else {
            if (i3 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            conicEvaluation2 = PathIterator.ConicEvaluation.AsQuadratics;
        }
        this.implementation = new PathIterator(internalPath, conicEvaluation2, getTolerance());
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public PathIterator.ConicEvaluation getConicEvaluation() {
        return this.conicEvaluation;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public Path getPath() {
        return this.path;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public float getTolerance() {
        return this.tolerance;
    }

    @Override // androidx.compose.p005ui.graphics.PathIterator, java.util.Iterator
    public boolean hasNext() {
        return this.implementation.hasNext();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    /* JADX WARN: Code duplicated, block: B:27:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:28:0x00bf  */
    @Override // java.util.Iterator
    public PathSegment next() {
        float[] fArr;
        float[] fArr2;
        float f3;
        float[] fArr3 = this.segmentPoints;
        PathSegment.Type typeM17682c = AndroidPathIterator_androidKt.m17682c(this.implementation.m31262a(fArr3, 0));
        if (typeM17682c == PathSegment.Type.Done) {
            return PathSegmentKt.m18070b();
        }
        if (typeM17682c == PathSegment.Type.Close) {
            return PathSegmentKt.m18069a();
        }
        int i3 = WhenMappings.f26430b[typeM17682c.ordinal()];
        if (i3 == 1) {
            fArr = new float[]{fArr3[0], fArr3[1]};
        } else if (i3 == 2) {
            fArr = new float[]{fArr3[0], fArr3[1], fArr3[2], fArr3[3]};
        } else {
            if (i3 != 3 && i3 != 4) {
                if (i3 != 5) {
                    fArr2 = new float[0];
                } else {
                    fArr = new float[]{fArr3[0], fArr3[1], fArr3[2], fArr3[3], fArr3[4], fArr3[5], fArr3[6], fArr3[7]};
                }
                if (typeM17682c == PathSegment.Type.Conic) {
                    f3 = fArr3[6];
                } else {
                    f3 = 0.0f;
                }
                return new PathSegment(typeM17682c, fArr2, f3);
            }
            fArr = new float[]{fArr3[0], fArr3[1], fArr3[2], fArr3[3], fArr3[4], fArr3[5]};
        }
        fArr2 = fArr;
        if (typeM17682c == PathSegment.Type.Conic) {
            f3 = fArr3[6];
        } else {
            f3 = 0.0f;
        }
        return new PathSegment(typeM17682c, fArr2, f3);
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
