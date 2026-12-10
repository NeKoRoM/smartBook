package androidx.compose.p005ui.graphics;

import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.geometry.RoundRect;

/* JADX INFO: renamed from: androidx.compose.ui.graphics.q2 */
/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class AbstractC1568q2 {
    static {
        Path.Companion companion = Path.INSTANCE;
    }

    /* JADX INFO: renamed from: a */
    public static PathIterator m18759a(Path path, PathIterator.ConicEvaluation conicEvaluation, float f3) {
        return AndroidPathIterator_androidKt.m17680a(path, conicEvaluation, f3);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m18760b(Path path, Path path2, long j3, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addPath-Uv8p0NA");
        }
        if ((i3 & 2) != 0) {
            j3 = Offset.INSTANCE.m17474c();
        }
        path.mo17665j(path2, j3);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m18761c(Path path, Rect rect, Path.Direction direction, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addRect");
        }
        if ((i3 & 2) != 0) {
            direction = Path.Direction.CounterClockwise;
        }
        path.mo17661f(rect, direction);
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m18762d(Path path, RoundRect roundRect, Path.Direction direction, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addRoundRect");
        }
        if ((i3 & 2) != 0) {
            direction = Path.Direction.CounterClockwise;
        }
        path.mo17672q(roundRect, direction);
    }
}
