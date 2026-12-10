package androidx.core.graphics;

import android.graphics.Path;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes5.dex */
public final class PathUtils {

    /* JADX INFO: loaded from: classes14.dex */
    @RequiresApi
    static class Api26Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static float[] m27120a(Path path, float f3) {
            return path.approximate(f3);
        }
    }
}
