package androidx.core.util;

import android.util.DisplayMetrics;
import android.util.TypedValue;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes13.dex */
public class TypedValueCompat {

    /* JADX INFO: loaded from: classes12.dex */
    @RequiresApi
    private static class Api34Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static float m27685a(int i3, float f3, DisplayMetrics displayMetrics) {
            return TypedValue.deriveDimension(i3, f3, displayMetrics);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface ComplexDimensionUnit {
    }
}
