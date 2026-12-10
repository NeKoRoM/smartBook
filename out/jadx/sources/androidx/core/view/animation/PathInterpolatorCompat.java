package androidx.core.view.animation;

import android.graphics.Path;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes8.dex */
public final class PathInterpolatorCompat {

    /* JADX INFO: loaded from: classes4.dex */
    @RequiresApi
    static class Api21Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static Interpolator m28515a(float f3, float f4) {
            return new PathInterpolator(f3, f4);
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static Interpolator m28516b(float f3, float f4, float f5, float f6) {
            return new PathInterpolator(f3, f4, f5, f6);
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static Interpolator m28517c(Path path) {
            return new PathInterpolator(path);
        }
    }

    /* JADX INFO: renamed from: a */
    public static Interpolator m28513a(float f3, float f4, float f5, float f6) {
        return Api21Impl.m28516b(f3, f4, f5, f6);
    }

    /* JADX INFO: renamed from: b */
    public static Interpolator m28514b(Path path) {
        return Api21Impl.m28517c(path);
    }
}
